# FoodGo - Multi-Restaurant Food Ordering Platform

FoodGo is a full-stack food ordering and delivery management system developed for the Enterprise Application Development 02 coursework.

The system is built using Java Spring Boot for the backend REST API and React for the frontend. It allows customers to order food from restaurants, restaurant owners to manage restaurants and menu items, delivery riders to manage deliveries, and admins to manage the whole platform.

---

## Project Domain

Online Food Ordering and Delivery Management System

---

## Main User Roles

### Admin
- Manage users
- Manage restaurants
- Manage food categories
- View platform reports
- View platform commission and income summary

### Restaurant Owner
- Create and manage restaurants
- Add, update, and delete menu items
- View customer orders
- Update order status
- View restaurant income

### Customer
- Register and login
- View available restaurants
- View menu items
- Add items to cart
- Select payment method
- Place orders
- View order history
- View payment history

### Delivery Rider
- View available deliveries
- Accept delivery orders
- Update delivery status
- View delivery income

---

## Main Resources

The system manages the following inter-related resources:

1. Users
2. Restaurants
3. Categories
4. Menu Items
5. Orders
6. Order Items
7. Payment Status
8. Delivery Status

---

## Main Features

- User registration and login
- JWT authentication
- Role-based system access
- Restaurant CRUD operations
- Category CRUD operations
- Menu item CRUD operations
- Customer cart management
- Order placing
- Online payment simulation
- Cash on delivery
- Payment history
- Order status management
- Delivery rider assignment
- Delivery status update
- Restaurant income calculation
- Driver income calculation
- Admin platform reports
- Platform commission calculation

---

## Technologies Used

### Backend
- Java
- Spring Boot
- Spring Web
- Spring Data JPA
- Spring Security
- JWT Authentication
- MySQL
- Maven

### Frontend
- React
- Vite
- JavaScript
- CSS
- Lucide React Icons

### Tools
- IntelliJ IDEA
- Postman
- XAMPP
- GitHub

---

## REST API Methods

The system uses RESTful API methods:

| Operation | HTTP Method |
|----------|-------------|
| Create | POST |
| Read | GET |
| Update | PUT |
| Delete | DELETE |

---

## Example API Endpoints

### Authentication

```text
POST /api/auth/register
POST /api/auth/login
```
---
## Users
```text
GET /api/users
DELETE /api/users/{id}
```
---
## Categories
````text
POST /api/categories
GET /api/categories
PUT /api/categories/{id}
DELETE /api/categories/{id}
````
---
## Restaurants
````
POST /api/restaurants?ownerId={ownerId}
GET /api/restaurants
GET /api/restaurants/owner/{ownerId}
PUT /api/restaurants/{restaurantId}?ownerId={ownerId}
DELETE /api/restaurants/{restaurantId}
````
---
## Menu Items
````
POST /api/menu-items?restaurantId={restaurantId}&categoryId={categoryId}
GET /api/menu-items/restaurant/{restaurantId}
PUT /api/menu-items/{menuItemId}?restaurantId={restaurantId}&categoryId={categoryId}
DELETE /api/menu-items/{menuItemId}
````
---
## Orders
````
POST /api/orders?customerId={customerId}&restaurantId={restaurantId}&paymentMethod=ONLINE
POST /api/orders?customerId={customerId}&restaurantId={restaurantId}&paymentMethod=COD
GET /api/orders
GET /api/orders/customer/{customerId}
GET /api/orders/restaurant/{restaurantId}
PUT /api/orders/{orderId}/status?status=READY
PUT /api/orders/{orderId}/payment?paymentStatus=PAID
````
---
## Delivery
````
GET /api/orders/available-deliveries
PUT /api/orders/{orderId}/assign-driver?driverId={driverId}
GET /api/orders/driver/{driverId}
PUT /api/orders/{orderId}/delivery-status?deliveryStatus=DELIVERED
````
---
## Authentication

### The system uses JWT authentication.

#### Authentication flow:
````

1.User logs in using email and password.
2.Backend validates the user.
3.Backend returns a JWT token.
4.Frontend stores the token.
5.Frontend sends the token with protected API requests.
````

#### Example header:
````
Authorization: Bearer <token>
````
---
## Payment Flow

### The system supports two payment methods.

#### Online Payment
##### Online payment is simulated for coursework purposes.
````
Customer selects Online Payment
Customer places order
Payment Status becomes PAID
````
#### Cash On Delivery
````
Customer selects Cash On Delivery
Customer places order
Payment Status becomes UNPAID
Driver delivers the order
Driver collects cash from customer
Payment Status becomes PAID
````
---
## Delivery Flow
````
Customer places order
Restaurant owner updates order status
Restaurant owner marks order as READY
Driver accepts delivery
Driver marks order as PICKED_UP
Driver marks order as DELIVERED
Order becomes COMPLETED
````
## How to Run Backend
### Requirements
- Java installed
- Maven installed
- MySQL/XAMPP running
- Backend project opened in IntelliJ IDEA
### Steps
1. Start XAMPP.
2. Start MySQL.
3. Create the database in phpMyAdmin.
4. Check database settings in application.properties. 
5. Run the Spring Boot main application file.

#### Backend runs on:
````
http://localhost:8081
````
---
## How to Run Frontend
### Requirements
- Node.js installed
- npm installed
- Frontend project opened in IntelliJ IDEA
### Frontend Running Steps

1. Open the frontend project in IntelliJ IDEA.
2. Open the terminal inside IntelliJ IDEA.
3. Make sure the terminal path is inside the frontend project folder.
4. Install dependencies:
```bash
npm install
```
5. Run the frontend:
````
   npm run dev
````
#### Frontend runs on:
````
http://localhost:5173
````
---
## Default Test Accounts
| Role             | Email                                       | Password |
| ---------------- | ------------------------------------------- | -------- |
| Admin            | [admin@gmail.com](mailto:admin@gmail.com)   | 12345    |
| Customer         | [cus@gmail.com](mailto:cus@gmail.com)       | 12345    |
| Restaurant Owner | [owner@gmail.com](mailto:owner@gmail.com)   | 12345    |
| Driver           | [driver@gmail.com](mailto:driver@gmail.com) | 12345    |

## Testing Summary

### The following main flows were tested:
````
1.User registration
2.User login
3.Admin user management
4.Category create, read, update, delete
5.Restaurant create, read, update, delete
6.Menu item create, read, update, delete
7.Customer cart and order placing
8.Online payment order
9.Cash on delivery order
10.Owner order status update
11.Driver delivery acceptance
12.Driver delivery status update
13.Customer payment history
14.Restaurant income report
15.Driver income report
16.Admin platform report
````
---
## Project Status
````
The project is completed for coursework demonstration. 
It includes a Spring Boot REST API, React frontend, 
JWT authentication, CRUD operations, 
role-based workflows,
payment handling, delivery management, and reporting.
````
## Future Enhancements
- Real payment gateway integration
- Email verification using SMTP
- Forgot password with OTP
- Live delivery tracking
- Customer restaurant ratings
- Notification system
- More unit and integration tests
---
## Team Members

| Name | Student ID |
|------|------------|
| C I Peterson | KAHNDSE261F-002 |
| R M C N B Rathnayaka | KAHNDSE261F-014 |
| D M J R Disanayaka | KAHNDSE261F-015 |
| H M L C Weerakkodi | KAHNDSE261F-016 |