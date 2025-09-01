# Jenkins Maven Sample Project

This is a **minimal Maven project** with a Jenkins pipeline (`Jenkinsfile`) that demonstrates how to run a **distributed pipeline**:
- Compilation (`mvn package -DskipTests`) runs on the **compile node**.
- Tests (`mvn test`) run on the **test node**.
- Results are collected and published by Jenkins.

---

## 📂 Project Structure
```
jenkins-maven-sample/
├── pom.xml
├── Jenkinsfile
├── src
│   ├── main/java/com/example/App.java
│   └── test/java/com/example/AppTest.java
```

- **App.java**: Contains simple `greet` and `add` methods.
- **AppTest.java**: Contains JUnit tests (1 passing, 1 failing for demo).
- **pom.xml**: Maven configuration (JDK 11 + JUnit 4).
- **Jenkinsfile**: Defines the pipeline stages.

---

## ⚙️ Prerequisites
- Jenkins installed and running.
- Two Jenkins nodes configured:
  - **slave-compile** with label `compile`
  - **slave-test** with label `test`
- Tools installed or auto-provisioned via Jenkins:
  - JDK 11 (configured as `jdk11`)
  - Maven 3 (configured as `Maven3`)

---

## 🚀 Running the Pipeline
1. Upload this project to a Git repository.
2. In Jenkins:
   - Create a **Pipeline job**.
   - Set the SCM to your Git repository.
   - Jenkins will automatically detect the `Jenkinsfile`.
3. Run the job:
   - **Stage 1: Checkout** → Clones the repo on `compile` node.
   - **Stage 2: Compile / Package** → Runs `mvn package -DskipTests` on `compile` node.
   - **Stage 3: Run Tests** → Transfers files to `test` node and runs `mvn test`.

---

## 📊 Expected Results
- Jenkins console logs will show compilation on the `compile` node and tests running on the `test` node.
- Test results:
  - `testGreet` ✅ passes
  - `testAddPass` ✅ passes
  - `testAddFail` ❌ fails (intentional demo failure)

You’ll see the test summary in Jenkins under **Test Result Trend**.

---

## 🔧 Customization
- To remove failing test, edit `AppTest.java` and fix `testAddFail`.
- To change Java version, update `pom.xml` and Jenkins tool configuration.
- To run integration tests or parallel stages, extend the `Jenkinsfile`.

---

## 🎯 Learning Outcomes
- How to configure **distributed Jenkins pipelines**.
- How to use **stash/unstash** to share workspaces across nodes.
- How to publish **JUnit reports** in Jenkins.

