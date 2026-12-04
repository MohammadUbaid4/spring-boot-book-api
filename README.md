# Book Management REST API

## Project Overview
A simple RESTful API developed using Java and Spring Boot to perform CRUD (Create, Read, Update, Delete) operations on books.

The application uses an in-memory ArrayList to store book records.

## Technologies Used
- Java 21
- Spring Boot 4.0.10
- Spring Web
- Maven
- Postman
- IntelliJ IDEA

## Project Structure

```text
bookapi/
├── src/
│   └── main/
│       └── java/
│           └── com/example/bookapi/
│               ├── controller/
│               │   └── BookController.java
│               ├── model/
│               │   └── Book.java
│               └── BookapiApplication.java
├── pom.xml
└── README.md
```

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /books | Get all books |
| POST | /books | Add a new book |
| PUT | /books/{id} | Update a book |
| DELETE | /books/{id} | Delete a book |

## Sample JSON

```json
{
  "id": 1,
  "title": "Java Programming",
  "author": "James Gosling"
}
```

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run BookapiApplication.java.
4. The application starts at http://localhost:8080.

## Testing

All CRUD endpoints were tested using Postman.

## Storage

This project uses an in-memory ArrayList. Data is not permanently stored and resets when the application restarts.

## Author
Mohammad Ubaid