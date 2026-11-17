package runners;

public class ExecutionConfig {
    private final String featurePath;
    private final String environment;
    private final int threads;

    public ExecutionConfig(String featurePath){
        if(featurePath == null || featurePath.isBlank()){
            throw new IllegalArgumentException("Feature path can not be blank");
        }
        this.featurePath = featurePath;
        String env = System.getProperty("karate.env");
        this.environment = (env == null || env.isBlank()) ? "uat" : env;
        String threadValue = System.getProperty("threads");
        int configuredThreads;
        try{
            configuredThreads = (threadValue == null || threadValue.isBlank()) ? 1 : Integer.parseInt(threadValue);
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("Invalid thread count: '"+threadValue+"'. Please provide a positive integer.",e);
        }
        this.threads = configuredThreads;
        if(this.threads<=0){
            throw new IllegalArgumentException("Thread cunt must be greater than zero. Recieved: "+this.threads);
        }
    }
    public String getFeaturePath(){
        return featurePath;
    }

    public String getEnvironment(){
        return environment;
    }
    public int getThreads(){
        return threads;
    }


}
