# Book Management REST API

A simple RESTful API developed using **Java and Spring Boot** to perform CRUD (Create, Read, Update, Delete) operations on books.

This project uses an in-memory `ArrayList` to store book records without requiring a database.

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
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/bookapi/
│   │   │       ├── controller/
│   │   │       │   └── BookController.java
│   │   │       ├── model/
│   │   │       │   └── Book.java
│   │   │       └── BookapiApplication.java
│   │   └── resources/
│   └── test/
├── pom.xml
└── README.md
```

## Book Model

The Book class contains the following fields:

- `id` – Book ID
- `title` – Book title
- `author` – Book author

## API Endpoints

Base URL:

`http://localhost:8080/books`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/books` | Add a new book |
| GET | `/books` | Get all books |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |

## API Testing

All endpoints were tested using Postman.

### 1. Create a Book

**POST** `/books`

Request Body:

```json
{
  "id": 1,
  "title": "Java Programming",
  "author": "James Gosling"
}
```

### 2. Get All Books

**GET** `/books`

Returns the list of available books.

### 3. Update a Book

**PUT** `/books/1`

Request Body:

```json
{
  "id": 1,
  "title": "Spring Boot Development",
  "author": "Ubaid"
}
```

### 4. Delete a Book

**DELETE** `/books/1`

Deletes the book with ID 1.

## How to Run the Project

1. Clone or download this repository.
2. Open the project in IntelliJ IDEA.
3. Make sure Java 21 is installed.
4. Run `BookapiApplication.java`.
5. The application starts on port 8080.

## Storage

This project uses a static `List<Book>` as an in-memory data store.

**Note:** Book records are not permanently stored. All records are lost when the application restarts.

## Author

Mohammad Ubaid