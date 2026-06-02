# Final Project Directory Trees

Here is a visual map showing the file structures of each of the three projects once fully built. Use these structure trees to confirm that your packages, folders, and files are placed in the correct directories within **IntelliJ IDEA**.

---

## 📚 Project 1: Console Library Management (Pure JDBC)
This project is structured as a standard Maven application without the Spring framework.

```text
library-management/                       # Root project folder
├── pom.xml                               # Maven dependency file (contains H2 driver)
└── src/
    └── main/
        └── java/                         # Root folder for Java source files
            └── com/
                └── library/              # Main base package
                    ├── Application.java  # Menu options and main execution loop
                    ├── DatabaseConfig.java # Establishes H2 database connection
                    └── LibraryService.java # Runs SQL queries (Create, Read, Update, Delete)
```

---

## 🌐 Project 2: Employee Management System (RESTful API)
This project is built using Spring Boot via Spring Initializr. It exposes endpoints that return JSON data.

```text
employee-api/                             # Root project folder
├── pom.xml                               # Maven dependency configuration
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── employeeapi/      # Base package
        │               ├── RestfulApplication.java # Entry point for launching the app
        │               ├── controller/
        │               │   └── EmployeeController.java # Routes REST HTTP calls (GET, POST, DELETE)
        │               ├── model/
        │               │   └── Employee.java           # JPA Entity class representing database table
        │               └── repository/
        │                   └── EmployeeRepository.java # JPA database access layer interface
        └── resources/
            └── application.properties    # Configuration file (ports, in-memory DB settings)
```

---

## 🖥️ Project 3: Product Dashboard (MVC with Thymeleaf UI)
This project is built using Spring Boot via Spring Initializr. It serves dynamic HTML pages configured with css styling.

```text
product-dashboard/                        # Root project folder
├── pom.xml                               # Maven configuration (contains Web, JPA, H2, Thymeleaf)
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── example/
        │           └── productdashboard/ # Base package
        │               ├── ProductDashboardApplication.java # Application startup entry point
        │               ├── controller/
        │               │   └── ProductController.java # Maps URL request to Thymeleaf view
        │               ├── model/
        │               │   └── Product.java           # JPA Entity class mapped to products table
        │               └── repository/
        │                   └── ProductRepository.java # Database queries interface
        └── resources/
            ├── application.properties    # Server settings and H2 console settings
            ├── static/                   # Static browser files
            │   └── css/
            │       └── style.css         # Styling sheet for the frontend layout
            └── templates/                # Thymeleaf HTML templating folder
                ├── product-detail.html   # HTML view details page
                └── products.html         # HTML listing page
```
