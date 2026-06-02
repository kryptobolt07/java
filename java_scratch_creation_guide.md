# Step-by-Step Guide: Writing the Practicals From Scratch in IntelliJ (Spring Initializr Native)

If you are required to write the code yourself and create the projects from scratch, this guide walks you through setting up a blank project, importing dependencies via Spring Initializr, and writing the code step-by-step in **IntelliJ IDEA**.

---

## 📚 Project 1: Console Library Management (Pure JDBC) from Scratch

This is a standalone Java application that uses Maven to manage the database driver, but doesn't use Spring Boot.

### Step 1: Create a New Maven Project in IntelliJ
1. Open IntelliJ IDEA.
2. Click **New Project** (or **File > New > Project...**).
3. Configure the settings:
   - **Name:** `library-management`
   - **Build System:** **Maven**
   - **JDK:** Select **Java 17** or **Java 21**.
   - **Add sample code:** Uncheck this.
4. Click **Create**.

### Step 2: Configure `pom.xml` (Add H2 Database Driver)
Open the generated `pom.xml` file in the root of your project, and add the dependency for the H2 database inside the `<dependencies>` tag:

```xml
<dependencies>
    <!-- H2 Database Engine Driver -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <version>2.2.224</version>
    </dependency>
</dependencies>
```
*Note: Make sure to click the **Reload Maven** button in IntelliJ to download the H2 driver.*

### Step 3: Write the Database Config (`DatabaseConfig.java`)
1. In the Project pane, navigate to `src/main/java`.
2. Right-click `java` folder > **New > Package** (e.g., `com.library`).
3. Right-click the new package > **New > Java Class** named `DatabaseConfig`.
4. Write the database connection logic:
```java
package com.library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    // In-memory H2 URL. DB_CLOSE_DELAY=-1 keeps the database alive as long as the application runs
    private static final String URL = "jdbc:h2:mem:library_db;DB_CLOSE_DELAY=-1";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
```

### Step 4: Write the Services and Queries (`LibraryService.java`)
1. Create a new Java Class named `LibraryService`.
2. This class is where you write SQL statements and execute them via JDBC. Here is the template to write:
```java
package com.library;

import java.sql.*;

public class LibraryService {
    
    // Create tables dynamically on start
    public void initializeDatabase() {
        String createBooksTable = "CREATE TABLE IF NOT EXISTS books (" +
                "id INT AUTO_INCREMENT PRIMARY KEY, " +
                "title VARCHAR(255) NOT NULL, " +
                "author VARCHAR(255) NOT NULL)";
        
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {
            stmt.execute(createBooksTable);
            System.out.println("Tables created successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Insert data (PreparedStatement prevents SQL injection)
    public void addBook(String title, String author) {
        String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, title);
            pstmt.setString(2, author);
            pstmt.executeUpdate();
            System.out.println("Book added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Read data (ResultSet)
    public void viewBooks() {
        String sql = "SELECT * FROM books";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + 
                                   " | Title: " + rs.getString("title") + 
                                   " | Author: " + rs.getString("author"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
```

### Step 5: Write the Main Loop (`Application.java`)
1. Create a class named `Application`.
2. Write a `main` method that displays a simple text menu and calls the service methods:
```java
package com.library;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        LibraryService service = new LibraryService();
        service.initializeDatabase(); // Set up tables

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n1. Add Book  2. View Books  0. Exit");
            System.out.print("Choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            if (choice == 1) {
                System.out.print("Enter Title: ");
                String title = scanner.nextLine();
                System.out.print("Enter Author: ");
                String author = scanner.nextLine();
                service.addBook(title, author);
            } else if (choice == 2) {
                service.viewBooks();
            } else {
                break;
            }
        }
    }
}
```

---

## 🌐 Projects 2, 3, & 4: Creating Spring Boot Apps using Spring Initializr

Spring Initializr (`start.spring.io`) is the official web-based tool provided by the Spring team to bootstrap Spring Boot projects. It generates a pre-configured directory structure and a ready-to-run Maven `pom.xml` based on the checkboxes you select.

### Step 1: Bootstrap the Projects with Spring Initializr

For both the **REST API** (Employee Management) and the **MVC Web App** (Product Dashboard), follow these exact instructions:

