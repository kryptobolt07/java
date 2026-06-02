# Java Web Development: Core Technologies & Libraries Guide

This document provides a comprehensive, beginner-friendly guide to all the libraries and technologies used in your practical projects. It explains **what they do**, **why they are used**, and **how they function** within the context of your practical applications.

---

## 🏛️ 1. Maven (Project Management & Build Automation)

### What it is & Why we use it
When developing a Java application, you need external libraries (drivers, framework files, HTML parsers) to run your code. In the early days, developers had to manually download `.jar` files from various websites, paste them into their IDE folder, and manually manage updates. 
**Maven** automates this. You define all required libraries in a single XML file called `pom.xml` (Project Object Model), and Maven automatically:
1. Downloads them from a central remote repository (Maven Central).
2. Manages dependencies recursively (e.g., if library A needs library B, Maven fetches both).
3. Compiles, packages, and runs your project commands.

### How it is used in the projects
* **In all projects:** The `pom.xml` file controls the project setup. You specify your Java SDK version and list dependencies.
* **In Spring Boot projects:** The parent tag in `pom.xml` points to `spring-boot-starter-parent`. This acts as a template, importing preset, compatible versions of all standard web libraries so that they work together without configuration clashes.

---

## 💾 2. JDBC & H2 Database (Database Access Layer)

### What they are & Why we use them
* **JDBC (Java Database Connectivity):** A default Java API that defines how Java applications connect and interact with relational databases using SQL commands. It provides standard classes like `Connection`, `PreparedStatement`, and `ResultSet`.
* **H2 Database:** A lightweight database written in Java. It can run **in-memory**, meaning the database is created dynamically inside the computer's RAM when you start the program and is wiped completely when the program stops. It requires zero installation, making it perfect for development.

### How they are used in the projects
* **In Project 1 (Console Library System):**
  We use JDBC directly to establish a connection to H2, create tables dynamically, and write SQL inputs manually.
  * **`DriverManager.getConnection()`**: Connects to the H2 database memory space.
  * **`PreparedStatement`**: Safe SQL template execution. For example:
    ```java
    String sql = "INSERT INTO books (title, author) VALUES (?, ?)";
    PreparedStatement pstmt = conn.prepareStatement(sql);
    pstmt.setString(1, "The Great Gatsby");
    ```
    This separates the SQL template structure from the user data input, preventing database injection hacks.

---

## 🍃 3. Spring Boot (The Modern Java Web Framework)

### What it is & Why we use it
Traditional Spring framework configurations required writing hundreds of lines of complex XML files just to configure database endpoints, server routing, and HTML rendering.
**Spring Boot** changes this by introducing the concept of **"Convention over Configuration."** It automatically detects what libraries are on your classpath and configures them automatically (e.g. if it sees the H2 dependency, it automatically configures a database instance for you). It also comes with an **embedded Tomcat web server** built-in, meaning you run your project as a standard runnable Java application (like a desktop app), and it launches a web server on port `8080` automatically.

---

## 🗄️ 4. Spring Data JPA & Hibernate (Object-Relational Mapping)

### What they are & Why we use them
In standard JDBC, writing SQL query statements (like `INSERT`, `UPDATE`, `SELECT`) manually for every table becomes tedious.
* **Hibernate (ORM):** Translates Java Objects directly into relational database tables and vice-versa. Instead of writing SQL rows, you work with regular Java objects.
* **Spring Data JPA:** A higher-level abstraction built on top of Hibernate. It allows you to build a database access layer simply by defining empty interface files (Repositories). It creates standard SQL queries under the hood automatically.

### How they are used in the projects
* **In Projects 2, 3, & 4:**
  Instead of writing database connection classes, we define annotations on our Model classes:
  * **`@Entity`** tells Spring that this Java class should be turned into a database table.
  * **`@Id`** and **`@GeneratedValue`** declare the primary key.
  Then we write an interface extending **`JpaRepository`**:
  ```java
  public interface EmployeeRepository extends JpaRepository<Employee, Long> {}
  ```
  By simply declaring this interface, Spring automatically lets you write `repository.save(employee)`, `repository.findAll()`, or `repository.deleteById(1L)` in your Controllers without writing a single line of SQL.

---

## 🌐 5. Spring Web (REST Controllers & API Handlers)

### What it is & Why we use it
To build a web application or API, you need code that listens to HTTP requests (such as someone entering a website URL or sending data from a mobile app). **Spring Web** handles request-routing, converting incoming HTTP JSON streams into Java objects, and converting Java objects back into outgoing JSON.

### How it is used in the projects
* **In Project 3 (Employee REST API):**
  We use the **`@RestController`** annotation on our controller class.
  * When a client sends a **GET** request to `http://localhost:8080/api/employees`, the controller maps it using **`@GetMapping`** and returns a list of Employee objects.
  * Spring Web automatically serializes (converts) this Java List into a clean JSON array structure before sending it back to the client browser.
  * For creating resources, **`@RequestBody`** reads the incoming JSON payload and maps it directly into an `Employee` Java object.

---

## 🎨 6. Thymeleaf (Server-Side HTML Rendering)

### What it is & Why we use it
For applications that need a graphical user interface (GUI) inside the web browser, we use **Thymeleaf**. 
Thymeleaf is an HTML template engine. You write standard HTML files, but add custom attributes prefixed with `th:`. When a user requests a page, Spring Boot processes the HTML, replaces the Thymeleaf placeholders with real data from the database, and serves a plain, fully-rendered HTML page to the browser.

### How it is used in the projects
* **In Project 4 (Product Dashboard):**
  In the controller class, we return a String value matching the name of our HTML template (e.g., `return "products"`). We pass the database list using a `Model` object:
  ```java
  model.addAttribute("products", repository.findAll());
  ```
  In `products.html`, Thymeleaf loops through the database results and generates table rows:
  ```html
  <tr th:each="prod : ${products}">
      <td th:text="${prod.name}">Placeholder Name</td>
  </tr>
  ```
  The user's browser only receives the finished HTML, keeping the database access logic hidden on the server.

---

## 🏷️ 7. Lombok (Boilerplate Code Reducer)

### What it is & Why we use it
Java is historically known for being verbose, requiring you to write dozens of getters, setters, toString methods, and constructors for every simple data class. **Lombok** uses annotations to generate all of this behind the scenes during compilation, keeping your source code files clean and readable.

### How it is used in the projects
By writing annotations like `@Getter`, `@Setter`, and `@NoArgsConstructor` above your class definitions, Lombok automatically generates the required methods. 
* *Note: If using Lombok, make sure to install the **Lombok Plugin** in IntelliJ and enable **Annotation Processing** under **Settings > Build, Execution, Deployment > Compiler > Annotation Processors**.*
