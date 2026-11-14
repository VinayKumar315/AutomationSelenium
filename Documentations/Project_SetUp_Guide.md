# Selenium Automation Framework
## Project Setup & Environment Configuration Guide

**Project:** AutomationSelenium  
**Project location:** `/Users/vinay/Coding/AutomationSelenium`  
**Operating system:** macOS (Apple Silicon / ARM64)  
**IDE:** Eclipse  
**Programming language:** Java 21  
**Build tool:** Apache Maven 3.9.9  
**Version control:** Git  
**Container platform:** Docker Desktop  
**Architecture:** Hybrid — Local Development + Maven Wrapper + Docker

---

# 1. Project Architecture and Technology Choices

We chose a Hybrid architecture for this automation framework.

### How the architecture works

- Develop and debug automation scripts locally using Eclipse.
- Use Java 21 as the programming language.
- Use Maven to manage dependencies and execute tests.
- Use Maven Wrapper to ensure consistent Maven versions across machines.
- Use Git to track project changes.
- Use Docker to provide a controlled environment for test execution and browser automation.

### Why Hybrid?

| Component | Purpose |
|---|---|
| Eclipse | Writing and debugging Java code |
| Java 21 | Programming language |
| Maven | Dependency and build management |
| Maven Wrapper | Standardized Maven version |
| Git | Version control |
| Docker | Containerized test execution |
| Selenium | Browser automation (planned) |
| TestNG | Test execution and organization (planned) |

**Important:** Docker is installed and verified, but Dockerfiles, Compose configuration and Selenium Grid have not yet been created.

---

# 2. Step 1 — Verify Java Installation

Java is the programming language and runtime environment required to develop and execute our automation framework.

### 2.1 Check Java version

Open macOS Terminal and execute:

```bash
java -version
```

To check the Java compiler:

```bash
javac -version
```

### 2.2 Expected environment

Our verified configuration:

```text
Java version: 21.0.5
Vendor: Oracle Corporation
Architecture: aarch64
```

### 2.3 Check Java installation path

```bash
/usr/libexec/java_home -V
```

This displays installed Java versions and their installation paths.

Our active Java installation:

```text
/Library/Java/JavaVirtualMachines/jdk-21.jdk/Contents/Home
```

### Why Java 21?

Java 21 is an LTS (Long-Term Support) release. It provides a stable foundation for developing the framework.

---

# 3. Step 2 — Verify Git Installation

Git is a distributed version control system.

It allows us to:
- Track code changes.
- Maintain project history.
- Revert unwanted changes.
- Create branches for new features.
- Collaborate with other developers.
- Integrate with CI/CD pipelines.

### 3.1 Check Git version

```bash
git --version
```

Our verified version:

```text
git version 2.54.0 (Apple Git)
```

### 3.2 Understand the Git workflow

We will follow this basic workflow:

```text
Working Directory
       |
       | git add
       v
Staging Area
       |
       | git commit
       v
Local Git Repository
       |
       | git push (later)
       v
Remote Repository
```

**Working Directory:** Where we create and modify files.

**Staging Area:** Where we select changes to include in the next commit.

**Local Repository:** Stores committed project history.

**Remote Repository:** A shared repository such as GitHub. We have not configured a remote repository yet.

---

# 4. Step 3 — Verify Maven Installation

Maven is a build automation and dependency management tool for Java projects.

We use Maven to:
- Download external libraries.
- Manage project dependencies.
- Compile Java source code.
- Execute tests.
- Generate build artifacts.
- Standardize project builds.

### 4.1 Maven installation

Maven was installed at:

```text
/opt/apache-maven/apache-maven-3.9.9
```

### 4.2 Configure Maven environment variables

The following configuration was added to the `.zshrc` file:

```bash
export MAVEN_HOME="/opt/apache-maven/apache-maven-3.9.9"
export PATH="$MAVEN_HOME/bin:$PATH"
```

### 4.3 Reload shell configuration

```bash
source ~/.zshrc
```

### 4.4 Verify Maven

```bash
which mvn
```

Expected:

```text
/opt/apache-maven/apache-maven-3.9.9/bin/mvn
```

Then:

```bash
mvn -version
```

Expected Maven version:

```text
Apache Maven 3.9.9
Java version: 21.0.5
```

### Global Maven vs Maven Wrapper

We have two ways to execute Maven.

**Global Maven:**

```bash
mvn clean test
```

Uses the Maven installation configured on the machine.

**Maven Wrapper:**

```bash
./mvnw clean test
```

Uses the Maven version configured inside the project.

For this project, we will prefer `./mvnw` so that developers and CI environments use the same Maven distribution.

---

