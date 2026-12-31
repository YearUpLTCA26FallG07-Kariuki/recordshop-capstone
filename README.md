# Record Shop E-Commerce API

A REST API for an online record shop built with Java, Spring Boot, Spring Security, and MySQL. This project allows customers to browse music-related products, search and filter inventory, and securely access features based on their account permissions.

## About the Project

For my final capstone project, I chose the Record Shop database because music is something I genuinely enjoy. As someone who loves music and sings, working with albums, genres, and audio equipment made this project more interesting and easier for me to connect with.

The goal was to build a backend API that connects an online storefront to a MySQL database while allowing users to browse products and administrators to manage store inventory.

## Features

- **User Authentication:** User registration and login using JWT authentication.
- **Role-Based Access:** Separate USER and ADMIN permissions.
- **Category Management:** Create, view, update, and delete product categories.
- **Product Search:** Search products using category, price range, and sub-category filters.
- **Product Updates:** Update product information and inventory stock.
- **Database Integration:** Store and retrieve product and category information using MySQL.

## Technologies Used

- **Backend:** Java, Spring Boot
- **Security:** Spring Security, JWT
- **Database:** MySQL, Spring Data JPA
- **Frontend:** HTML, CSS, JavaScript, Axios, Bootstrap
- **Development Tools:** IntelliJ IDEA, Maven, Git, GitHub
- **API Testing:** Insomnia
- **Documentation:** Swagger UI

## System Architecture

The application follows a layered structure. Requests from the storefront or Insomnia pass through Spring Security before reaching the controllers. The controllers communicate with the service layer, which works with the repositories to access the MySQL database.

```mermaid
flowchart TD
    A[Storefront / Insomnia]
    B[Spring Security and JWT Filter]
    C[REST Controllers]
    D[Service Layer]
    E[Spring Data JPA Repositories]
    F[(MySQL Database - recordshop)]

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
```

## Main API Endpoints

| Method | Endpoint | Description | Access |
|---|---|---|---|
| POST | `/register` | Register a new user | Public |
| POST | `/login` | Authenticate and receive JWT token | Public |
| GET | `/categories` | Retrieve all categories | Public |
| GET | `/categories/{id}` | Retrieve a single category by ID | Public |
| GET | `/categories/{categoryId}/products` | Retrieve products in a category | Public |
| POST | `/categories` | Create a new category | Admin |
| PUT | `/categories/{id}` | Update an existing category | Admin |
| DELETE | `/categories/{id}` | Delete a category | Admin |
| GET | `/products` | Search and filter products | Public |
| PUT | `/products/{id}` | Update product information and stock | Admin |

## Bugs Fixed and Improvements

During development, I worked through several issues involving product filtering and database updates.

### 1. Product Filtering

- Corrected the maximum price comparison (`<=` instead of `>=`) so products stay within the requested budget.
- Added case-insensitive sub-category filtering.

### 2. Product Updates and Inventory

- Updated the product update logic to save the existing database entity instead of creating duplicate records.
- Fixed stock updates to ensure inventory changes are saved in MySQL.

## How to Run the Project

1. **Set up the database:** Open MySQL Workbench and run `database/create_database_recordshop.sql`.
2. **Configure the application:** Update `src/main/resources/application.properties` with your MySQL database URL and credentials.
3. **Start the backend:** Open IntelliJ IDEA and run `ECommerceApplication.java`.
4. **Test the API:** Import `capstone-insomnia_collection.yaml` into Insomnia and use the login endpoint to authenticate.
5. **Open the storefront:** Open `capstone-client-recordshop/index.html` in your browser.

## Testing

The project includes an Insomnia collection for testing the API endpoints.

Reported automated test results:

- **Phase 1:** 36/36 tests passing.
- **Phase 2:** 26/26 tests passing.

These tests cover category management, product searches, authentication, and product updates.

## Final Thoughts

This project helped me better understand how different parts of a web application work together. From creating API endpoints and connecting services to working with MySQL and troubleshooting bugs, I gained more experience with backend development and building applications that connect to a real database.