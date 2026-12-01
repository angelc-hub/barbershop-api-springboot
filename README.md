# 💈 Barber Shop Reservation API - Spring Boot

Backend API built with **Java Spring Boot** for managing a barber shop reservation system. It allows managing customers, barbers, and appointments, complete with interactive documentation via **Swagger (OpenAPI)**.

## 🚀 Technologies Used
* **Java 17**
* **Spring Boot 3.4.2**
* **Spring Data JPA / Hibernate**
* **PostgreSQL** (Relational Database)
* **Spring Validation** (Data validation)
* **Lombok** (Boilerplate code reduction)
* **SpringDoc OpenAPI (Swagger UI)**

---

## 📋 Main Endpoints

### 1. Customers (`/api/clientes`)
* `GET /api/clientes` - List all customers.
* `POST /api/clientes` - Register a new customer.
* `GET /api/clientes/{id}` - Get a customer by ID.
* `DELETE /api/clientes/{id}` - Delete a customer.

### 2. Barbers (`/api/barberos`)
* `GET /api/barberos` - List all barbers.
* `POST /api/barberos` - Register a new barber.
* `GET /api/barberos/{id}` - Get a barber by ID.
* `DELETE /api/barberos/{id}` - Delete a barber.

### 3. Reservations (`/api/reservas`)
* `GET /api/reservas` - List all reservations.
* `POST /api/reservas` - Create a new reservation (validates customer and barber existence).
* `GET /api/reservas/{id}` - Get a reservation by ID.
* `PUT /api/reservas/{id}/estado?estado=CONFIRMADA` - Update reservation status.
* `DELETE /api/reservas/{id}` - Delete a reservation.

---

## ⚙️ Configuration & Execution

1. **Clone the repository:**
   ```bash
   git clone https://github.com/tu-usuario/barberia-api-springboot.git
   cd barberia-api-springboot
   ```

2. **Configure the Database:**
   * Create a PostgreSQL database named `barberia_db`.
   * Update your credentials in `src/main/resources/application.properties`:
     ```properties
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     ```

3. **Run the Application:**
   * Using Maven:
     ```bash
     mvn spring-boot:run
     ```

4. **Access the Documentation (Swagger UI):**
   Open your browser and navigate to:
   👉 `http://localhost:8080/swagger-ui.html`
