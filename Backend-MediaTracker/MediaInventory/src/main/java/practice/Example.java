package practice;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "media")
public class Example {
    @Id
    @GeneratedValue
    private UUID id;

    // Maps to name VARCHAR(255) NOT NULL
    @Column(nullable = false)
    private String name;

    // Maps to type VARCHAR(50) NOT NULL
    // EnumType.STRING stores the enum name as a string
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MediaType type;

    // Maps to rating DOUBLE (Allows nulls)
    private Double rating;

    // Maps to description TEXT
    // columnDefinition = "TEXT" ensures a large text field in the database
    @Column(columnDefinition = "TEXT")
    private String description;

    // Maps to total_episodes INT
    private Integer totalEpisodes;

    // Maps to completed_episodes INT
    private Integer completedEpisodes;

    // Maps to status VARCHAR(50) NOT NULL
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MediaStatus status;

    // Maps to image_url VARCHAR(255)
    private String imageUrl;

    // Maps to other_links TEXT
    @Column(columnDefinition = "TEXT")
    private String otherLinks;

    // Maps to created_at TIMESTAMP(6) NOT NULL
    // Managed by Hibernate for creation timestamp
    @CreationTimestamp
    @Column(nullable = false)
    private Instant createdAt;

    // Maps to updated_at TIMESTAMP(6) NOT NULL
    // Managed by Hibernate for update timestamp
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;
}