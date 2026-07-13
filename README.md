# Student Web

A Java web application for managing student records, built using the **MVC (Model-View-Controller)** architecture on Apache Tomcat.

## Overview

This project demonstrates a full Java EE-style web app with clear separation of concerns:

- **Model** — Java classes representing student data
- **View** — JSP pages for the user interface
- **Controller** — Servlets handling requests and coordinating between model and view
- **Database Connection** — JDBC-based connection layer to MySQL

## Tech Stack

- Java (Servlets, JSP)
- JDBC (MySQL connector)
- Apache Tomcat 9
- Eclipse IDE

## Project Structure

```
src/main/java/com/nist/Studentweb/
├── controller/         # Servlets handling HTTP requests
├── model/               # Student data model classes
└── databaseconnection/  # JDBC connection setup

src/main/webapp/
├── WEB-INF/             # Deployment descriptor (web.xml)
└── *.jsp                # JSP views
```

## How It Works

1. A JSP page collects or displays student data.
2. A servlet (controller) receives the request, processes it, and interacts with the model.
3. The model communicates with the MySQL database via the `DatabaseConnection` class.
4. Results are sent back to the JSP for display.

## Notes

This was built as an academic learning project to practice Java EE fundamentals — Servlets, JSP, JDBC, and MVC architecture — using Apache Tomcat as the application server.
