package com.nickson2511.mamboleohotel.entity;
// This defines the package (like a folder or namespace).
// It helps organize classes in your project — similar to how you might group modules in Node.js.

// Importing the necessary libraries
import jakarta.persistence.*;
// Provides JPA (Jakarta Persistence API) annotations for working with databases.
// Similar to how you define models with Sequelize or Mongoose.

import lombok.Data;
// Lombok automatically generates common methods like getters, setters, equals, hashCode, and toString.
// It reduces boilerplate code — no need to manually write getters/setters.

import java.math.BigDecimal;
// BigDecimal is used for handling money/decimal numbers safely (better than float/double for precision).

import java.util.ArrayList;
import java.util.List;
// Importing List and ArrayList for working with collections (similar to arrays in JavaScript).

@Data
@Entity
@Table(name="rooms")
// @Data → Lombok will generate getters, setters, toString(), equals(), and hashCode().
// @Entity → Marks this class as a JPA entity (maps to a database table).
// @Table(name="rooms") → Tells JPA to map this entity to a table named "rooms".

public class Room {  // Defines the Room class (similar to defining a model in Node.js)

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // @Id → Marks this field as the primary key (like `_id` in MongoDB or id in SQL).
    // @GeneratedValue → Auto-generates the ID (like AUTO_INCREMENT in MySQL).

    private String roomType;
    // Stores the type of the room (e.g., "Single", "Double", "Deluxe").

    private BigDecimal roomPrice;
    // Stores the price of the room using BigDecimal for precise money values.

    private String roomPhotoUrl;
    // Stores the URL of the room’s photo (like an image link from Cloudinary).

    private String roomDescription;
    // Stores text describing the room (e.g., “Spacious room with sea view”).

    @OneToMany(mappedBy = "room", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();
    // This creates a one-to-many relationship between Room and Booking.
    // Meaning: one room can have many bookings.
    // - mappedBy = "room" → The "room" property in the Booking entity owns the relationship.
    // - fetch = FetchType.LAZY → Related bookings are loaded only when needed (lazy loading).
    // - cascade = CascadeType.ALL → Any changes (save/delete) in Room will affect its Bookings too.
    // - new ArrayList<>() initializes the list to prevent null errors.

    @Override
    public String toString() {
        // toString() → Used to print or log object details in a readable way (like console.log in JS).
        return "Room{" +
                "id=" + id +
                ", roomType='" + roomType + '\'' +
                ", roomPrice=" + roomPrice +
                ", roomPhotoUrl='" + roomPhotoUrl + '\'' +
                ", roomDescription='" + roomDescription + '\'' +
                '}';
    }
}
