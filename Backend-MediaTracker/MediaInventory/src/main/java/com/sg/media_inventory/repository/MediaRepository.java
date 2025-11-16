package com.sg.media_inventory.repository;

import com.sg.media_inventory.entity.Media;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface MediaRepository extends JpaRepository<Media, UUID> , JpaSpecificationExecutor<Media> {

    long countByType(MediaType type);

    long countByStatus(MediaStatus status);

    @Query(
            value = "SELECT COUNT(*) FROM media m WHERE FIND_IN_SET(:genreName, m.genre) > 0",
            nativeQuery = true
    )
    long countByGenre(@Param("genreName") String genreName);

    default long countByGenre(MediaGenre genre){
        return countByGenre(genre.name());
    }

}
