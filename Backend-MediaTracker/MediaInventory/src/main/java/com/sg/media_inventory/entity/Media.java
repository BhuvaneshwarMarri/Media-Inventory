package com.sg.media_inventory.entity;

import com.sg.media_inventory.converter.MediaGenreListConverter;
import com.sg.media_inventory.enums.Animation;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "media")
public class Media {

    @Id
    @GeneratedValue
    private UUID id;

    // Name of the media
    @Column(nullable = false)
    private String name;

    // Type of the media
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MediaType type;

    // Genre of the media
    @Convert(converter = MediaGenreListConverter.class)
    @Column(columnDefinition = "TEXT", nullable = false)
    private List<MediaGenre> genre;

    // To see whether is the movie animated or not.
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Animation isAnimated = Animation.NO;

    // Rating of the media
    private Double rating = 0.0;

    // Description about the media
    // columnDefinition = "TEXT" ensures a large text field in the database
    @Column(columnDefinition = "TEXT")
    private String description = "";

    // This maps to total episodes
    private Integer totalEpisodes = 0;

    // This maps to completed episodes
    private Integer completedEpisodes = 0;

    // Current status of the media
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MediaStatus status = MediaStatus.PLANNED;

    // Url to the image
    private String imageUrl = "";

    // Other provided links
    @Column(columnDefinition = "TEXT")
    private String otherLinks = "";

    // Time of the creation of the media is stored here.
    @CreationTimestamp
    @Column(nullable = false)
    private Instant createdAt;

    // Time of the last update of the media is stored here.
    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;
}