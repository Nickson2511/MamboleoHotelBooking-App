package com.nickson2511.mamboleohotel.utils;

import com.nickson2511.mamboleohotel.dto.BookingDTO;
import com.nickson2511.mamboleohotel.dto.RoomDTO;
import com.nickson2511.mamboleohotel.dto.UserDTO;
import com.nickson2511.mamboleohotel.entity.Booking;
import com.nickson2511.mamboleohotel.entity.Room;
import com.nickson2511.mamboleohotel.entity.User;

import java.security.SecureRandom;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 🧠 Utils Class
 * --------------------------------------------------------------
 * This utility class provides helper methods used throughout
 * the hotel management system — including:
 *    Random confirmation code generation
 *    Entity-to-DTO mapping for User, Room, and Booking
 *
 * DTO (Data Transfer Object) classes are used to send only
 * the necessary data to the frontend instead of full entities.
 */
public class Utils {

    // Character set for generating random confirmation codes
    private static final String ALPHANUMERIC_STRING = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";

    // SecureRandom ensures strong random number generation for security
    private static final SecureRandom secureRandom = new SecureRandom();

    // --------------------------------------------------------------
    // 🔹 Generate Random Booking Confirmation Code
    // --------------------------------------------------------------
    /**
     * Generates a random alphanumeric confirmation code of the given length.
     * Example output: "G9K23X"
     *
     * @param length number of characters in the confirmation code
     * @return generated random code as a string
     */
    public static String generateRandomConfirmationCode(int length) {
         StringBuilder builder = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int randomIndex = secureRandom.nextInt(ALPHANUMERIC_STRING.length());
            char randomChar = ALPHANUMERIC_STRING.charAt(randomIndex);
            builder.append(randomChar);
        }

        return builder.toString();
    }

    // --------------------------------------------------------------
    // 🔹 Convert User Entity → UserDTO
    // --------------------------------------------------------------
    /**
     * Maps the User entity object to a lightweight UserDTO
     * containing only necessary fields.
     *
     * @param user the User entity from the database
     * @return UserDTO with selected user data
     */
    public static UserDTO mapUserEntityToUserDTO(User user) {
        UserDTO dto = new UserDTO();

        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhoneNumber(user.getPhoneNumber());
        dto.setRole(user.getRole());

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert Room Entity → RoomDTO
    // --------------------------------------------------------------
    /**
     * Maps the Room entity to RoomDTO.
     *
     * @param room Room entity from the database
     * @return RoomDTO containing simplified data
     */
    public static RoomDTO mapRoomEntityToRoomDTO(Room room) {
        RoomDTO dto = new RoomDTO();

        dto.setId(room.getId());
        dto.setRoomType(room.getRoomType());
        dto.setRoomPrice(room.getRoomPrice());
        dto.setRoomPhotoUrl(room.getRoomPhotoUrl());
        dto.setRoomDescription(room.getRoomDescription());

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert Booking Entity → BookingDTO
    // --------------------------------------------------------------
    /**
     * Maps a Booking entity to a BookingDTO object.
     *
     * @param booking Booking entity from the database
     * @return BookingDTO with essential booking info
     */
    public static BookingDTO mapBookingEntityToBookingDTO(Booking booking) {
        BookingDTO dto = new BookingDTO();

        dto.setId(booking.getId());
        dto.setCheckInDate(booking.getCheckInDate());
        dto.setCheckOutDate(booking.getCheckOutDate());
        dto.setNumOfAdults(booking.getNumOfAdults());
        dto.setNumOfChildren(booking.getNumOfChildren());
        dto.setTotalNumOfGuest(booking.getTotalNumOfGuest());
        dto.setBookingConfirmationCode(booking.getBookingConfirmationCode());

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert Room Entity → RoomDTO (with bookings included)
    // --------------------------------------------------------------
    /**
     * Converts Room entity to RoomDTO, including the list of bookings
     * associated with that room.
     *
     * @param room Room entity with bookings
     * @return RoomDTO including booking information
     */
    public static RoomDTO mapRoomEntityToRoomDTOPlusBookings(Room room) {
        RoomDTO dto = mapRoomEntityToRoomDTO(room);

        if (room.getBookings() != null) {
            dto.setBookings(
                    room.getBookings()
                            .stream()
                            .map(Utils::mapBookingEntityToBookingDTO)
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert Booking Entity → BookingDTO (with room & user)
    // --------------------------------------------------------------
    /**
     * Converts a Booking entity into BookingDTO, including related room
     * and optionally user details.
     *
     * @param booking Booking entity
     * @param mapUser whether to include user details
     * @return BookingDTO including optional nested data
     */
    public static BookingDTO mapBookingEntityToBookingDTOPlusBookedRooms(Booking booking, boolean mapUser) {
        BookingDTO dto = mapBookingEntityToBookingDTO(booking);

        if (mapUser) {
            dto.setUser(mapUserEntityToUserDTO(booking.getUser()));
        }

        if (booking.getRoom() != null) {
            dto.setRoom(mapRoomEntityToRoomDTO(booking.getRoom()));
        }

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert User Entity → UserDTO (with bookings & rooms)
    // --------------------------------------------------------------
    /**
     * Converts a User entity to a UserDTO, including the user’s bookings
     * and each booked room’s details.
     *
     * @param user User entity from DB
     * @return UserDTO with nested booking & room data
     */
    public static UserDTO mapUserEntityToUserDTOPlusUserBookingsAndRoom(User user) {
        UserDTO dto = mapUserEntityToUserDTO(user);

        if (!user.getBookings().isEmpty()) {
            dto.setBookings(
                    user.getBookings()
                            .stream()
                            .map(booking -> mapBookingEntityToBookingDTOPlusBookedRooms(booking, false))
                            .collect(Collectors.toList())
            );
        }

        return dto;
    }

    // --------------------------------------------------------------
    // 🔹 Convert Lists of Entities → Lists of DTOs
    // --------------------------------------------------------------
    /**
     * Converts a list of User entities into a list of UserDTOs.
     */
    public static List<UserDTO> mapUserListEntityToUserListDTO(List<User> userList) {
        return userList
                .stream()
                .map(Utils::mapUserEntityToUserDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converts a list of Room entities into a list of RoomDTOs.
     */
    public static List<RoomDTO> mapRoomListEntityToRoomListDTO(List<Room> roomList) {
        return roomList
                .stream()
                .map(Utils::mapRoomEntityToRoomDTO)
                .collect(Collectors.toList());
    }

    /**
     * Converts a list of Booking entities into a list of BookingDTOs.
     */
    public static List<BookingDTO> mapBookingListEntityToBookingListDTO(List<Booking> bookingList) {
        return bookingList
                .stream()
                .map(Utils::mapBookingEntityToBookingDTO)
                .collect(Collectors.toList());
    }
}
