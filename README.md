# J-Odessey

## Project Description

*This is under construction when the project is completed enough to be hosted this line will be removed and the repo will be updated with access instructions*

The primary motivation for this project is to stay sharp and showcase my skillsets with Java, Angular, and React on a project with real world usability.

This is my own spin on job-hunt organization tools offered by companies like [teal](https://tealhq.com) and [jobright](https://jobright.ai). 

The spin here being a design focused more on long running tracking of your job and project history. Additionally, the app will be more technically focused (hard skills, technical interview tracking categories etc.).

The main idea is that preparing for a job search could take place long before you begin applying. Trying to recall everything that you've done over a career in technical level detail, off of the top of your head is very difficult if not impossible if you want to do it accurately. Remembering the details of problems solved, solutions built, and skills developed is something that should take place in (semi) real time ideally. Then, when you need to job hunt you can then pull from this central hub of historical information. This application would help you to take inventory, organize, and later recall and present your skills, experiences, and other relevant information about you as a candidate.

### Alpha Feature Overview

- Backfill your experience, skills, and projects.
- Track job applications via an expanded web view
- Quick view and add applications via a side panel chrome extension

## Repo Details

This repo is a polyglot mono-repo that uses the following technologies:

- **Java** - The primary language used for backend development.
- **Angular** - A front-end framework used to build the main application.
- **React** - Another front-end framework, in this case lighter weight, used to build the side panel chrome extension.
- **Database** - PostgreSQL is used as the database.

If there were a need for fine grained isolation of permissions between the various components of the application, the repo could be split into seperate stand alone projects. Currently, since this is a solo project one repo with isolated subsystems is sufficient.

## Rough ER Diagram Plan

A rough outline of the database schema for reference:

![ER Diagram](./assets/j-odessey-dbschema.png)

## Development Details

The application is being created in roughly vertical slices. The ER diagram highlights which tables have been built (in green), giving you a rough idea of which slice of the application is being worked on. The database tables are the first to be created From each slice. 

## Backend Conventions, Choices, & Details

- For this application, I've chosen to annotate all services with Transaction. Although Spring does provide a default of Transaction read-only true. This is so that it is just obvious where the boundary is for all transactions, rather than anyone guessing at the boundary based on what they know about the framework being used.