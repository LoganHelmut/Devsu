# Serenity BDD Test Project (POM Design Pattern)

A UI test automation framework (Serenity BDD + Selenium + Java + POM) using **Java 20** and **Gradle 8.10 (via wrapper)**.

## 🚀 Video Results

1. Link to video with results IU Testing:
   ```bash
   https://jam.dev/c/f61f811e-e540-4564-9701-758ca81c3915

## ✅ Requirements

- Java 20 installed (`java -version`)
- Git installed (optional)
- Gradle is not required (uses wrapper)

## 🛠 Setup

1. Clone the repository:
   ```bash
   git clone https://github.com/LoganHelmut/Devsu.git
   cd serenity-project

## 🚀 Running Tests

1. Clean the project:
   ```bash
   ./gradlew clean
2. Run tests and generate the Serenity report:
   ```bash
   ./gradlew test aggregate
3. After test execution, open:
   ```bash
   target/site/serenity/index.html
## 🧠 Notes

- Make sure your IDE is configured to use Java 20 as the project SDK.
- Gradle wrapper version is configured in gradle/wrapper/gradle-wrapper.properties.

3. Project Structure (POM - Page Object Model):
   ```bash 
   📁 src/test/java
   └── 📦 demoblaze.ui.serenity.automation
   ├── 📁 definitions
   │   ├── 🧾 HomeDefinition.java
   ├── 📁 pageobjects
   │   ├── 🧾 HomePage.java
   ├── 📁 runners
   │   └── 🧾 AutomationRunner.java
   ├── 📁 steps
   │   ├── 🧾 HomeStep.java
   └── 📁 utils
   
   📁 src/test/resources
   ├── 📁 driver
   │   └── 🧩 chromedriver.exe
   └── 📁 features
       └── 🟩 home.feature
   📁 target
   ├── 📁 cucumber-reports
   ├── 📁 site
   
