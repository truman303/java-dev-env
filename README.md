# Java Dev Container

## Create a new Java project

```bash
# Create a new Java project using Kotlin (default)
gradle init \
  --type java-application \
  --dsl kotlin

# Create a new Java project using Groovy
gradle init \
  --type java-application \
  --dsl groovy

# Create a new Java project using Kotlin, JUnit 5, and Gradle
gradle init \
  --type java-application \
  --dsl kotlin \
  --test-framework junit-jupiter \
  --package my.project \
  --into ./my-project \
  --project-name my-project  \
  --no-split-project  \
  --java-version 17

```
