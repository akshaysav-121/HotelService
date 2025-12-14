package com.lcwd.hotel.impl;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.lcwd.hotel.entities.Hotel;
import com.lcwd.hotel.exception.ResourceNotFoundException;
import com.lcwd.hotel.repositories.HotelRepository;
import com.lcwd.hotel.service.HotelService;
@Service
public class HotelServiceImpl implements HotelService {
	
	@Autowired
	private HotelRepository hotelRepository;

	@Override
	public Hotel createHotel(@RequestBody Hotel hotel) {
		return hotelRepository.save(hotel);
		
	}

	@Override
	public List<Hotel> getAllHotels() {
		return hotelRepository.findAll();
	}

	@Override
	public Hotel getHotel(Long hotelId) {
		Hotel hotel = hotelRepository.findById(hotelId)
				.orElseThrow(()->new ResourceNotFoundException("Hotel with this id is not found"));
		return hotel;
	}

	@Override
	public Hotel updateHotel(Long hotelId,Hotel h) {
		Hotel updatedHotel = hotelRepository.save(h);
		return updatedHotel;
	}

	@Override
	public void deleteHotel(Long hotelId) {
		hotelRepository.deleteById(hotelId);
		
	}

	
	

}
