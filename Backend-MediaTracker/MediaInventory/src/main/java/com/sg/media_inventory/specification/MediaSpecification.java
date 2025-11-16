package com.sg.media_inventory.specification;

import com.sg.media_inventory.entity.Media;
import com.sg.media_inventory.enums.MediaGenre;
import com.sg.media_inventory.enums.MediaStatus;
import com.sg.media_inventory.enums.MediaType;
import org.springframework.data.jpa.domain.Specification;

public class MediaSpecification {

    // Specification to search by name [case-insensitive]
    public static Specification<Media> nameContains(String name) {
        return (root, query, criteriaBuilder) ->
                name == null || name.isBlank()
                        ? null
                        : criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    // Specification to search by media type
    public static Specification<Media> typeEquals(MediaType type) {
        return (root, query, criteriaBuilder) ->
                type == null ? null : criteriaBuilder.equal(root.get("type"), type);
    }

    // Specification to search by status
    public static Specification<Media> statusEquals(MediaStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Media> genreContains(MediaGenre genre) {
        return (root, query, criteriaBuilder) ->
                genre == null
                        ? null
                        : criteriaBuilder.like(root.get("genre"), "%" + genre.name() + "%");
    }
}
