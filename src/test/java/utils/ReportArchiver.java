package utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.SimpleFileVisitor;
import java.nio.file.FileVisitResult;
import java.nio.file.attribute.BasicFileAttributes;


public class ReportArchiver {
    public static Path  reportArchiver(String reportStamp, String env) throws IOException {
        Path source = Paths.get("target/karate-reports");
        Path destination = Paths.get("test-output/"+env+"/karate-reports-"+env+"-"+reportStamp);
        if (!Files.exists(source) || !Files.isDirectory(source)) {
            throw new IOException("Karate report folder not found: " + source.toAbsolutePath());
        }
        Files.createDirectories(destination.getParent());
        Files.walkFileTree(source, new SimpleFileVisitor<Path>() {
            @Override
            public FileVisitResult preVisitDirectory(Path dir, BasicFileAttributes attrs) throws IOException {
                Path targetDir = destination.resolve(source.relativize(dir));
                Files.createDirectories(targetDir);
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) throws IOException {
                Path targetFile = destination.resolve(source.relativize(file));
                Files.copy(file, targetFile, StandardCopyOption.REPLACE_EXISTING);
                return FileVisitResult.CONTINUE;
            }

        });
        createReportShortcut(destination);
        return destination;
    }

    private static void createReportShortcut(Path destination) throws IOException {
        Path shortcut = Paths.get("test-output/Latest Report.lnk");
        Path reportFile = destination.resolve("karate-summary.html");
        String command = "$s = (New-Object -ComObject WScript.Shell)"
                + ".CreateShortcut('" + shortcut.toAbsolutePath() + "');"
                + "$s.TargetPath = '" + reportFile.toAbsolutePath() + "';"
                + "$s.WorkingDirectory = '" + destination.toAbsolutePath() + "';"
                + "$s.Save()";
        Process process = new ProcessBuilder(
                "powershell.exe", "-NoProfile", "-Command", command
        ).inheritIO().start();

        try {
            if (process.waitFor() != 0) {
                throw new IOException("Failed to create report shortcut.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IOException("Shortcut creation interrupted.", e);
        }
    }
}