Java Application Using Gradle

About the Project

This is a simple Java application developed using Gradle. It demonstrates build automation, dependency management, and CI/CD using GitHub Actions.

Technologies Used

- Java 21
- Gradle
- JUnit
- Guava
- Visual Studio Code
- Git and GitHub
- GitHub Actions

Features

- Java application with a main class.
- Automated project building using Gradle.
- Dependency management through Gradle.
- Automated CI workflow using GitHub Actions.
- JAR artifact generation and upload.

Build and Run

Build the application:

./gradlew clean build

Run the application:

./gradlew run

CI/CD Workflow

The GitHub Actions workflow:

1. Checks out the repository.
2. Sets up JDK 21.
3. Configures Gradle.
4. Builds the Java application.
5. Uploads the generated JAR artifact.

The workflow runs when changes are pushed to or pull requests are created for the main branch.

Project Structure

JavaGradleApp/
├── app/
│   └── src/
├── gradle/
├── .github/
│   └── workflows/
│       └── gradle.yml
├── build.gradle
├── settings.gradle
├── gradlew
└── README.md

Author

Student Developer