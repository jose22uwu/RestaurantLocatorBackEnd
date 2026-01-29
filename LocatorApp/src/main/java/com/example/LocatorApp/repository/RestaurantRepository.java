package com.example.LocatorApp.repository;

import com.example.LocatorApp.entity.Restaurant;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

    String HAVERSINE_NEARBY = "SELECT * FROM restaurants "
            + "WHERE (6371 * acos(LEAST(1, GREATEST(-1, "
            + "cos(radians(:latitude)) * cos(radians(latitude)) * cos(radians(longitude) - radians(:longitude)) "
            + "+ sin(radians(:latitude)) * sin(radians(latitude))))) < :radiusKm "
            + "ORDER BY (6371 * acos(LEAST(1, GREATEST(-1, "
            + "cos(radians(:latitude)) * cos(radians(latitude)) * cos(radians(longitude) - radians(:longitude)) "
            + "+ sin(radians(:latitude)) * sin(radians(latitude)))))";

    /**
     * Haversine formula: distance in km (Earth radius 6371 km).
     * LEAST(1, GREATEST(-1, ...)) clamps acos argument to avoid NaN from floating point.
     */
    @Query(value = HAVERSINE_NEARBY, nativeQuery = true)
    List<Restaurant> findNearby(@Param("latitude") double latitude,
                               @Param("longitude") double longitude,
                               @Param("radiusKm") double radiusKm);
}