# 5. Step 4 — Verify Docker Installation

Docker allows us to package applications and their dependencies into containers.

For our future automation framework, Docker will help us execute tests in a controlled environment.

### 5.1 Verify Docker version

```bash
docker --version
```

Our verified version:

```text
Docker version 29.9.3
```

### 5.2 Verify Docker Compose

```bash
docker compose version
```

Our verified version:

```text
Docker Compose version v5.7.0
```

### 5.3 Verify Docker engine

Execute:

```bash
docker run hello-world
```

Expected output includes:

```text
Hello from Docker!
```

This confirms that:
- Docker CLI is installed.
- Docker engine is accessible.
- Docker can download images.
- Docker can create and run containers.

**Current status:** Docker installation and basic container execution are verified. We have not yet created our automation containers.

---

# 6. Step 5 — Create the Project Directory

Our project directory:

```text
/Users/vinay/Coding/AutomationSelenium
```

To navigate to the project:

```bash
cd ~/Coding/AutomationSelenium
```

To verify the current directory:

```bash
pwd
```

Expected:

```text
/Users/vinay/Coding/AutomationSelenium
```

To list project files:

```bash
ls -la
```

### Why keep a dedicated project directory?

A dedicated directory keeps all source code, configurations, dependencies, reports and test artifacts organized in one place.

---

# 7. Step 6 — Understand the Maven Project Structure

Our current project contains the following important files:

```text
AutomationSelenium/
│
├── .git/
│
├── .gitignore
│
├── .mvn/
│   └── wrapper/
│       └── maven-wrapper.properties
│
├── mvnw
├── mvnw.cmd
│
├── pom.xml
│
├── testng.xml
│
├── .settings/
│
└── target/
```

Some of these files and directories are generated or ignored by Git.

### Explanation of important files

| File / Directory | Purpose |
|---|---|
| `.git/` | Local Git repository |
| `.gitignore` | Specifies files Git should ignore |
| `.mvn/` | Maven Wrapper configuration |
| `mvnw` | Maven Wrapper script for macOS/Linux |
| `mvnw.cmd` | Maven Wrapper script for Windows |
| `pom.xml` | Maven project configuration |
| `testng.xml` | TestNG suite configuration |
| `.settings/` | Eclipse project settings |
| `target/` | Generated Maven build output |

The `.settings/` and `target/` directories are currently present locally, but they are excluded from Git.

---

# 8. Step 7 — Configure Maven Wrapper

Maven Wrapper allows developers to execute a project using a predefined Maven version without manually installing that exact Maven version globally.

### 8.1 Why Maven Wrapper?

Imagine two developers working on the same automation framework:

- Developer A has Maven 3.9.9.
- Developer B has Maven 3.8.x.

Differences between Maven versions can sometimes affect build behavior.

Maven Wrapper helps standardize the Maven version used by both developers.

### 8.2 Generate Maven Wrapper

The command used to generate the wrapper is:

```bash
mvn -N wrapper:wrapper -Dmaven=3.9.9
```

Explanation:

| Part | Meaning |
|---|---|
| `mvn` | Runs installed Maven |
| `-N` | Non-recursive execution |
| `wrapper:wrapper` | Generates Maven Wrapper files |
| `-Dmaven=3.9.9` | Specifies Maven distribution version |

### 8.3 Verify wrapper files

```bash
find .mvn -maxdepth 2 -type f -print
```

Our project contains:

```text
.mvn/wrapper/maven-wrapper.properties
```

The wrapper scripts are:

```text
mvnw
mvnw.cmd
```

### 8.4 Inspect wrapper configuration

```bash
cat .mvn/wrapper/maven-wrapper.properties
```

Our configuration:

```properties
wrapperVersion=3.3.4

distributionType=only-script

distributionUrl=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/3.9.9/apache-maven-3.9.9-bin.zip
```

Explanation:

- `wrapperVersion`: Maven Wrapper implementation version.
- `distributionType`: Uses the script-based wrapper distribution.
- `distributionUrl`: Specifies where Maven 3.9.9 is downloaded from.

### 8.5 Make the wrapper executable

```bash
chmod +x mvnw
```

This gives the wrapper script executable permission on macOS/Linux.

### 8.6 Verify Maven Wrapper

```bash
./mvnw -version
```

Our verified output:

```text
Apache Maven 3.9.9

Java version: 21.0.5
Vendor: Oracle Corporation
OS: mac os x
Architecture: aarch64
```

**Important:** Maven Wrapper standardizes Maven, but it does not install Java. Java must still be available on the machine executing the build.

---

# 9. Step 8 — Configure pom.xml

The `pom.xml` file is the central configuration file of a Maven project.

