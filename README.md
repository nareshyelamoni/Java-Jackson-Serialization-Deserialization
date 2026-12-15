# Java Jackson Serialization and Deserialization

## Project Overview

This project demonstrates JSON serialization and deserialization using the Jackson ObjectMapper library in a standalone Java Maven application without using Spring Framework.

The main objective is to understand how Java objects are converted into JSON and how JSON data is converted back into Java objects, which are fundamental concepts in REST API development.

## Technologies Used

- Java 25
- Maven
- Jackson Databind
- JSON
- Eclipse IDE
- Git and GitHub

## Features

- Convert a single Java object into a JSON string.
- Convert a collection of Java objects into a JSON array.
- Generate formatted JSON using Pretty Printer.
- Read data from an external JSON file.
- Convert JSON data into a Java object.
- Implement POJO classes using encapsulation.
- Handle exceptions during JSON processing.
- Perform JSON conversion without Spring Framework.

## Project Structure

```text
JacksonIntro/
├── src/
│   └── main/
│       └── java/
│           └── com/naresh/JacksonIntro/
│               ├── App.java
│               └── model/
│                   └── Customer.java
├── json/
│   └── sample.json
├── pom.xml
├── .gitignore
└── README.md
```

## Maven Dependency

```xml
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.20.1</version>
</dependency>
```

## Implementation

### 1. Single Object Serialization

Serialization is the process of converting a Java object into JSON data.

```java
Customer customer1 = new Customer(1, "Naresh", "Hyderabad");

ObjectMapper mapper = new ObjectMapper();

String json = mapper.writeValueAsString(customer1);

System.out.println(json);
```

**Output:**

```json
{"id":1,"name":"Naresh","city":"Hyderabad"}
```

### 2. Collection Serialization

Convert a list of Customer objects into a formatted JSON array.

```java
List<Customer> list = Arrays.asList(
    customer1, customer2, customer3
);

String ja = mapper.writerWithDefaultPrettyPrinter()
                  .writeValueAsString(list);

System.out.println(ja);
```

**Output:**

```json
[
  {
    "id": 1,
    "name": "Naresh",
    "city": "Hyderabad"
  },
  {
    "id": 2,
    "name": "Mahesh",
    "city": "Hyderabad"
  },
  {
    "id": 3,
    "name": "Suresh",
    "city": "Hyderabad"
  }
]
```

### 3. JSON File Deserialization

Deserialization is the process of converting JSON data into a Java object.

**Input File: json/sample.json**

```json
{
  "id": 1,
  "name": "Vishal",
  "city": "Hyderabad"
}
```

**Java Implementation:**

```java
Customer obj = mapper.readValue(
    new File("json/sample.json"),
    Customer.class
);

System.out.println(obj);
```

**Output:**

```text
Customer [id=1, name=Vishal, city=Hyderabad]
```

## Application Workflow

```text
Serialization:

Java Object / List
        |
        v
Jackson ObjectMapper
        |
        v
JSON String / JSON Array


Deserialization:

JSON File
        |
        v
Jackson ObjectMapper
        |
        v
Java Customer Object
```

## Key Concepts Learned

| Concept | Description |
|---|---|
| ObjectMapper | Converts between Java objects and JSON |
| Serialization | Java object to JSON conversion |
| Deserialization | JSON to Java object conversion |
| writeValueAsString() | Converts Java objects into JSON strings |
| readValue() | Converts JSON data into Java objects |
| Pretty Printer | Generates formatted JSON output |
| POJO | Plain Old Java Object |
| Encapsulation | Protects data using private fields and public methods |
| Collections | Handles multiple Java objects |
| File Handling | Reads data from external JSON files |
| IOException | Handles input/output and JSON processing exceptions |
| Maven | Manages project dependencies and builds |

## How to Run the Project

### Prerequisites

- Java JDK 25
- Apache Maven
- Eclipse or IntelliJ IDEA
- Git

### Step 1: Clone the Repository

```bash
git clone https://github.com/nareshyelamoni/Java-Jackson-Serialization-Deserialization.git
```

### Step 2: Navigate to the Project

```bash
cd Java-Jackson-Serialization-Deserialization
```

### Step 3: Build the Project

```bash
mvn clean compile
```

### Step 4: Run the Application

Import the project into Eclipse as an Existing Maven Project.

Navigate to `App.java` and select:

```text
Run As → Java Application
```

Ensure that the working directory is the project root so that `json/sample.json` can be located.

### Step 5: Verify the Output

Check the console for:

- Single customer JSON output.
- Formatted customer JSON array.
- Deserialized Customer object.

## Real-World Applications

Jackson is commonly used in:

- REST API development.
- Spring Boot applications.
- Microservices communication.
- Backend and frontend data exchange.
- JSON-based configuration processing.
- External API integration.

## Future Enhancements

- Write Java objects into JSON files.
- Deserialize JSON arrays into Java collections using TypeReference.
- Handle nested JSON objects.
- Implement custom serialization and deserialization.
- Explore Jackson annotations such as JsonIgnore and JsonProperty.
- Add unit testing.
- Integrate Jackson with Spring Boot REST APIs.

## Learning Outcome

Through this project, I gained practical knowledge of JSON processing using Jackson ObjectMapper, Java object serialization, collection serialization, file-based deserialization, and Maven dependency management.

This project strengthens my understanding of JSON conversion mechanisms commonly used in Java backend development and Spring Boot REST APIs.

## Author

**Yelamoni Naresh**

Aspiring Java Full Stack Developer

GitHub: [nareshyelamoni](https://github.com/nareshyelamoni)

---

If you find this repository helpful, consider giving it a star.