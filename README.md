# jobmuse Core System

The jobmuse core system structured according to a **Screaming Architecture** and the principles of **Clean Architecture**, designed around a central database as the single source of truth and synchronous processing.

## Business Components

* **`profile-management`**: Management of candidate profiles and their versions.
* **`job-collector`**: Collection and standardization of job postings from external providers.
* **`recommendation-engine`**: Evaluation and generation of personalized recommendations via an AI service
* **`relevant-offer-management`**: Storage and display of job postings identified as relevant to the candidate.

## Prerequisites & Execution

* **Java 21+**
* **Maven 3.9+**

```bash
# Compile and execute tests of all modules
mvn test
```

## Quick script to generate the entire empty directory tree with a single command

If you're using Linux/macOS (or Git Bash), you can run this block at the root of the repository after placing the parent `pom.xml` file there

```bash
for module in profile-management job-collector recommendation-engine relevant-offer-management; do
    pkg=$(echo "module" | tr -d '-')
    mkdir -p "$module/src/main/java/com/jobmuse/$pkg"/{domain,application,infrastructure}
    mkdir -p "$module/src/test/java/com/jobmuse/$pkg"/{domain,application}
done
```