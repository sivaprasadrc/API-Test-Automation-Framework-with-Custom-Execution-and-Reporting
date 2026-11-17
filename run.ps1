
param(
    [string]$Feature = "classpath:feature/01Initialization.feature",
    [string]$Env = "uat",
    [ValidateRange(1, 30)]
    [int]$Threads = 1
)

mvn test-compile exec:java `
    "-Dexec.mainClass=runners.KarateExecutionMain" `
    "-Dexec.classpathScope=test" `
    "-Dexec.args=$Feature" `
    "-Dkarate.env=$Env" `
    "-Dthreads=$Threads"

exit $LASTEXITCODE
