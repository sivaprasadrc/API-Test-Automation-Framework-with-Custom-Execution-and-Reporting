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
        return destination;
    }
}