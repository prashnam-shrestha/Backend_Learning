
package com.mycompany.watchtower;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Duration;
import java.util.*;

public class ReportPrinter {

    private enum Severity { CRITICAL, HIGH, MEDIUM }

    private static class Threat {
        String ip;
        List<BruteForceWarning> brute = new ArrayList<>();
        List<MultipleAccountWarning> multi = new ArrayList<>();
        SuspiciousSuccessWarning success;

        int kinds() {
            return (brute.isEmpty() ? 0 : 1)
                    + (multi.isEmpty() ? 0 : 1)
                    + (success == null ? 0 : 1);
        }

        Severity severity() {
            if (success != null) return Severity.CRITICAL;
            return kinds() >= 2 ? Severity.HIGH : Severity.MEDIUM;
        }

        String icon() {
            return switch (severity()) {
                case CRITICAL -> "🔴";
                case HIGH -> "🟠";
                case MEDIUM -> "🟡";
            };
        }
    }

    private static final String LINE = "─".repeat(69);

    public void print(Map<String, IPaddress> data, int read, int accepted,
                      Map<Integer, String> rejected) {

        List<Threat> threats = collect(data);

        StringBuilder report = new StringBuilder();

        // Build the report in memory
        try (PrintStream originalOut = new PrintStream(
                new ByteArrayOutputStream())) {

            // Report output is temporarily captured below
        }

        ByteArrayOutputStream buffer = new ByteArrayOutputStream();

        try (PrintStream reportOut = new PrintStream(
                buffer, true, StandardCharsets.UTF_8)) {

            // Temporarily direct report output into the buffer
            this.out = reportOut;

            header();

            section("📊  SCAN OVERVIEW");
            out.printf("      Log entries    %6d          Accepted    %6d%n", read, accepted);
            out.printf("      Rejected       %6d          Flagged IPs %6d%n%n%n",
                    rejected.size(), threats.size());

            assessment(threats);
            sources(threats);
            details(threats);
            validation(rejected);
            footer(threats.size());
        }

        String reportText = buffer.toString(StandardCharsets.UTF_8);

        // Display report in console
        System.out.print(reportText);

        // Export report to text file
        try {
            Path reportPath = Paths.get("WatchTower_Report.txt")
                    .toAbsolutePath();

            Files.writeString(reportPath, reportText, StandardCharsets.UTF_8);

            System.out.println("\nINFO: Report exported successfully.");
            System.out.println("Location: " + reportPath);

        } catch (IOException e) {
            System.err.println("ERROR: Unable to export security report.");
        }
    }

    private PrintStream out = System.out;

    private List<Threat> collect(Map<String, IPaddress> data) {
        List<Threat> threats = new ArrayList<>();

        for (IPaddress ip : data.values()) {
            Threat t = new Threat();
            t.ip = ip.getIP();

            for (Warning w : ip.getWarnings()) {
                if (w instanceof BruteForceWarning b) t.brute.add(b);
                else if (w instanceof MultipleAccountWarning m) t.multi.add(m);
                else if (w instanceof SuspiciousSuccessWarning s) t.success = s;
            }

            if (t.kinds() > 0) threats.add(t);
        }

        threats.sort(Comparator.comparing((Threat t) -> t.severity())
                .thenComparing(t -> -t.kinds())
                .thenComparing(t -> t.ip));

        return threats;
    }

    private void header() {
        int w = 70;
        out.println("╭" + "─".repeat(w) + "╮");
        row("", w);
        row("   🛡️  WATCHTOWER                                    SECURITY REPORT", w);
        row("       Intrusion Detection System                         v1.0.0", w);
        row("", w);
        row("   " + "─".repeat(64), w);
        row("   Automated Log Analysis & Threat Detection", w);
        row("", w);
        out.println("╰" + "─".repeat(w) + "╯");
        out.println();
    }

    private void section(String title) {
        out.println("  " + title);
        out.println("  " + LINE);
        out.println();
    }

    private void assessment(List<Threat> threats) {
        section("🚨  THREAT ASSESSMENT");
        out.printf("      🔴  CRITICAL       %02d       Immediate attention required%n",
                count(threats, Severity.CRITICAL));
        out.printf("      🟠  HIGH           %02d       Significant suspicious activity%n",
                count(threats, Severity.HIGH));
        out.printf("      🟡  MEDIUM         %02d       Potentially malicious activity%n%n",
                count(threats, Severity.MEDIUM));
        out.println("      " + "─".repeat(64));
        out.printf("      TOTAL THREATS     %02d       %d unique IP addresses flagged%n%n%n",
                threats.size(), threats.size());
    }