POM stands for Project Object Model.

It contains information such as:
- Project identity.
- Project version.
- Dependencies.
- Plugins.
- Java compiler settings.
- Build configuration.

### 9.1 Initial pom.xml configuration

Our updated POM:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<project xmlns="http://maven.apache.org/POM/4.0.0"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="http://maven.apache.org/POM/4.0.0
         https://maven.apache.org/xsd/maven-4.0.0.xsd">

    <modelVersion>4.0.0</modelVersion>

    <groupId>com.vinay.automation</groupId>
    <artifactId>automation-selenium</artifactId>
    <version>1.0-SNAPSHOT</version>

    <properties>
        <maven.compiler.release>21</maven.compiler.release>
        <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    </properties>

</project>
```

### 9.2 Understand Maven coordinates

```xml
<groupId>com.vinay.automation</groupId>
<artifactId>automation-selenium</artifactId>
<version>1.0-SNAPSHOT</version>
```

| Element | Explanation |
|---|---|
| `groupId` | Identifies the organization or project namespace |
| `artifactId` | Identifies the project |
| `version` | Identifies the current project version |

Together, these values identify a Maven artifact.

### 9.3 Understand Java compiler properties

```xml
<properties>
    <maven.compiler.release>21</maven.compiler.release>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
</properties>
```

`maven.compiler.release` ensures compilation follows Java 21 language and API rules.

`project.build.sourceEncoding` standardizes source-file encoding to UTF-8.

---

# 10. Step 9 — Configure .gitignore

Not every project file should be tracked by Git.

Some files are generated automatically, while others are specific to an individual developer's machine or IDE.

We use `.gitignore` to prevent unnecessary files from being added to version control.

### 10.1 Our current .gitignore

```gitignore
# Maven
target/

# Eclipse
.classpath
.project
.settings/

# IntelliJ
.idea/

# macOS
.DS_Store

# Logs
*.log

# Generated test artifacts
screenshots/
reports/
test-output/
```

### 10.2 Explanation

| Pattern | Why it is ignored |
|---|---|
| `target/` | Generated Maven build output |
| `.classpath` | Eclipse-specific classpath configuration |
| `.project` | Eclipse project metadata |
| `.settings/` | Eclipse workspace/project settings |
| `.idea/` | IntelliJ project metadata |
| `.DS_Store` | macOS Finder metadata |
| `*.log` | Generated log files |
| `screenshots/` | Generated test screenshots |
| `reports/` | Generated reports |
| `test-output/` | TestNG generated output |

### 10.3 Verify ignored files

```bash
git check-ignore -v target/
```

Our verified result:

```text
.gitignore:2:target/ target/
```

This confirms that Git is correctly ignoring the Maven target directory.

**Important:** `.gitignore` does not delete existing files. It prevents matching untracked files from being added to Git.

Also, generated reports and screenshots can later be preserved as CI build artifacts even if they are excluded from Git.

---

# 11. Step 10 — Configure TestNG XML

We already have an initial `testng.xml` file.

Current configuration:

```xml
<?xml version="1.0" encoding="UTF-8"?>

<!DOCTYPE suite SYSTEM "https://testng.org/testng-1.0.dtd">

<suite name="Suite">
    <test thread-count="5" name="Test">
    </test>
</suite>
```

### What is TestNG?

TestNG is a testing framework for Java.

It provides:
- Test annotations.
- Assertions.
- Test grouping.
- Data-driven testing.
- Test dependencies.
- Parallel execution.
- Test suite configuration.

### What does testng.xml do?

It defines which tests should run and how they should be organized.

Our current suite is empty. We will add actual test classes and configure suite execution later.

The `thread-count="5"` attribute is currently present, but it does not mean five tests are running. We will configure parallel execution when we introduce multiple tests.

---

# 12. Step 11 — Initialize Git Repository

Git was initialized inside our project directory.

### 12.1 Initialize Git

```bash
git init
```

Result:

```text
Initialized empty Git repository in
/Users/vinay/Coding/AutomationSelenium/.git/
```

Git created the `.git` directory, which stores the repository's history and metadata.

### 12.2 Verify Git status

```bash
git status
```

Our branch:

```text
On branch main
No commits yet
```

Initially, project files appeared as untracked files.

### 12.3 Stage project files

We explicitly selected the important files instead of blindly adding everything.

```bash
git add .gitignore .mvn mvnw mvnw.cmd pom.xml testng.xml
```

### 12.4 Review staged files

```bash
git status
```

The following six items were staged:

```text
.gitignore
.mvn/wrapper/maven-wrapper.properties
mvnw
mvnw.cmd
pom.xml
testng.xml
```

### 12.5 Review staged changes

```bash
git diff --cached --stat
```

Verified result:

```text
6 files changed, 532 insertions(+)
```

This allowed us to inspect the changes before committing.

---

# 13. Step 12 — Create the First Git Commit

Once the staged files were verified, we created the first commit.

### 13.1 Commit command

```bash
git commit -m "Initial project setup - Maven Wrapper and Git"
```

### 13.2 Verified commit

```text
[main (root-commit) 1c8f34a]
Initial project setup - Maven Wrapper and Git

