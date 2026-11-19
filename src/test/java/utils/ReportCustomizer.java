package utils;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Stream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.io.IOException;


public class ReportCustomizer {

    public static void reportieCustomizer(Map<String, Map<String, Object>> featureMetaData, String folderPath, String fileName, String columnName) throws IOException {
        Path reportFolder = Path.of(folderPath);
        Document document = getTheHtmlFile(reportFolder, fileName);
        Element table = getFeaturesTable(document);
        addColumnIfMissing(table, columnName);
        Map<String, String> featureVsColumn = buildFeatureColumnMap(featureMetaData, columnName);
        populateColumnValues(table, columnName, featureVsColumn);
        saveHtmlFile(reportFolder, fileName, document);
    }

    private static Document getTheHtmlFile(Path folder, String fileName) throws IOException {

        Path htmlFile = folder.resolve(fileName);
        if (!Files.exists(htmlFile)) {
            throw new IOException("Karate summary HTML not found: " + htmlFile);
        }
        return Jsoup.parse(htmlFile.toFile(), "UTF-8");
    }

    private static Element getFeaturesTable(Document document) throws IOException {

        Element table = document.selectFirst("table.features-table");
        if (table == null) {
            throw new IOException("Features table not found.");
        }
        if (table.selectFirst("thead tr") == null) {
            throw new IOException("Table header not found.");
        }
        return table;
    }

    private static void addColumnIfMissing(Element table, String columnName) {
        Element header = table.selectFirst("thead tr");
        List<String> columnNames = header.select("th").eachText();
        if (!columnNames.contains(columnName)) {
            header.appendElement("th").addClass("num").text(columnName);
            for (Element row : table.select("tbody tr")) {
                row.appendElement("td").addClass("num").text("N/A");
            }
        }
    }

    private static Map<String, String> buildFeatureColumnMap(Map<String, Map<String, Object>> featureMetaData, String columnName) {
        Map<String, String> featureVsColumn = new HashMap<>();
        for (Map.Entry<String, Map<String, Object>> entry : featureMetaData.entrySet()) {
            String featureName = getFeatureName(entry.getKey());
            Object rawValue = entry.getValue().get(columnName);
            String value = rawValue == null ? "N/A" : rawValue.toString();
            featureVsColumn.put(featureName, value);
        }
        return featureVsColumn;
    }

    private static void populateColumnValues(Element table, String columnName, Map<String, String> featureVsColumn) {
        int columnIndex = getColumnIndex(table, columnName);
        if (columnIndex == -1) {
            throw new IllegalArgumentException("Column not found: " + columnName);
        }
        for (Element row : table.select("tbody tr")) {
            Element firstCell = row.selectFirst("td");
            if (firstCell == null) {
                continue;
            }
            String featureName = getFeatureName(firstCell.text());
            System.out.println(featureVsColumn);
            String value = featureVsColumn.get(featureName);
            System.out.println(value);
            System.out.println(columnIndex);
            System.out.println(row.select("td").get(columnIndex).text());
            if (value != null) {
                row.select("td").get(columnIndex).text(value);
            }
        }
    }

    private static int getColumnIndex(Element table, String columnName) {
        List<String> columnNames = table.select("thead th").eachText();
        return columnNames.indexOf(columnName);
    }

    private static String getFeatureName(String featurePath) {
        String featureName = featurePath.substring(featurePath.lastIndexOf('/') + 1);
        int extensionIndex = featureName.lastIndexOf('.');
        if (extensionIndex != -1) {
            featureName = featureName.substring(0, extensionIndex);
        }
        return featureName;
    }

    private static void saveHtmlFile(Path folder, String fileName, Document document) throws IOException {
        Files.writeString(folder.resolve(fileName), document.outerHtml());
    }


}