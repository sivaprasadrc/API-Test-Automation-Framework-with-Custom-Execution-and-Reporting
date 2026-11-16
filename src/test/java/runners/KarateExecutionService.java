package runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import utils.GenericUtils;
import utils.ReportArchiver;
import java.io.IOException;

public class KarateExecutionService {
    public static Results executeFeatures(ExecutionConfig config) throws IOException {
        String reportStamp = GenericUtils.timeStamp();
        String env = config.getEnvironment();
        Results results;
        try {
            results = Runner.path(config.getFeaturePath()).parallel(1);
            System.out.println("Karate execution completed. Failed scenarios: "+ results.getFailCount());
        } finally {
            ReportArchiver.reportArchiver(reportStamp,env);
        }
        return results;
    }
}
