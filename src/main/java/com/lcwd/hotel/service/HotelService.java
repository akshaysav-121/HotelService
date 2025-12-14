package com.lcwd.hotel.service;

import java.util.List;

import com.lcwd.hotel.entities.Hotel;

public interface HotelService {
	
	//create a new hotel resource
	
	Hotel createHotel(Hotel hotel);
	
	/* get all hotels */
	
	List<Hotel> getAllHotels();
	
	/* get singl hotel based on hotelId */
	
	Hotel getHotel(Long hotelId);
	
	//update hotel
	
	Hotel updateHotel(Long hotelId, Hotel h);
	
	//delete hotel by its id
	
	public void deleteHotel(Long hotelId);

}