6 files changed, 532 insertions(+)
```

Our first commit ID:

```text
1c8f34a
```

### 13.3 Verify commit history

```bash
git log -1 --oneline
```

Result:

```text
1c8f34a (HEAD -> main)
Initial project setup - Maven Wrapper and Git
```

### 13.4 Verify working tree

```bash
git status
```

Final result:

```text
On branch main
nothing to commit, working tree clean
```

This confirms that all staged changes were committed successfully and there are no outstanding tracked or untracked changes.

---

# 14. Step 13 — Validate the Maven Project

Before considering the setup complete, we executed Maven validation commands.

### 14.1 Validate project configuration

```bash
./mvnw validate
```

Purpose:

Checks whether the Maven project is correctly configured and can proceed through the validation lifecycle phase.

Result:

```text
BUILD SUCCESS
```

### 14.2 Clean generated build output

```bash
./mvnw clean
```

Purpose:

Removes the project's generated `target/` directory.

This helps avoid accidentally using old compiled classes or generated build files.

Result:

```text
BUILD SUCCESS
```

### 14.3 Verify wrapper and Java versions

```bash
./mvnw -version
```

Verified versions:

```text
Apache Maven 3.9.9
Java 21.0.5
```

---

# 15. Final Project Environment Summary

| Component | Current configuration | Status |
|---|---|---|
| OS | macOS, Apple Silicon | Verified |
| Java | Oracle JDK 21.0.5 | Verified |
| Git | 2.54.0 | Verified |
| Global Maven | 3.9.9 | Verified |
| Maven Wrapper | 3.9.9 | Verified |
| Docker | 29.9.3 | Verified |
| Docker Compose | 5.7.0 | Verified |
| Eclipse | Development IDE | Project files present |
| POM | Java 21 configured | Validated |
| TestNG XML | Initial empty suite | Created |
| Git repository | Local `main` branch | Initialized |
| First commit | `1c8f34a` | Completed |
| Remote Git repository | Not configured | Pending |

---

# 16. Commands Reference — Quick Setup Checklist

These are the commands useful for future reference.

### Environment verification

```bash
java -version
javac -version
git --version
mvn -version
docker --version
docker compose version
docker run hello-world
```

### Navigate to the project

```bash
cd ~/Coding/AutomationSelenium
```

### Verify Maven Wrapper

```bash
./mvnw -version
```

### Maven validation and cleanup

```bash
./mvnw validate
./mvnw clean
```

### Git commands

```bash
git status
git add .
git diff --cached --stat
git commit -m "Your commit message"
git log --oneline
```

### Verify ignored files

```bash
git check-ignore -v target/
```

---

# 17. Current Progress and Upcoming Work

## Completed

- [x] Java 21 environment verified
- [x] Git installed and verified
- [x] Global Maven 3.9.9 configured
- [x] Docker and Docker Compose verified
- [x] Project directory created/selected
- [x] Maven Wrapper configured
- [x] `pom.xml` created and validated
- [x] `.gitignore` configured
- [x] Initial TestNG XML created
- [x] Git repository initialized
- [x] First commit created
- [x] Working tree verified clean

## Upcoming implementation roadmap

| Phase | Work |
|---|---|
| 2 | Add Selenium and TestNG dependencies |
| 3 | Create first Java Selenium test |
| 4 | Learn locators, waits and WebElement interactions |
| 5 | Implement Page Object Model |
| 6 | Build DriverFactory and BaseTest |
| 7 | Add configuration and reusable utilities |
| 8 | Integrate Cucumber BDD |
| 9 | Add reporting and logging |
| 10 | Add API testing and test-data management |
| 11 | Implement parallel execution |
| 12 | Integrate Selenium Grid and Docker |
| 13 | Configure CI/CD using Jenkins or GitHub Actions |
| 14 | Production-readiness improvements |

---

## Final Note

We have completed the **initial project foundation**, not the complete Selenium automation framework.

The next phase will introduce Selenium WebDriver and TestNG dependencies. We will continue adding components incrementally, validating each stage and committing stable changes to Git.

The goal is to understand not only how to build the framework, but also why each component exists and how it fits into a real-world enterprise automation architecture.
