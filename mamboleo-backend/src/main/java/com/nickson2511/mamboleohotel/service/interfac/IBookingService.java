package com.nickson2511.mamboleohotel.service.interfac;

import com.nickson2511.mamboleohotel.dto.Response;
import com.nickson2511.mamboleohotel.entity.Booking;

public interface IBookingService {

    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);

    Response findBookingByConfirmationCode(String confirmationCode);

    Response getAllBookings();

    Response cancelBooking(Long bookingId);
}
