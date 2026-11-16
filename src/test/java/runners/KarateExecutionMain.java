package runners;

import com.intuit.karate.Results;

import java.io.IOException;

public class KarateExecutionMain {
    public static void main(String[] args) throws IOException {
        String featurePath = args[0];
        ExecutionConfig config = new ExecutionConfig(featurePath);


        Results results = KarateExecutionService.executeFeatures(config);
        System.out.println("Total scenarios: " + results.getScenariosTotal());
        System.out.println("Passed scenarios: " + results.getScenariosPassed());
        System.out.println("Failed scenarios: " + results.getFailCount());
        if (results.getFailCount() > 0) {
            throw new RuntimeException(
                    "Karate execution failed. " + results.getErrorMessages()
            );
        }
    }
}