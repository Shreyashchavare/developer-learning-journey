# Java `Optional` — Real-World Mini Implementations

---

### 1. Database Lookup & REST API Response (Spring Boot Style)
Fetch a user from a repository; return it or throw a domain exception if missing.

```java
public User getUserById(Long id) {
    return userRepository.findById(id) // returns Optional<User>
            .orElseThrow(() -> new UserNotFoundException("User not found: " + id));
}
```

---

### 2. Environment Variable / App Configuration Fallback
Read a system property, parse it safely, and fall back to a default port if missing or invalid.

```java
int serverPort = Optional.ofNullable(System.getenv("APP_PORT"))
        .map(Integer::parseInt)
        .orElse(8080);
```

---

### 3. Safe Nested JSON / DTO Extraction
Extract a deeply nested field (e.g., `Order -> Customer -> ShippingAddress -> ZipCode`) without `NullPointerException`.

```java
String zipCode = Optional.ofNullable(order)
        .map(Order::getCustomer)
        .map(Customer::getShippingAddress)
        .map(Address::getZipCode)
        .orElse("000000");
```

---

### 4. Promo Code / Discount Validation (`filter` + `map`)
Apply a coupon only if it exists **and** has not expired.

```java
double finalPrice = Optional.ofNullable(promoCode)
        .filter(code -> !code.isExpired())
        .map(code -> originalPrice * (1 - code.getDiscountRate()))
        .orElse(originalPrice);
```

---

### 5. Multi-Tier Cache Lookup (`or()` — Java 9+)
Check local memory cache first; if missing, check Redis; if still missing, query the database lazily.

```java
Product product = localCache.find(productId)
        .or(() -> redisCache.find(productId))
        .orElseGet(() -> database.findProduct(productId));
```

---

### 6. Conditional Audit Logging / Notifications (`ifPresentOrElse`)
Send an SMS alert only if the user opted in and provided a phone number; otherwise log a skip message.

```java
Optional.ofNullable(user.getPhoneNumber())
        .filter(phone -> user.isSmsOptIn())
        .ifPresentOrElse(
            phone -> smsGateway.send(phone, "Your order has shipped!"),
            () -> logger.info("SMS skipped for user: " + user.getId())
        );
```

---

### 7. HTTP Header / JWT Token Extraction
Strip the `"Bearer "` prefix from an `Authorization` header cleanly.

```java
Optional<String> jwtToken = Optional.ofNullable(request.getHeader("Authorization"))
        .filter(header -> header.startsWith("Bearer "))
        .map(header -> header.substring(7));
```

---

### 8. Filtering a List of Optionals (`Optional::stream` — Java 9+)
Convert a list of `Optional<String>` search results into a clean `List<String>` containing only present values.

```java
List<String> validEmails = userIds.stream()
        .map(userService::findEmailById) // Stream<Optional<String>>
        .flatMap(Optional::stream)       // Stream<String> (drops empty Optionals)
        .toList();
```
