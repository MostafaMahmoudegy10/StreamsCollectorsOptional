package com.streamscollectorsoptional.mastery.data;

import com.streamscollectorsoptional.mastery.domain.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public final class DataFactory {
    private DataFactory() {
    }

    private static final List<Account> ACCOUNTS = List.of(
            new Account("A-1001", AccountType.CHECKING, 4_250.75, true),
            new Account("A-1002", AccountType.SAVINGS, 18_940.00, true),
            new Account("A-1003", AccountType.BUSINESS, 72_500.50, true),
            new Account("A-1004", AccountType.STUDENT, 320.25, true),
            new Account("A-1005", AccountType.PREMIUM, 125_000.00, true),
            new Account("A-1006", AccountType.CHECKING, 980.40, false),
            new Account("A-1007", AccountType.SAVINGS, 8_760.10, true),
            new Account("A-1008", AccountType.BUSINESS, 42_300.00, false),
            new Account("A-1009", AccountType.PREMIUM, 210_800.75, true),
            new Account("A-1010", AccountType.CHECKING, 1_560.00, true),
            new Account("A-1011", AccountType.SAVINGS, 31_450.90, true),
            new Account("A-1012", AccountType.STUDENT, 75.00, false)
    );

    private static Optional<Account> account(String id) {
        return ACCOUNTS.stream()
                .filter(account -> account.id().equals(id))
                .findFirst();
    }

    private static final List<Employee> EMPLOYEES = List.of(
            new Employee(1, "Amina Hassan", 29, 78_000, "Cairo", "Engineering", "Backend Engineer", List.of("Java", "SQL", "Docker"), account("A-1001")),
            new Employee(2, "Omar Farouk", 41, 126_000, "Alexandria", "Engineering", "Principal Engineer", List.of("Java", "Kubernetes", "Architecture"), account("A-1005")),
            new Employee(3, "Laila Morgan", 34, 98_500, "Berlin", "Engineering", "Data Engineer", List.of("Java", "Streams", "Kafka"), account("A-1002")),
            new Employee(4, "Noah Carter", 25, 61_000, "New York", "Engineering", "Junior Engineer", List.of("Java", "Testing", "Git"), Optional.empty()),
            new Employee(5, "Maya Chen", 38, 112_400, "Tokyo", "Engineering", "Tech Lead", List.of("Java", "Cloud", "Mentoring"), account("A-1009")),
            new Employee(6, "Youssef Ali", 31, 69_500, "Cairo", "Support", "Support Specialist", List.of("Communication", "SQL", "Debugging"), account("A-1004")),
            new Employee(7, "Sara Nabil", 45, 92_000, "Cairo", "Support", "Support Manager", List.of("Leadership", "Reporting", "Customer Success"), account("A-1007")),
            new Employee(8, "Ethan Wright", 27, 58_750, "London", "Support", "Technical Support", List.of("Linux", "Networking", "Java"), Optional.empty()),
            new Employee(9, "Hana Suzuki", 36, 86_200, "Tokyo", "Marketing", "Growth Strategist", List.of("SEO", "Analytics", "Copywriting"), account("A-1011")),
            new Employee(10, "Daniel Smith", 44, 101_300, "New York", "Marketing", "Marketing Director", List.of("Brand", "Leadership", "Budgeting"), account("A-1006")),
            new Employee(11, "Fatima Salah", 28, 64_300, "Cairo", "Marketing", "Content Specialist", List.of("Writing", "Analytics", "Design"), Optional.empty()),
            new Employee(12, "Jonas Becker", 33, 74_900, "Berlin", "Sales", "Account Executive", List.of("Negotiation", "CRM", "Forecasting"), account("A-1003")),
            new Employee(13, "Grace Lee", 39, 88_600, "Seoul", "Sales", "Regional Sales Manager", List.of("Leadership", "Enterprise Sales", "CRM"), account("A-1008")),
            new Employee(14, "Mariam Adel", 24, 52_000, "Alexandria", "Sales", "Sales Associate", List.of("CRM", "Prospecting", "Communication"), Optional.empty()),
            new Employee(15, "Ivan Petrov", 47, 119_000, "Berlin", "Finance", "Finance Manager", List.of("Accounting", "Risk", "Excel"), account("A-1010")),
            new Employee(16, "Nadine Fouad", 32, 83_700, "Cairo", "Finance", "Financial Analyst", List.of("Excel", "SQL", "Forecasting"), account("A-1012")),
            new Employee(17, "Sofia Rossi", 30, 71_500, "Rome", "Finance", "Auditor", List.of("Audit", "Compliance", "Reporting"), Optional.empty()),
            new Employee(18, "Karim Mansour", 50, 135_000, "Dubai", "Leadership", "COO", List.of("Strategy", "Operations", "Leadership"), account("A-1005")),
            new Employee(19, "Emma Brown", 42, 128_500, "London", "Leadership", "CTO", List.of("Architecture", "Hiring", "Security"), account("A-1009")),
            new Employee(20, "Tarek Samir", 37, 96_800, "Cairo", "Product", "Product Manager", List.of("Roadmaps", "Analytics", "UX"), account("A-1001")),
            new Employee(21, "Priya Patel", 35, 104_200, "Mumbai", "Product", "Senior Product Manager", List.of("Discovery", "Metrics", "Strategy"), account("A-1002")),
            new Employee(22, "Lucas Martin", 26, 57_200, "Paris", "HR", "Recruiter", List.of("Sourcing", "Interviewing", "Onboarding"), Optional.empty()),
            new Employee(23, "Aya Ibrahim", 40, 89_900, "Cairo", "HR", "People Partner", List.of("Coaching", "Policy", "Mediation"), account("A-1007")),
            new Employee(24, "Chen Wei", 46, 116_300, "Shanghai", "Operations", "Operations Manager", List.of("Logistics", "Planning", "Leadership"), account("A-1003")),
            new Employee(25, "James Wilson", 29, 68_400, "New York", "Operations", "Inventory Analyst", List.of("Excel", "SQL", "Warehousing"), account("A-1010")),
            new Employee(26, "Dina Zaki", 23, 48_500, "Cairo", "Engineering", "Intern", List.of("Java", "Git", "Learning"), Optional.empty()),
            new Employee(27, "Helena Novak", 52, 142_000, "Prague", "Finance", "CFO", List.of("Strategy", "Compliance", "Leadership"), account("A-1009")),
            new Employee(28, "Samir Haddad", 34, 81_750, "Dubai", "Sales", "Solutions Consultant", List.of("Java", "Demos", "Cloud"), account("A-1008")),
            new Employee(29, "Nora Khaled", 29, 77_400, "Alexandria", "Product", "UX Researcher", List.of("Research", "Interviews", "Analytics"), Optional.empty()),
            new Employee(30, "Oscar Green", 31, 73_900, "London", "Marketing", "Performance Marketer", List.of("Ads", "Analytics", "Experimentation"), account("A-1011"))
    );

    private static List<Employee> employeesIn(String department) {
        return EMPLOYEES.stream()
                .filter(employee -> employee.department().equals(department))
                .toList();
    }

    private static final List<Department> DEPARTMENTS = List.of(
            new Department(1, "Engineering", "Cairo", employeesIn("Engineering")),
            new Department(2, "Support", "Cairo", employeesIn("Support")),
            new Department(3, "Marketing", "New York", employeesIn("Marketing")),
            new Department(4, "Sales", "Berlin", employeesIn("Sales")),
            new Department(5, "Finance", "Berlin", employeesIn("Finance")),
            new Department(6, "Leadership", "Dubai", employeesIn("Leadership")),
            new Department(7, "Product", "Mumbai", employeesIn("Product")),
            new Department(8, "HR", "Paris", employeesIn("HR")),
            new Department(9, "Operations", "Shanghai", employeesIn("Operations"))
    );

    private static final List<Product> PRODUCTS = List.of(
            new Product(1, "Java OCP Study Guide", "Books", 44.99, 4.8, true, List.of("java", "certification", "study")),
            new Product(2, "Mechanical Keyboard", "Electronics", 129.50, 4.6, true, List.of("typing", "developer", "desk")),
            new Product(3, "Noise Cancelling Headphones", "Electronics", 249.99, 4.7, true, List.of("audio", "remote", "focus")),
            new Product(4, "Standing Desk", "Office", 399.00, 4.5, false, List.of("ergonomic", "office", "furniture")),
            new Product(5, "USB-C Hub", "Electronics", 59.99, 4.3, true, List.of("adapter", "laptop", "travel")),
            new Product(6, "Notebook Pack", "Office", 18.75, 4.1, true, List.of("paper", "notes", "planning")),
            new Product(7, "Coffee Beans", "Grocery", 21.40, 4.9, true, List.of("coffee", "morning", "focus")),
            new Product(8, "Water Bottle", "Lifestyle", 32.00, 4.4, true, List.of("hydration", "travel", "gym")),
            new Product(9, "Desk Lamp", "Office", 74.20, 4.2, false, List.of("lighting", "desk", "home")),
            new Product(10, "Refactoring Workbook", "Books", 38.00, 4.5, true, List.of("java", "patterns", "practice")),
            new Product(11, "Cloud Architecture Poster", "Education", 16.99, 4.0, true, List.of("cloud", "wall", "reference")),
            new Product(12, "Wireless Mouse", "Electronics", 45.25, 4.4, true, List.of("mouse", "desk", "wireless")),
            new Product(13, "Team Workshop Kit", "Education", 89.00, 4.2, true, List.of("team", "training", "facilitation")),
            new Product(14, "Premium Tea Box", "Grocery", 28.30, 4.6, false, List.of("tea", "gift", "focus")),
            new Product(15, "Laptop Stand", "Office", 55.00, 4.7, true, List.of("ergonomic", "desk", "portable")),
            new Product(16, "Algorithm Flashcards", "Education", 24.99, 4.3, true, List.of("interview", "algorithms", "study")),
            new Product(17, "Domain-Driven Design", "Books", 52.50, 4.9, true, List.of("architecture", "ddd", "books")),
            new Product(18, "Monitor Arm", "Office", 118.00, 4.4, true, List.of("monitor", "ergonomic", "desk")),
            new Product(19, "Portable SSD", "Electronics", 159.99, 4.8, true, List.of("storage", "backup", "fast")),
            new Product(20, "Planner", "Office", 22.00, 3.9, true, List.of("planning", "paper", "productivity")),
            new Product(21, "Smart Mug", "Lifestyle", 99.95, 4.1, false, List.of("coffee", "gadget", "desk")),
            new Product(22, "Clean Code", "Books", 41.25, 4.6, true, List.of("java", "clean-code", "practice")),
            new Product(23, "Interview Whiteboard", "Education", 64.00, 4.0, true, List.of("interview", "practice", "office")),
            new Product(24, "Ergonomic Chair", "Office", 620.00, 4.8, false, List.of("chair", "ergonomic", "furniture")),
            new Product(25, "Green Smoothie Pack", "Grocery", 13.50, 4.2, true, List.of("healthy", "drink", "fresh"))
    );

    private static Product product(int id) {
        return PRODUCTS.stream()
                .filter(product -> product.id() == id)
                .findFirst()
                .orElseThrow();
    }

    private static final List<Course> COURSES = List.of(
            new Course("JAVA-101", "Java Foundations", 3, "Amina Hassan"),
            new Course("JAVA-217", "Streams and Lambdas", 4, "Omar Farouk"),
            new Course("DATA-210", "SQL for Analysts", 3, "Laila Morgan"),
            new Course("ARCH-330", "Software Architecture", 4, "Emma Brown"),
            new Course("TEST-205", "Testing Strategies", 3, "Noah Carter"),
            new Course("CLOUD-260", "Cloud Deployment", 3, "Maya Chen"),
            new Course("OCP-300", "OCP Exam Drills", 4, "Ivan Petrov"),
            new Course("FUNC-250", "Functional Programming", 3, "Priya Patel")
    );

    private static Course course(String code) {
        return COURSES.stream()
                .filter(course -> course.code().equals(code))
                .findFirst()
                .orElseThrow();
    }

    private static final List<Student> STUDENTS = List.of(
            new Student(1, "Mona Said", 20, "Cairo", List.of(course("JAVA-101"), course("JAVA-217"), course("OCP-300")), Optional.of(3.8)),
            new Student(2, "Ali Reda", 22, "Alexandria", List.of(course("JAVA-101"), course("DATA-210")), Optional.of(3.1)),
            new Student(3, "Nina Park", 21, "Seoul", List.of(course("FUNC-250"), course("ARCH-330")), Optional.of(3.6)),
            new Student(4, "Mark Evans", 24, "London", List.of(course("TEST-205"), course("CLOUD-260")), Optional.empty()),
            new Student(5, "Salma Taha", 19, "Cairo", List.of(course("JAVA-101"), course("FUNC-250"), course("DATA-210")), Optional.of(3.9)),
            new Student(6, "Leo Kim", 23, "Berlin", List.of(course("ARCH-330"), course("OCP-300")), Optional.of(2.9)),
            new Student(7, "Rita Gomez", 25, "Madrid", List.of(course("DATA-210"), course("TEST-205"), course("CLOUD-260")), Optional.of(3.4)),
            new Student(8, "Yara Samy", 20, "Cairo", List.of(course("JAVA-217"), course("FUNC-250")), Optional.empty())
    );

    private static final List<City> CITIES = List.of(
            new City("Cairo", "EG", 22_183_000, false, Optional.of("Mostafa Madbouly")),
            new City("Alexandria", "EG", 5_400_000, true, Optional.empty()),
            new City("New York", "US", 18_800_000, true, Optional.of("Eric Adams")),
            new City("London", "GB", 14_800_000, false, Optional.of("Sadiq Khan")),
            new City("Berlin", "DE", 3_850_000, false, Optional.of("Kai Wegner")),
            new City("Tokyo", "JP", 37_100_000, true, Optional.of("Yuriko Koike")),
            new City("Dubai", "AE", 3_650_000, true, Optional.empty()),
            new City("Mumbai", "IN", 21_600_000, true, Optional.empty()),
            new City("Paris", "FR", 11_200_000, false, Optional.of("Anne Hidalgo")),
            new City("Shanghai", "CN", 29_200_000, true, Optional.empty())
    );

    private static List<City> citiesIn(String countryCode) {
        return CITIES.stream()
                .filter(city -> city.countryCode().equals(countryCode))
                .toList();
    }

    private static final List<Country> COUNTRIES = List.of(
            new Country("EG", "Egypt", "Africa", citiesIn("EG")),
            new Country("US", "United States", "North America", citiesIn("US")),
            new Country("GB", "United Kingdom", "Europe", citiesIn("GB")),
            new Country("DE", "Germany", "Europe", citiesIn("DE")),
            new Country("JP", "Japan", "Asia", citiesIn("JP")),
            new Country("AE", "United Arab Emirates", "Asia", citiesIn("AE")),
            new Country("IN", "India", "Asia", citiesIn("IN")),
            new Country("FR", "France", "Europe", citiesIn("FR")),
            new Country("CN", "China", "Asia", citiesIn("CN"))
    );

    private static final List<Author> BASE_AUTHORS = List.of(
            new Author(1, "Joshua Bloch", "US", List.of()),
            new Author(2, "Venkat Subramaniam", "US", List.of()),
            new Author(3, "Kathy Sierra", "US", List.of()),
            new Author(4, "Robert Martin", "US", List.of()),
            new Author(5, "Martin Fowler", "GB", List.of()),
            new Author(6, "Eric Evans", "US", List.of()),
            new Author(7, "Raoul-Gabriel Urma", "GB", List.of())
    );

    private static Author baseAuthor(int id) {
        return BASE_AUTHORS.stream()
                .filter(author -> author.id() == id)
                .findFirst()
                .orElseThrow();
    }

    private static final List<Book> BOOKS = List.of(
            new Book("978-0134685991", "Effective Java", "Java", 416, 47.50, baseAuthor(1)),
            new Book("978-1680509798", "Pragmatic Functional Programming", "Functional", 320, 39.99, baseAuthor(2)),
            new Book("978-0071772006", "OCP Java SE Practice", "Certification", 720, 54.00, baseAuthor(3)),
            new Book("978-0132350884", "Clean Code", "Software Engineering", 464, 41.25, baseAuthor(4)),
            new Book("978-0201485677", "Refactoring", "Software Engineering", 448, 50.00, baseAuthor(5)),
            new Book("978-0321125217", "Domain-Driven Design", "Architecture", 560, 52.50, baseAuthor(6)),
            new Book("978-1617291999", "Java 8 in Action", "Java", 424, 44.00, baseAuthor(7)),
            new Book("978-1491950357", "Functional Thinking", "Functional", 250, 36.50, baseAuthor(2)),
            new Book("978-0134494166", "Clean Architecture", "Architecture", 432, 45.90, baseAuthor(4)),
            new Book("978-0137081073", "Effective Java Reloaded", "Java", 380, 42.75, baseAuthor(1))
    );

    private static List<Book> booksBy(int authorId) {
        return BOOKS.stream()
                .filter(book -> book.author().id() == authorId)
                .toList();
    }

    private static final List<Author> AUTHORS = List.of(
            new Author(1, "Joshua Bloch", "US", booksBy(1)),
            new Author(2, "Venkat Subramaniam", "US", booksBy(2)),
            new Author(3, "Kathy Sierra", "US", booksBy(3)),
            new Author(4, "Robert Martin", "US", booksBy(4)),
            new Author(5, "Martin Fowler", "GB", booksBy(5)),
            new Author(6, "Eric Evans", "US", booksBy(6)),
            new Author(7, "Raoul-Gabriel Urma", "GB", booksBy(7))
    );

    private static final List<Customer> BASE_CUSTOMERS = List.of(
            new Customer(1, "StyleHub Cairo", "Cairo", account("A-1003"), List.of()),
            new Customer(2, "Northwind Retail", "London", account("A-1005"), List.of()),
            new Customer(3, "Berlin Books", "Berlin", account("A-1002"), List.of()),
            new Customer(4, "Tokyo Desk Co", "Tokyo", account("A-1009"), List.of()),
            new Customer(5, "Alex Startup", "Alexandria", Optional.empty(), List.of()),
            new Customer(6, "Dubai Office", "Dubai", account("A-1008"), List.of()),
            new Customer(7, "New York Learning", "New York", account("A-1011"), List.of()),
            new Customer(8, "Mumbai Cloud Labs", "Mumbai", Optional.empty(), List.of())
    );

    private static Customer baseCustomer(int id) {
        return BASE_CUSTOMERS.stream()
                .filter(customer -> customer.id() == id)
                .findFirst()
                .orElseThrow();
    }

    private static final List<Transaction> TRANSACTIONS = List.of(
            new Transaction("T-9001", account("A-1003").orElseThrow(), TransactionType.PAYMENT, 714.23, LocalDate.of(2026, 1, 4), TransactionStatus.SUCCESS),
            new Transaction("T-9002", account("A-1005").orElseThrow(), TransactionType.PAYMENT, 1_098.49, LocalDate.of(2026, 1, 9), TransactionStatus.SUCCESS),
            new Transaction("T-9003", account("A-1002").orElseThrow(), TransactionType.REFUND, 74.20, LocalDate.of(2026, 1, 11), TransactionStatus.REVERSED),
            new Transaction("T-9004", account("A-1009").orElseThrow(), TransactionType.PAYMENT, 438.98, LocalDate.of(2026, 1, 16), TransactionStatus.SUCCESS),
            new Transaction("T-9005", account("A-1008").orElseThrow(), TransactionType.TRANSFER, 1_250.00, LocalDate.of(2026, 1, 19), TransactionStatus.FAILED),
            new Transaction("T-9006", account("A-1011").orElseThrow(), TransactionType.PAYMENT, 163.99, LocalDate.of(2026, 2, 2), TransactionStatus.PENDING),
            new Transaction("T-9007", account("A-1001").orElseThrow(), TransactionType.DEPOSIT, 2_400.00, LocalDate.of(2026, 2, 8), TransactionStatus.SUCCESS),
            new Transaction("T-9008", account("A-1007").orElseThrow(), TransactionType.WITHDRAWAL, 350.00, LocalDate.of(2026, 2, 13), TransactionStatus.SUCCESS),
            new Transaction("T-9009", account("A-1010").orElseThrow(), TransactionType.PAYMENT, 229.00, LocalDate.of(2026, 2, 18), TransactionStatus.SUCCESS),
            new Transaction("T-9010", account("A-1004").orElseThrow(), TransactionType.PAYMENT, 86.50, LocalDate.of(2026, 3, 3), TransactionStatus.FAILED)
    );

    private static Optional<Transaction> transaction(String id) {
        return TRANSACTIONS.stream()
                .filter(transaction -> transaction.id().equals(id))
                .findFirst();
    }

    private static final List<Order> ORDERS = List.of(
            new Order(501, Optional.of(baseCustomer(1)), List.of(product(1), product(2), product(7), product(15)), LocalDate.of(2026, 1, 4), 714.23, OrderStatus.PAID, transaction("T-9001")),
            new Order(502, Optional.of(baseCustomer(2)), List.of(product(3), product(4), product(18), product(22)), LocalDate.of(2026, 1, 9), 1_098.49, OrderStatus.SHIPPED, transaction("T-9002")),
            new Order(503, Optional.of(baseCustomer(3)), List.of(product(9), product(10)), LocalDate.of(2026, 1, 11), 112.20, OrderStatus.REFUNDED, transaction("T-9003")),
            new Order(504, Optional.of(baseCustomer(4)), List.of(product(5), product(12), product(19), product(25)), LocalDate.of(2026, 1, 16), 278.72, OrderStatus.DELIVERED, transaction("T-9004")),
            new Order(505, Optional.of(baseCustomer(6)), List.of(product(24), product(21), product(13)), LocalDate.of(2026, 1, 19), 808.95, OrderStatus.CANCELLED, transaction("T-9005")),
            new Order(506, Optional.of(baseCustomer(7)), List.of(product(16), product(23), product(11), product(6)), LocalDate.of(2026, 2, 2), 124.73, OrderStatus.NEW, transaction("T-9006")),
            new Order(507, Optional.of(baseCustomer(1)), List.of(product(17), product(22), product(1)), LocalDate.of(2026, 2, 5), 138.74, OrderStatus.DELIVERED, Optional.empty()),
            new Order(508, Optional.of(baseCustomer(2)), List.of(product(2), product(3), product(19)), LocalDate.of(2026, 2, 8), 539.48, OrderStatus.PAID, transaction("T-9007")),
            new Order(509, Optional.of(baseCustomer(5)), List.of(product(8), product(14), product(20)), LocalDate.of(2026, 2, 13), 82.30, OrderStatus.PAID, transaction("T-9008")),
            new Order(510, Optional.of(baseCustomer(8)), List.of(product(18), product(5), product(15)), LocalDate.of(2026, 2, 18), 232.99, OrderStatus.SHIPPED, transaction("T-9009")),
            new Order(511, Optional.empty(), List.of(product(7), product(25), product(6)), LocalDate.of(2026, 3, 3), 53.65, OrderStatus.CANCELLED, transaction("T-9010")),
            new Order(512, Optional.of(baseCustomer(4)), List.of(product(3), product(21), product(12)), LocalDate.of(2026, 3, 8), 395.19, OrderStatus.NEW, Optional.empty()),
            new Order(513, Optional.of(baseCustomer(3)), List.of(product(1), product(10), product(16), product(22)), LocalDate.of(2026, 3, 11), 149.23, OrderStatus.DELIVERED, Optional.empty()),
            new Order(514, Optional.of(baseCustomer(6)), List.of(product(24), product(18), product(15)), LocalDate.of(2026, 3, 14), 793.00, OrderStatus.SHIPPED, Optional.empty()),
            new Order(515, Optional.of(baseCustomer(7)), List.of(product(11), product(13), product(23)), LocalDate.of(2026, 3, 19), 169.99, OrderStatus.PAID, Optional.empty()),
            new Order(516, Optional.of(baseCustomer(5)), List.of(product(6), product(20), product(8), product(25)), LocalDate.of(2026, 3, 21), 86.25, OrderStatus.DELIVERED, Optional.empty()),
            new Order(517, Optional.of(baseCustomer(8)), List.of(product(19), product(5), product(2)), LocalDate.of(2026, 3, 27), 349.48, OrderStatus.NEW, Optional.empty()),
            new Order(518, Optional.of(baseCustomer(1)), List.of(product(4), product(24)), LocalDate.of(2026, 4, 3), 1_019.00, OrderStatus.NEW, Optional.empty())
    );

    private static List<Order> ordersFor(int customerId) {
        return ORDERS.stream()
                .filter(order -> order.customer().map(Customer::id).orElse(-1) == customerId)
                .toList();
    }

    private static final List<Customer> CUSTOMERS = List.of(
            new Customer(1, "StyleHub Cairo", "Cairo", account("A-1003"), ordersFor(1)),
            new Customer(2, "Northwind Retail", "London", account("A-1005"), ordersFor(2)),
            new Customer(3, "Berlin Books", "Berlin", account("A-1002"), ordersFor(3)),
            new Customer(4, "Tokyo Desk Co", "Tokyo", account("A-1009"), ordersFor(4)),
            new Customer(5, "Alex Startup", "Alexandria", Optional.empty(), ordersFor(5)),
            new Customer(6, "Dubai Office", "Dubai", account("A-1008"), ordersFor(6)),
            new Customer(7, "New York Learning", "New York", account("A-1011"), ordersFor(7)),
            new Customer(8, "Mumbai Cloud Labs", "Mumbai", Optional.empty(), ordersFor(8))
    );

    private static final List<Address> ADDRESSES = List.of(
            new Address("12 Nile Corniche", "Cairo", "EG", "11511"),
            new Address("88 Library Street", "Berlin", "DE", "10115"),
            new Address("5 Market Road", "London", "GB", "EC1A"),
            new Address("44 Sakura Avenue", "Tokyo", "JP", "100-0001"),
            new Address("901 Cloud Lane", "Mumbai", "IN", "400001")
    );

    private static final List<User> USERS = List.of(
            new User(1, "amina.dev", Optional.of(ADDRESSES.get(0))),
            new User(2, "berlin.reader", Optional.of(ADDRESSES.get(1))),
            new User(3, "anonymous", Optional.empty()),
            new User(4, "london.ops", Optional.of(ADDRESSES.get(2))),
            new User(5, "tokyo.design", Optional.of(ADDRESSES.get(3))),
            new User(6, "missing.address", Optional.empty()),
            new User(7, "mumbai.cloud", Optional.of(ADDRESSES.get(4)))
    );

    private static final List<Company> COMPANIES = List.of(
            new Company(1, "StyleHub", "E-Commerce", "Cairo", DEPARTMENTS.subList(0, 5), EMPLOYEES.subList(0, 17)),
            new Company(2, "CloudForge", "SaaS", "London", DEPARTMENTS.subList(0, 1), EMPLOYEES.subList(17, 22)),
            new Company(3, "PeopleFlow", "HR Tech", "Paris", DEPARTMENTS.subList(7, 8), EMPLOYEES.subList(22, 24)),
            new Company(4, "LogiCore", "Operations", "Shanghai", DEPARTMENTS.subList(8, 9), EMPLOYEES.subList(24, 30))
    );

    private static final List<List<String>> NESTED_WORDS = List.of(
            List.of("java", "stream", "collector", "optional"),
            List.of("java", "lambda", "method", "reference"),
            List.of("collector", "grouping", "mapping", "filtering"),
            List.of("interview", "stream", "java", "duplicate"),
            List.of("optional", "flatmap", "orElseGet", "pipeline")
    );

    private static final List<String> WORDS = List.of(
            "java", "stream", "collector", "java", "optional", "lambda", "stream", "java",
            "grouping", "flatmap", "collector", "interview", "optional", "stream", "duplicate",
            "frequency", "java", "map", "reduce", "collector", "optional", "stream"
    );

    public static List<Account> accounts() {
        return ACCOUNTS;
    }

    public static List<Employee> employees() {
        return EMPLOYEES;
    }

    public static List<Department> departments() {
        return DEPARTMENTS;
    }

    public static List<Product> products() {
        return PRODUCTS;
    }

    public static List<Course> courses() {
        return COURSES;
    }

    public static List<Student> students() {
        return STUDENTS;
    }

    public static List<City> cities() {
        return CITIES;
    }

    public static List<Country> countries() {
        return COUNTRIES;
    }

    public static List<Book> books() {
        return BOOKS;
    }

    public static List<Author> authors() {
        return AUTHORS;
    }

    public static List<Transaction> transactions() {
        return TRANSACTIONS;
    }

    public static List<Order> orders() {
        return ORDERS;
    }

    public static List<Customer> customers() {
        return CUSTOMERS;
    }

    public static List<Address> addresses() {
        return ADDRESSES;
    }

    public static List<User> users() {
        return USERS;
    }

    public static List<Company> companies() {
        return COMPANIES;
    }

    public static List<List<String>> nestedWords() {
        return NESTED_WORDS;
    }

    public static List<String> words() {
        return WORDS;
    }
}
