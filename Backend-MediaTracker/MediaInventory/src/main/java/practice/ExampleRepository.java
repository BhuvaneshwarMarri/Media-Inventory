package practice;

import com.sg.media_inventory.entity.Media;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ExampleRepository extends JpaRepository<Media, UUID> {


    /**
     * Find media by name containing (case-insensitive search)
     */
    Page<Media> findByNameContainingIgnoreCase(String name, Pageable pageable);


    /**
     * Find all media of a particular type
     */
    Page<Media> findByMediaType(MediaType mediaType, Pageable pageable);


    /**
     * Find all media by status (Completed, Watching, WantToWatch)
     */
    Page<Media> findByStatus(MediaStatus status, Pageable pageable);


    /**
     * Filter by both type and status with pagination support
     */
    @Query("SELECT m FROM Media m WHERE (:mediaType IS NULL OR m.mediaType = :mediaType) " +
            "AND (:status IS NULL OR m.status = :status)")
    Page<Media> findByTypeAndStatus(
            @Param("mediaType") MediaType mediaType,
            @Param("status") MediaStatus status,
            Pageable pageable);


    /**
     * Retrieve most recently added media items first.
     */
    @Query("SELECT m FROM Media m ORDER BY m.createdAt DESC")
    Page<Media> findRecentMedia(Pageable pageable);


    /**
     * Custom query to count media by type — used for Overview screen summary.
     */
    @Query("SELECT m.mediaType, COUNT(m) FROM Media m GROUP BY m.mediaType")
    java.util.List<Object[]> countMediaByType();


    /**
     * Custom query to count media by status — used for pie chart data.
     */
    @Query("SELECT m.status, COUNT(m) FROM Media m GROUP BY m.status")
    java.util.List<Object[]> countMediaByStatus();
}

