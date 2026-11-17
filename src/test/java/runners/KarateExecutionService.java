package runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import utils.FeatureMetadataCollector;
import utils.GenericUtils;
import utils.ReportArchiver;

import javax.crypto.spec.PSource;
import java.io.IOException;
import java.nio.file.Path;

public class KarateExecutionService {
    public static Results executeFeatures(ExecutionConfig config) throws IOException {
        String reportStamp = GenericUtils.timeStamp();
        String env = config.getEnvironment();
        int threads = config.getThreads();
        Results results;
        try {
            results = Runner.path(config.getFeaturePath()).parallel(threads);
            System.out.println("Karate execution completed. Failed scenarios: "+ results.getFailCount());
            System.out.println("Execution Environment: "+env);
            System.out.println("Execution Threads: "+threads);
            FeatureMetadataCollector.printMetadata();
        } finally {
            Path destination = ReportArchiver.reportArchiver(reportStamp,env);
        }
        return results;
    }
}
