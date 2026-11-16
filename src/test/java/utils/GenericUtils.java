package utils;
import java.sql.Timestamp;
import java.time.Instant;



public class GenericUtils {
    public static String timeStamp(){
        Timestamp instant = Timestamp.from(Instant.now());
        return String.valueOf(instant).replaceAll("[^0-9]","").substring(0,12);
    }
}
