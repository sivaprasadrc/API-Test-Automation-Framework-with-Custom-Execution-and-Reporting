package runners;

public class ExecutionConfig {
    private final String featurePath;
    private final String environment;
//    private final int threads;

    public ExecutionConfig(String featurePath){
        if(featurePath == null || featurePath.isBlank()){
            throw new IllegalArgumentException("Feature path can not be blank");
        }
        this.featurePath = featurePath;
        String env = System.getProperty("karate.env");
        this.environment = (env == null || env.isBlank()) ? "uat" : env;
    }
    public String getFeaturePath(){
        return featurePath;
    }

    public String getEnvironment(){
        return environment;
    }


}