    private long count(List<Threat> threats, Severity s) {
        return threats.stream().filter(t -> t.severity() == s).count();
    }

    private void sources(List<Threat> threats) {
        section("🔍  DETECTED SOURCES");
        out.println("  SEVERITY     SOURCE IP          DETECTIONS");
        out.println("  " + LINE);

        Severity previous = null;

        for (Threat t : threats) {
            if (t.severity() != previous) out.println();
            previous = t.severity();

            List<String> found = new ArrayList<>();

            if (!t.brute.isEmpty()) found.add("Brute Force");
            if (!t.multi.isEmpty()) found.add("Multi-Account");
            if (t.success != null) found.add("Breach");

            out.printf("  %s %-9s %-18s %s%n",
                    t.icon(), t.severity(), t.ip, String.join(" · ", found));
        }

        if (threats.isEmpty()) out.println("\n  No threats detected.");

        out.println();
        out.println();
    }

    private void details(List<Threat> threats) {
        if (threats.isEmpty()) return;

        out.println("  🧬  THREAT DETAILS");
        out.println("  " + "═".repeat(68));
        out.println();

        int w = 66;

        for (Threat t : threats) {
            out.println("  " + t.icon() + " " + t.ip);
            out.println("  ┌" + "─".repeat(w) + "┐");

            List<List<String>> blocks = new ArrayList<>();

            for (BruteForceWarning b : t.brute) {
                blocks.add(List.of(
                        "  ⚡ BRUTE FORCE ",
                        "     Type             "
                                + (b.getType() == BruteType.FASTPACED ? "Fast" : "Slow")
                                + " brute force",
                        "     Failed attempts  " + b.getFailedAttempts(),
                        "     Time span        " + span(b.getFailedLogs())));
            }

            for (MultipleAccountWarning m : t.multi) {
                blocks.add(List.of(
                        "  👥 MULTI-ACCOUNT",
                        "     Targeted users   " + m.getDifferentUsernames()));
            }

            if (t.success != null) {
                blocks.add(List.of(
                        "  ⚠️  SUSPICIOUS SUCCESS",
                        "     Successful login after "
                                + t.success.getFailedAttempts()
                                + " failed attempts"));
            }

            for (int i = 0; i < blocks.size(); i++) {
                if (i > 0) row("  ", "", w);

                for (String text : blocks.get(i)) {
                    row("  ", text, w);
                }
            }

            out.println("  └" + "─".repeat(w) + "┘");
            out.println();
        }

        out.println();
    }

    private void validation(Map<Integer, String> rejected) {
        section("📄  LOG VALIDATION");
        out.println("  ❌ REJECTED ENTRIES: " + rejected.size());
        out.println();

        if (!rejected.isEmpty()) {
            out.println("  LINE       REASON");
            out.println("  " + LINE);

            new TreeMap<>(rejected).forEach(
                    (line, why) -> out.printf("  %-10d %s%n", line, why));
        }

        out.println();
        out.println();
    }

    private void footer(int flagged) {
        int w = 68;

        out.println("  ╭" + "─".repeat(w) + "╮");
        row("  ", "  🛡️  WATCHTOWER", w);
        row("  ", "", w);
        row("  ", "  Analysis completed. " + flagged
                + " suspicious IP addresses identified.", w);
        row("  ", "", w);
        row("  ", "  Stay vigilant. Stay protected.", w);
        row("  ", "", w);
        row("  ", "                                         END OF SECURITY REPORT", w);
        out.println("  ╰" + "─".repeat(w) + "╯");
    }

    private void row(String text, int width) {
        row("", text, width);
    }

    private void row(String indent, String text, int width) {
        out.println(indent + "│"
                + text
                + " ".repeat(Math.max(0, width - displayWidth(text)))
                + "│");
    }

    private int displayWidth(String text) {
        return text.codePoints()
                .filter(c -> c != 0xFE0F)
                .map(c -> c >= 0x1F000 || c == 0x26A1 || c == 0x26A0 ? 2 : 1)
                .sum();
    }

    private String span(List<Log> logs) {
        long minutes = Math.max(1, Duration.between(
                logs.get(0).getTime(),
                logs.get(logs.size() - 1).getTime()).toMinutes());

        if (minutes < 60) {
            return minutes + (minutes == 1 ? " minute" : " minutes");
        }

        return (minutes / 60) + "h " + (minutes % 60) + "m";
    }
}
