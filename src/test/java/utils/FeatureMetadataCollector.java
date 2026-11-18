package utils;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FeatureMetadataCollector {
    private static final Map<String, Map<String, Object>> metadata = new ConcurrentHashMap<>();
    public static void addMetadata(String featureName, String key, Object value){
        metadata.computeIfAbsent(featureName,k->new ConcurrentHashMap<>()).put(key,value);
    }
    public static Map<String, Map<String, Object>> printMetadata() {
        System.out.println("Meta Data");
        System.out.println(metadata);
        return metadata;
    }
}
