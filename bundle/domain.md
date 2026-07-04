---
type: Agent Guideline
description: Agentic prompts for implementing business logic
---

# Turma6 OOP Application
## Application Domain

This document describes the application's guidelines for the business domain, i.e. how to proceed with the library management.

The guidelines are the following:

- An user must be registered in order to take a book from the library
- An user is considered `REGULAR` (column `users.status`) if there are no pending books to be delivered back
    + Else, the user is considered `PENDING` and **MUST NOT take any other books from the library**
- Any book taken from the store must be returned in 30 days, or checked in to extend the user's time with said book