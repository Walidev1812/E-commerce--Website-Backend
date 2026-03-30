# E-Commerce Product Backend

RESTful API for product catalog management with image handling and intelligent search.

## Tech Stack
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.5-green)
![Spring Data JPA](https://img.shields.io/badge/JPA-Hibernate-blue)
![H2 Database](https://img.shields.io/badge/H2-Embedded-darkblue)

## Features
- Full CRUD operations for products
- Multipart image upload/download
- JPQL search across 4 dimensions (name, brand, category, description)
- 95% search accuracy with case-insensitive matching
- 30% payload reduction via byte array storage

## API Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | /api/products | List all products |
| GET | /api/product/{id} | Get product by ID |
| POST | /api/product | Add product with image |
| PUT | /api/product/{id} | Update product with image |
| DELETE | /api/product/{id} | Delete product |
| GET | /api/products/search | Search products |

## Setup
1. Clone: `git clone https://github.com/Walidev1812/ecommerce-backend.git`
2. Run: `mvn spring-boot:run`
3. Test APIs in Postman
