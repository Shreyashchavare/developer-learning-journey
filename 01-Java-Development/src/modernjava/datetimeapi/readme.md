# ☕ Java Date & Time API (`java.time`) — Quick Revision Notes

Introduced in **Java 8**, the `java.time` package replaced the flawed, mutable legacy classes (`java.util.Date`, `java.sql.Date`, `Calendar`) with a **thread-safe, immutable, and intuitive** API.

---

## 📌 Core Classes Cheat Sheet

| Class | What It Represents | Example |
| :--- | :--- | :--- |
| **`LocalDate`** | Date only (no time, no timezone) | `2026-12-06` |
| **`LocalTime`** | Time only (no date, no timezone) | `21:15:30` |
| **`LocalDateTime`** | Date + Time (no timezone) | `2026-12-06T21:15:30` |
| **`ZoneId`** | Geographical timezone identifier | `Asia/Kolkata` |
| **`ZonedDateTime`** | Date + Time + Timezone rules | `2026-12-06T21:15:30+05:30[Asia/Kolkata]` |
| **`Instant`** | Machine timestamp (UTC epoch) | `2026-12-06T15:45:30Z` |
| **`Period`** | Date-based gap (Years, Months, Days) | `Period.between(d1, d2)` |
| **`Duration`** | Time-based gap (Hours, Mins, Secs) | `Duration.between(t1, t2)` |
| **`DateTimeFormatter`** | Formats objects $\leftrightarrow$ strings | `DateTimeFormatter.ofPattern("dd-MM-yyyy")` |

---

## 🔑 Key Concepts to Remember

* **Immutability:** Every modification (`.plusDays()`, `.minusMonths()`) returns a **new object**; the original never changes.
* **No `new` Keyword:** Use static factory methods like `.now()`, `.of()`, or `.parse()`.
* **Comparing Dates:** Use `.isBefore()`, `.isAfter()`, and `.isEqual()`.
* **`Period` vs `Duration`:** Use `Period` for `LocalDate` and `Duration` for `LocalTime` / `Instant`.

---

## ⚡ Quick Code Snippets

```java
// 1. Creation
LocalDate today = LocalDate.now();
LocalDate customDate = LocalDate.of(2026, 12, 25);

// 2. Add / Subtract (Immutable)
LocalDate nextWeek = today.plusWeeks(1);
LocalDate lastMonth = today.minusMonths(1);

// 3. Compare
boolean isPast = today.isBefore(customDate);

// 4. Format (Object -> String) & Parse (String -> Object)
DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
String str = today.format(fmt);                  // "06-12-2026"
LocalDate parsed = LocalDate.parse("25-12-2026", fmt);

// 5. Timezone Conversion
ZonedDateTime ist = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
ZonedDateTime est = ist.withZoneSameInstant(ZoneId.of("America/New_York"));

// 6. Legacy Conversion (java.sql.Date <-> LocalDate)
java.sql.Date sqlDate = java.sql.Date.valueOf(today);
LocalDate localDate = sqlDate.toLocalDate();
```

---

## 🕰️ Why Legacy Dates Were Replaced
* **`java.util.Date` (Java 1.0):** Mutable, not thread-safe, 0-indexed months (`0` = Jan), years offset from `1900`.
* **`java.sql.Date` (Java 1.1):** Created solely to map to SQL `DATE` columns via JDBC; inherits time-handling flaws from `java.util.Date`.
* **`java.time` (Java 8+):** Modern standard; supported natively by JDBC 4.2+, Spring Boot, and JPA/Hibernate.
