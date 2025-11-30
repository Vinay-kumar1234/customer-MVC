# Customer MVC Enterprise - Black Friday Dashboard

An enterprise-grade Spring Boot MVC application featuring a comprehensive Black Friday sales dashboard with real-time analytics, interactive charts, and modern UI.

## Features

- 🎯 **Black Friday Sales Dashboard** - Real-time analytics and insights
- 📊 **Interactive Charts** - Visual representation of sales, offers, and purchases using Chart.js
- 🛍️ **Top Purchases Tracking** - Monitor best-selling products and top customers
- 🎁 **Active Offers Display** - Showcase Black Friday deals and promotions
- 👥 **Customer Management** - Complete customer database management
- 🎨 **Modern Light-Themed UI** - Beautiful, animated, and responsive design
- 📱 **Fully Responsive** - Works seamlessly on all devices

## Technology Stack

- **Backend**: Spring Boot 3.2.0
- **Frontend**: Thymeleaf, Bootstrap 5, Chart.js
- **Database**: H2 In-Memory Database
- **Build Tool**: Maven
- **Java Version**: 17

## Prerequisites

- Java 17 or higher
- Maven 3.6+ (optional, wrapper included)

## Getting Started

### 1. Clone or Navigate to Project Directory

```bash
cd "Customer MVC"
```

### 2. Build the Project

```bash
mvn clean install
```

Or use the Maven wrapper:

```bash
./mvnw clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

Or:

```bash
./mvnw spring-boot:run
```

### 4. Access the Application

- **Dashboard**: http://localhost:8080
- **Customers Page**: http://localhost:8080/customers
- **H2 Console**: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:mem:customerdb`
  - Username: `sa`
  - Password: (leave empty)

## Project Structure

```
src/
├── main/
│   ├── java/com/enterprise/customermvc/
│   │   ├── entity/          # JPA Entities (Customer, Product, Sale, Offer, Purchase)
│   │   ├── repository/      # Spring Data JPA Repositories
│   │   ├── service/         # Business Logic Services
│   │   ├── controller/      # MVC Controllers
│   │   └── CustomerMvcApplication.java
│   └── resources/
│       ├── templates/       # Thymeleaf Templates
│       ├── static/css/      # Custom CSS Styles
│       └── application.properties
└── pom.xml
```

## Dashboard Features

### Statistics Cards
- Total Sales count and Black Friday sales
- Total Sales Amount
- Active Offers count
- Total Purchases and revenue

### Charts & Graphs
1. **Sales & Offers Distribution** - Doughnut chart showing sales breakdown
2. **Purchase Trends** - Bar chart comparing Black Friday vs total purchases
3. **Top Black Friday Products** - Horizontal bar chart of best-selling products

### Data Tables
- Top Purchases table with customer, product, quantity, and amount details

### Black Friday Offers
- Display of active promotional offers with discount percentages and promo codes

## Sample Data

The application automatically initializes with sample data including:
- 5 Customers
- 6 Products (all marked as Black Friday products)
- 4 Black Friday Offers
- 3 Sales records
- 8 Purchase records

## Customization

### Adding New Features

1. **New Entity**: Create in `entity/` package
2. **Repository**: Create in `repository/` package
3. **Service**: Add business logic in `service/` package
4. **Controller**: Create MVC controller in `controller/` package
5. **View**: Create Thymeleaf template in `resources/templates/`

### Styling

Custom CSS is located in `src/main/resources/static/css/style.css`. The design uses:
- Modern gradient backgrounds
- Smooth animations and transitions
- Responsive Bootstrap 5 components
- Custom color scheme with light theme

## Development

### Hot Reload

Spring Boot DevTools is included for automatic application restart during development.

### Database

H2 in-memory database is used by default. To switch to a different database:
1. Update `application.properties`
2. Add appropriate database driver dependency in `pom.xml`
3. Update JPA dialect configuration

## License

This project is created for enterprise use and demonstration purposes.

## Support

For issues or questions, please refer to the Spring Boot documentation or contact the development team.

---

**Built with ❤️ using Spring Boot MVC**

