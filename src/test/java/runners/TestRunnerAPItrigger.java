package runners;

import com.intuit.karate.Results;
import com.intuit.karate.Runner;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestRunnerAPItrigger {
    @Test
    void executeKarateFeatures() throws IOException, IOException {
        ExecutionConfig config = new ExecutionConfig(
                "classpath:feature/01Initialization.feature"
        );

        KarateExecutionService.executeFeatures(config);
    }

}