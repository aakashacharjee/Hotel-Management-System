package com.hotelmanagement.service.amenity;

import com.hotelmanagement.repo.AmenityRepository;
import com.hotelmanagement.repo.HotelRepository;
import com.hotelmanagement.repo.RoomRepository;
import com.hotelmanagement.entity.Amenity;
import com.hotelmanagement.entity.Hotel;
import com.hotelmanagement.entity.Room;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AmenityServiceImpl implements AmenityService {

    @Autowired
    private AmenityRepository amenityRepository;  // Repository for managing Amenity entities

    @Autowired
    private HotelRepository hotelRepository;  // Repository for managing Hotel entities

    @Autowired
    private RoomRepository roomRepository;  // Repository for managing Room entities

    /**
     * Retrieve a list of all amenities.
     *
     * @return List of Amenity entities.
     */
    @Override
    public List<Amenity> getAllAmenities() {
        return amenityRepository.findAll();
    }

    /**
     * Retrieve an amenity by its ID.
     *
     * @param id the ID of the amenity
     * @return Amenity entity or null if not found
     */
    @Override
    public Amenity getAmenityById(int id) {
        Optional<Amenity> amenity = amenityRepository.findById(id);
        return amenity.orElse(null);
    }

    /**
     * Retrieve amenities associated with a specific hotel ID.
     *
     * @param hotelId the ID of the hotel
     * @return List of Amenity entities associated with the given hotel
     */
    @Override
    public List<Amenity> getAmenitiesByHotelId(int hotelId) {
//      return amenityRepository.findAmenitiesByHotelId(hotelId);
        return amenityRepository.findByHotelsHotelId(hotelId);
    }

    /**
     * Retrieve amenities associated with a specific room ID.
     *
     * @param roomId the ID of the room
     * @return List of Amenity entities associated with the given room
     */
    @Override
    public List<Amenity> getAmenitiesByRoomId(int roomId) {
//        return amenityRepository.findAmenitiesByRoomId(roomId);
        return amenityRepository.findByRoomsRoomId(roomId);
    }

    /**
     * Save an amenity entity to the database.
     *
     * @param amenity the Amenity entity to be saved
     */
    @Override
    public void saveAmenity(Amenity amenity) {
        amenityRepository.save(amenity);
    }

    /**
     * Delete an amenity entity by its ID.
     *
     * @param id the ID of the amenity to be deleted
     */
    @Override
    public void deleteAmenity(int id) {
        amenityRepository.deleteById(id);
    }

    /**
     * Check if an amenity with the given name and description already exists.
     *
     * @param amenity the Amenity entity to check
     * @return true if the amenity exists, false otherwise
     */
    @Override
    public boolean existsAmenity(Amenity amenity) {
        return amenityRepository.existsByNameAndDescription(amenity.getName(), amenity.getDescription());
    }

    /**
     * Check if an amenity exists by its ID.
     *
     * @param amenityId the ID of the amenity
     * @return true if the amenity exists, false otherwise
     */
    @Override
    public boolean existsAmenityById(int amenityId) {
        return amenityRepository.existsById(amenityId);
    }

    /**
     * Prepare an amenity for saving by associating it with selected hotels and rooms.
     *
     * @param amenity the Amenity entity to be prepared
     * @param hotelIds list of hotel IDs to associate
     * @param roomIds list of room IDs to associate
     * @return the prepared Amenity entity
     */
    //For AmenityController (Frontend)
    @Override
    public Amenity prepareAmenityForSave(Amenity amenity, List<Integer> hotelIds, List<Integer> roomIds) {
        List<Hotel> selectedHotels = hotelIds != null && !hotelIds.isEmpty() ? new ArrayList<>(hotelRepository.findAllById(hotelIds)) : new ArrayList<>();
        List<Room> selectedRooms = roomIds != null && !roomIds.isEmpty() ? new ArrayList<>(roomRepository.findAllById(roomIds)) : new ArrayList<>();
        amenity.setHotels(selectedHotels);
        amenity.setRooms(selectedRooms);
        return amenity;
    }

    /**
     * Retrieve a list of all hotels.
     *
     * @return List of Hotel entities
     */
    //For AmenityController (Frontend)
    @Override
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    /**
     * Retrieve a list of all rooms.
     *
     * @return List of Room entities
     */
    //For AmenityController (Frontend)
    @Override
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

}
