package com.codingshuttle.projects.airbnb.service;

import com.codingshuttle.projects.airbnb.dto.HotelDto;
import com.codingshuttle.projects.airbnb.entity.Hotel;

public interface HotelService {

    HotelDto createNewHotel(HotelDto hoteldto);
    HotelDto getHotelById(Long id);
    HotelDto updateHotelById(Long id, HotelDto hotelDto);
    void deleteHotelById(Long id);
}