1. Open your web browser and go to: **[start.spring.io](https://start.spring.io/)**
2. Set the Project settings on the left panel:
   * **Project:** Choose **Maven** *(Highly recommended for Java developers, it handles downloads automatically)*.
   * **Language:** **Java**
   * **Spring Boot:** Choose the latest stable version (e.g. `3.x.x`). Avoid versions with `(SNAPSHOT)` or `(RC)`.
   * **Project Metadata:**
     * **Group:** `com.example`
     * **Artifact:** `employee-api` (for Practical 3) or `product-dashboard` (for Practical 4)
     * **Name:** `employee-api` or `product-dashboard`
     * **Package name:** `com.example.employeeapi` or `com.example.productdashboard`
     * **Packaging:** **Jar**
     * **Java:** Choose **17** or **21** (matches your installed JDK).
3. **Select Dependencies** on the right panel (Click **ADD DEPENDENCIES...**):
   * **For Practical 2 & 3 (Employee REST API):**
     * `Spring Web` (includes embedded Tomcat server, routing, and JSON converters).
     * `Spring Data JPA` (handles database schema creation and SQL transactions automatically).
     * `H2 Database` (provides the fast, in-memory SQL database engine).
     * `Lombok` *(Optional but recommended)* (automatically generates getters, setters, and constructors to save typing).
   * **For Practical 4 (Product Dashboard):**
     * Add `Thymeleaf` (the template view engine used to build responsive HTML pages).
     * Add `Spring Web`, `Spring Data JPA`, `H2 Database`, and `Lombok`.
4. Click the **GENERATE** button at the bottom of the page.
5. This downloads a `.zip` file (e.g. `employee-api.zip`). Extract this zip file.
6. Open IntelliJ, go to **File > Open**, select the extracted folder, and let Maven import the project.

---

### Step 2: Define your Entities (JPA Model Mapping)
Create a new package called `model` and write classes that will automatically translate into database tables:

```java
package com.example.employeeapi.model;

import jakarta.persistence.*;

@Entity // Registers this class as a database table
@Table(name = "employees") // Specifies custom database table name
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment primary key
    private Long id;

    private String firstName;
    private String lastName;
    private String email;
    private String department;

    // Required: Default No-Argument Constructor (Used by JPA internally)
    public Employee() {}

    // Constructor for manual object creation
    public Employee(String firstName, String lastName, String email, String department) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.department = department;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
}
```

---

### Step 3: Create Repository Interfaces (Data Access Layer)
Define standard operations without writing raw SQL database queries. Spring Data JPA generates these queries behind the scenes:

1. Create a package called `repository`.
2. Create a Java Interface named `EmployeeRepository`:
```java
package com.example.employeeapi.repository;

import com.example.employeeapi.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // Standard CRUD (save, delete, findById, findAll) are inherited instantly!
}
```

---

### Step 4: Create Controllers

#### Option A: Write a REST Controller (Practical 3 - RESTful API)
Create a `controller` package and add an API controller class returning JSON data:
```java
package com.example.employeeapi.controller;

import com.example.employeeapi.model.Employee;
import com.example.employeeapi.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController // Tells Spring to convert returned objects to JSON responses
@RequestMapping("/api/employees") // Base URL endpoint path
public class EmployeeController {

    @Autowired
    private EmployeeRepository repository;

    @GetMapping
    public List<Employee> getAll() {
        return repository.findAll();
    }

    @PostMapping
    public Employee create(@RequestBody Employee employee) {
        return repository.save(employee);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
```

#### Option B: Write an MVC View Controller (Practical 4 - Web Dashboard)
In your `product-dashboard` project, you want to return actual HTML pages. Use `@Controller` instead of `@RestController`:
```java
package com.example.productdashboard.controller;

import com.example.productdashboard.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller // Tells Spring to resolve return values as HTML templates
public class ProductController {

    @Autowired
    private ProductRepository repository;

    @GetMapping("/products")
    public String listProducts(Model model) {
        // Model allows you to push attributes into the HTML document
        model.addAttribute("products", repository.findAll());
        return "products"; // Refers to products.html under src/main/resources/templates/
    }
}
```

---

### Step 5: Create a View File (Thymeleaf UI)
If using Option B (Practical 4), map data to HTML templates:
1. Navigate to `src/main/resources/templates`.
2. Create an HTML file named `products.html`.
3. Use Thymeleaf tags (`th:each`, `th:text`) to dynamically bind backend objects to your page:
```html
<!DOCTYPE html>
<html xmlns:th="http://www.thymeleaf.org">
<head>
    <meta charset="UTF-8">
    <title>Product Catalog</title>
</head>
<body>
    <h1>Product Inventory Catalog</h1>
    <table border="1">
        <thead>
            <tr>
                <th>Product Name</th>
                <th>Price ($)</th>
            </tr>
        </thead>
        <tbody>
            <!-- Loops through list and prints detail fields -->
            <tr th:each="prod : ${products}">
                <td th:text="${prod.name}">Placeholder Name</td>
                <td th:text="${prod.price}">0.00</td>
            </tr>
        </tbody>
    </table>
</body>
</html>
```
