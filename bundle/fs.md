---
type: Agent Guideline
description: Agentic prompts for the project's file structure
---

# Turma6 OOP Application
## File Structure

This is the file structure of the Library Management application project.
The guidelines here described MUST BE FOLLOWED accordingly.

```
bundle/ → current directory, contains the agentic descriptions for creating code
    index.md → contains the general guidelines of the implementation
src/main/
    java/
        controllers/ → package for Controller classes, implement routing
        services/ → package for Service classes, implement business rules logic
        entity/ → package for Entity classes, implement database logic
        dto/ → package for DTO classes, implement types validation for forms
    resources/
        templates/ → Frontend templates (using Thymeleaf)
        application.yml
docker-compose.yml → contains the Docker container for MySQL
```