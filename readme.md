# Library Management System
This first project has been developed as a beginning exercise to grasp the main concepts of the SpringBoot technology, 
REST API and MYSQL database integration. Through the use of the REST API it is possible to manage a little library, by 
performing operations on books, authors and loans. The endpoints are split to distinguish 'customer' and 'admin' roles.

---

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.3**
- **Spring Data JPA**
- **MySQL 8.0**
- **Gradle**

---

## Main features

### Admin features
- Books management (CRUD)
- Authors management
- Association of books and authors
- Loan retrieval and management
- Management of book available and loaned copies

### Customer features
- Book catalogue retrieval
- Book search (by genre, author and title)
- Book loan request
- Author catalogue retrieval

---

## Requirement

Before booting the project, please check the following requirements:

- **JDK 17** or higher ([Download](https://www.oracle.com/java/technologies/downloads/))
- **MySQL 8.0** or higher ([Download](https://dev.mysql.com/downloads/mysql/))
- **Git** ([Download](https://git-scm.com/downloads))
- **Postman** (or equivalent) to test the API

---

## Setup and installation

### 1. Clone the repository
```bash
git clone https://github.com/Mattia-Anastasi/library-management-api.git
cd library-management-api
```

### 2. MYSQL configuration

Start MYSQL and create the database:
```sql
CREATE DATABASE library;
```

Verify that the MYSQL server is listening of the port `3306` (default).

### 3. Configure SpringBoot application

Create a directory: `src/main/resorces`

Inside that directory reate a file `application.properties` in directory `src/main/resources/` and copy-paste:
```properties
# Database Configuration
spring.application.name=library
spring.datasource.url=jdbc:mysql://localhost:3306/library
spring.datasource.username=YOUR_USERNAME_MYSQL
spring.datasource.password=YOUR_PASSWORD_MYSQL

# JPA/Hibernate Configuration
spring.jpa.hibernate.ddl-auto=update

# Server Configuration
server.port=8080
```

**Attention**: `spring.datasource.username` and `spring.datasource.password` values must be redacted to access your 
MYSQL database

### 4. Start the application

**With Gradle:**
```bash
./gradlew bootRun
```

Application will be available on `http://localhost:8080`

### 5. Verify the correct start

Reach the following http link through a browser or use curl:
```bash
curl http://localhost:8080/library/api/customer/books/catalogue
```

If it is displayed a JSON empty list ('[]') then the application is working correctly

---

## Database structure

The application automatically creates and updates the following tables:

### Main entities

**Book**
- `id` (Long, primary key)
- `isbn` (String, unique)
- `title` (String)
- `genre` (Enum: HORROR, ADVENTURE, EDUCATION, etc.)
- `available_copies` (Integer, default: 1) 
- `loaned_copies` (Integer, default: 0)

**Author**
- `id` (Long, primary key)
- `full_name` (String)

**Loan**
- `id` (Long, primary key)
- `fiscal_code` (String)
- `book_id` (Foreign Key → Book)
- `start` (LocalDate)
- `end` (LocalDate)
- `return_date` (LocalDate, nullable)

---

## API Endpoints

### Base URL
```
http://localhost:8080/library/api
```

---

## Admin Endpoints

**Base path:** `/admin`

### Book management

#### Retrieve a list of ID-ISBN couples for all the books
```http
GET /admin/books
```

**Response:**
```json
[
  {
    "id": 1,
    "isbn": "978-1234567890"
  }
]
```

#### Get all the details of a book by searching it by ID
```http
GET /admin/books/{id}
```

**Response:**
```json
{
  "id": 1,
  "isbn": "978-1234567890",
  "title": "Il Signore degli Anelli",
  "genre": "ADVENTURE",
  "availableCopies": 3,
  "loanedCopies": 2,
  "authors": []
}
```

#### Register a new book
```http
POST /admin/books
Content-Type: application/json
```

**Request Body:**
```json
{
  "isbn": "978-1234567890",
  "title": "Il Signore degli Anelli",
  "genre": "ADVENTURE",
  "availableCopies": 5
}
```

**Response:** `200 OK` with the new book in response body

#### Associate author and book
```http
PUT /admin/books/{bookId}/authors?author-id={authorId}
```

**Response:** `202 Accepted`

#### Set the number of available copies
```http
PUT /admin/books/{id}/available-copies?number={numero}
```

**Response:** `200 OK`

#### Get the number of available copies
```http
GET /admin/books/{id}/copies
```

**Response:**
```json
{
  "id": 1,
  "isbn": "978-1234567890",
  "availableCopies": 3,
  "loanedCopies": 2
}
```

### Manage authors

#### Add a new author
```http
POST /admin/authors
Content-Type: application/json
```

**Request Body:**
```json
{
  "fullName": "J.R.R. Tolkien"
}
```

**Response:** `200 OK` with the created author

### Loan management

#### Get all the loans
```http
GET /admin/loans
```

**Response:**
```json
[
  {
    "id": 1,
    "fiscalCode": "RSSMRA80A01H501U",
    "isbn": "978-1234567890",
    "bookTitle": "Il Signore degli Anelli",
    "start": "2024-01-15",
    "dueDate": "2024-01-29",
    "returnDate": null
  }
]
```

#### Get the loans related to a specific book
```http
GET /admin/books/{book-id}/loans
```
**Response:**
```json
{
"id": 1,
"fiscalCode": "RSSMRA80A01H501U",
"isbn": "978-1234567890",
"bookTitle": "Il Signore degli Anelli",
"start": "2024-01-15",
"dueDate": "2024-01-29",
"returnDate": null
}
```

#### Get the details of a specific loan
```http
GET /admin/loans/{id}
```
**Response:**
```json
{
"id": 1,
"fiscalCode": "RSSMRA80A01H501U",
"isbn": "978-1234567890",
"bookTitle": "Il Signore degli Anelli",
"start": "2024-01-15",
"dueDate": "2024-01-29",
"returnDate": null
}
```

#### Register the return of a book
```http
PUT /admin/loans/{id}
```

**Response:** The loan field `returnDate` will be updated to the current date
**Response:**
```json
{
"id": 1,
"fiscalCode": "RSSMRA80A01H501U",
"isbn": "978-1234567890",
"bookTitle": "Il Signore degli Anelli",
"start": "2024-01-15",
"dueDate": "2024-01-29",
"returnDate": "2024-01-27"
}
```

---

## Customer endpoints

**Base path:** `/customer`

### Book operations

#### Get full book catalogue
```http
GET /customer/books/catalogue
```

**Response:**
```json
[
  {
    "isbn": "978-1234567890",
    "title": "Il Signore degli Anelli",
    "genre": "ADVENTURE",
    "authors": [
      {
        "id": 1,
        "fullName": "J.R.R. Tolkien"
      }
    ]
  }
]
```

#### Get book by ISBN
```http
GET /customer/books/{isbn}
```

**Response:**
```json
[
  {
    "isbn": "978-1234567890",
    "title": "Il Signore degli Anelli",
    "genre": "ADVENTURE",
    "authors": [
      {
        "id": 1,
        "fullName": "J.R.R. Tolkien"
      }
    ]
  }
]
```

#### Get books by genre
```http
GET /customer/books/catalogue/genre?genre=HORROR
```
**Available genres:** `HORROR`, `ADVENTURE`, `EDUCATION`, `HISTORY`, `NOVEL`, `SCIENCE`, `INFORMATICS`, `ROMANCE`
**Response:**
```json
[
  {
    "isbn": "978-1234567890",
    "title": "Il Signore degli Anelli",
    "genre": "ADVENTURE",
    "authors": [
      {
        "id": 1,
        "fullName": "J.R.R. Tolkien"
      }
    ]
  }
]
```

#### Search books by title (the registration of books with the same title is allowed)
```http
GET /customer/books/catalogue/title?title={titolo}
```
**Response:**
```json
[
  {
    "isbn": "978-1234567890",
    "title": "Il Signore degli Anelli",
    "genre": "ADVENTURE",
    "authors": [
      {
        "id": 1,
        "fullName": "J.R.R. Tolkien"
      }
    ]
  }
]
```

#### Search book by author
```http
GET /customer/books/catalogue/Author-id?id={authorId}
```

**Response:**
```json
[
  {
    "isbn": "978-1234567890",
    "title": "Il Signore degli Anelli",
    "genre": "ADVENTURE",
    "authors": [
      {
        "id": 1,
        "fullName": "J.R.R. Tolkien"
      }
    ]
  }
]
```

### Author operations

#### Author list retrieval
```http
GET /customer/authors
```

**Response**
```json
[
    {
        "id": 1,
        "fullName": "Aldous Huxley"
    }
]
```
#### Get author details by id
```http
GET /customer/authors/{id}
```
**Response**
```json
{
        "id": 1,
        "fullName": "Aldous Huxley"
}
```
#### Search author by name
```http
GET /customer/authors/search?fullName={nome}
```

**Response:**
```json
[
  {
    "id": 1,
    "fullName": "Aldous Huxley"
  }
]
```

### Loan management

#### Request a loan for a specific book
```http
POST /customer/books/{isbn}/loan?fiscalCode={codiceFiscale}
```

**Response:** `200 OK` with loan details if allowed, `409 Conflict` if the loan request has been refused
```json
{
  "id": 5,
  "fiscalCode": "RSSMRA80A01H501U",
  "isbn": "978-1234567890",
  "bookTitle": "Il Signore degli Anelli",
  "start": "2024-01-15",
  "dueDate": "2024-01-29",
  "returnDate": null
}
```

**Rules:**
- Fixed loan period: 14 days
- The loan is possible only if `availableCopies > 0`

---

## Design architecture

**Architecture Pattern :** Controller → Service → Repository → Database
**Data Transfer Objects:** multiple DTO are used to separate external and internal representation of the entities

---

## Technical extra notes

### Validation
- Input validated with Jakarta Validation (`@Valid`, `@NotBlank`, `@PositiveOrZero`)
- Constraint unique on `Book.isbn`
- Error management with `ResponseEntity`

### Transactions
- Use of `@Transactional` annotation to guarantee atomicity where needed

### DTO Pattern
- Centralised `DtoMapper` to map DTO and entities

---

### Future development
- [ ] Implementation of Spring Security
- [ ] Further CRUD operations
- [ ] More complex searches
- [ ] Better exceptions handling
- [ ] Testing units

## Author

**Mattia Salvatore Anastasi**  
Bachelor of science in Computer Engineering - University of Sannio
[GitHub](https://github.com/Mattia-Anastasi)