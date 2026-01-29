package com.example.LocatorApp.service;

import com.example.LocatorApp.dto.RestaurantRequest;
import com.example.LocatorApp.dto.RestaurantResponse;
import com.example.LocatorApp.entity.Restaurant;
import com.example.LocatorApp.exception.ResourceNotFoundException;
import com.example.LocatorApp.repository.RestaurantRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class RestaurantService {

    private static final String RESTAURANT = "Restaurant";

    private final RestaurantRepository restaurantRepository;

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    @Transactional(readOnly = true)
    public List<RestaurantResponse> findAll() {
        return restaurantRepository.findAll().stream()
                .map(RestaurantResponse::from)
                .toList();
    }

    @Transactional(readOnly = true)
    public RestaurantResponse findById(Long id) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(RESTAURANT, id));
        return RestaurantResponse.from(restaurant);
    }

    @Transactional(readOnly = true)
    public List<RestaurantResponse> findNearby(double latitude, double longitude, double radiusKm) {
        return restaurantRepository.findNearby(latitude, longitude, radiusKm).stream()
                .map(RestaurantResponse::from)
                .toList();
    }

    @Transactional
    public RestaurantResponse create(RestaurantRequest request) {
        Restaurant restaurant = new Restaurant();
        mapRequestToEntity(request, restaurant);
        restaurant = restaurantRepository.save(restaurant);
        return RestaurantResponse.from(restaurant);
    }

    @Transactional
    public RestaurantResponse update(Long id, RestaurantRequest request) {
        Restaurant restaurant = restaurantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(RESTAURANT, id));
        mapRequestToEntity(request, restaurant);
        restaurant = restaurantRepository.save(restaurant);
        return RestaurantResponse.from(restaurant);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new ResourceNotFoundException(RESTAURANT, id);
        }
        restaurantRepository.deleteById(id);
    }

    private void mapRequestToEntity(RestaurantRequest request, Restaurant restaurant) {
        restaurant.setName(request.getName());
        restaurant.setLatitude(request.getLatitude());
        restaurant.setLongitude(request.getLongitude());
        restaurant.setAddress(request.getAddress());
        restaurant.setDescription(request.getDescription());
    }
}
