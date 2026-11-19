# Karate API Automation Framework

A Java-based API test automation framework built on [Karate](https://github.com/karatelabs/karate), designed to provide a structured, configurable, and maintainable approach to API test automation.

The framework extends Karate's native capabilities with a custom Java execution layer, reusable security utilities, runtime metadata management, and automated test reporting.

## Key Features

- **Custom Execution Engine:** Centralized execution management using Java and Karate.
- **Environment Management:** Supports environment-specific configurations.
- **Parallel Execution:** Configurable thread management for concurrent feature execution.
- **Payload Encryption & Decryption:** Reusable Java utilities for handling encrypted API requests and responses.
- **Runtime Metadata Collection:** Captures execution-generated values and associates them with individual features.
- **Report Archiving:** Automatically preserves timestamped Karate execution reports.
- **Report Customization:** Extends Karate's HTML summary report with runtime metadata.
- **Latest Report Shortcut:** Automatically updates a Windows shortcut to access the latest execution report.
- **PowerShell Execution Interface:** Simplifies test execution through configurable command-line parameters.

## Technology Stack

- Java 21
- Maven
- Karate 1.5.2
- JavaScript
- PowerShell
- Jsoup
- HTML / CSS

## Project Structure

```text
src/
├── main/
│   └── java/
├── test/
│   ├── java/
│   │   ├── runners/
│   │   └── utils/
│   └── resources/
│       ├── apiConfig/
│       ├── auth/
│       ├── feature/
│       └── payloads/

test-output/
└── <environment>/
    └── <timestamped reports>/
```

### Core Components

| Component | Responsibility |
|---|---|
| ExecutionConfig | Manages execution parameters |
| KarateExecutionMain | CLI entry point |
| KarateExecutionService | Centralized execution lifecycle |
| FeatureMetadataCollector | Collects runtime feature metadata |
| PayloadEncryptor | Encrypts API payloads |
| PayloadDecryptor | Decrypts API responses |
| ReportArchiver | Archives execution reports |
| ReportCustomizer | Customizes HTML reports |
| GenericUtils | Common utility operations |

## Execution

The framework provides a PowerShell interface to execute Karate features.

### Default execution

```powershell
.\run.ps1
```

### Execute a specific environment

```powershell
.\run.ps1 -Env uat
```

### Execute with parallel threads

```powershell
.\run.ps1 -Env uat -Threads 3
```

### Execute in production

```powershell
.\run.ps1 -Env prod -isProd $true -Threads 1
```

### Execute a specific feature

```powershell
.\run.ps1 -Feature "classpath:feature/01Initialization.feature" -Env uat
```

## Execution Reports

After execution, the framework:

1. Generates the native Karate execution report.
2. Archives the complete report with a timestamp.
3. Collects runtime metadata.
4. Customizes the HTML summary report.
5. Updates the latest report shortcut.

Historical reports are retained under `test-output`, organized by environment.

## Design Philosophy

The framework focuses on separation of responsibilities, reusable components, configurable execution, maintainable automation code, and preservation of native Karate reporting capabilities.

The objective is not simply to automate API tests, but to build a reusable execution and reporting infrastructure around API automation.

Actively developed.
