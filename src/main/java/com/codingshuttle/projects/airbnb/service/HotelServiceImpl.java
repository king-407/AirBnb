package com.codingshuttle.projects.airbnb.service;

import com.codingshuttle.projects.airbnb.dto.HotelDto;
import com.codingshuttle.projects.airbnb.entity.Hotel;
import com.codingshuttle.projects.airbnb.exception.ResourceNotFoundException;
import com.codingshuttle.projects.airbnb.repository.Hotelrepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

private final Hotelrepository hotelrepository;
private final ModelMapper modelMapper;
    @Override
    public HotelDto createNewHotel(HotelDto hoteldto) {
        log.info("Creating a new hotel with name: {} ", hoteldto.getName());
        Hotel hotel=modelMapper.map(hoteldto, Hotel.class);
        hotel.setActive(false);
        hotel=hotelrepository.save(hotel);
        log.info("Created a new Hotel with id: {} ", hoteldto.getId());
        return modelMapper.map(hotel, HotelDto.class);

    }

    @Override
    public HotelDto getHotelById(Long id) {
       log.info("getting hotel with id: {}", id);
        Hotel hotel = hotelrepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found " + id));

        return modelMapper.map(hotel, HotelDto.class);

    }

    @Override
    public HotelDto updateHotelById(Long id, HotelDto hotelDto) {
        Hotel hotel = hotelrepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found " + id));
        modelMapper.map(hotelDto, hotel);
        hotelrepository.save(hotel);
        return modelMapper.map(hotel, HotelDto.class);
    }

    @Override
    public void deleteHotelById(Long id) {
        Hotel hotel = hotelrepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found " + id));
        hotelrepository.deleteById(id);

    }
}
