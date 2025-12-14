package com.lcwd.hotel.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lcwd.hotel.HotelServiceApplication;
import com.lcwd.hotel.entities.Hotel;
import com.lcwd.hotel.service.HotelService;

@RestController
@RequestMapping("/hotels")
public class HotelController {

    private final HotelServiceApplication hotelServiceApplication;
	@Autowired
	private HotelService hotelService;

    HotelController(HotelServiceApplication hotelServiceApplication) {
        this.hotelServiceApplication = hotelServiceApplication;
    } 
	
	//create a new hotel resource
	@PostMapping
	public ResponseEntity<Hotel> createHotel(@RequestBody Hotel hotel)
	{
		Hotel createdHotel = hotelService.createHotel(hotel);
		return ResponseEntity.status(HttpStatus.CREATED).body(hotel);
	}
	
	//get single hotel
	
	@GetMapping("/{hotelId}")
	
	public ResponseEntity<Hotel> getHotel(@PathVariable Long hotelId)
	{
		Hotel hotel = hotelService.getHotel(hotelId);
		
		return ResponseEntity.status(HttpStatus.OK).body(hotel);
	}
	
	//get the list of all hotels
	@GetMapping
	public ResponseEntity<List<Hotel>> getAllHotels()
	{
		List<Hotel> allHotels = hotelService.getAllHotels();
		
		return ResponseEntity.status(HttpStatus.OK).body(allHotels);
	}
	
	//delete the hotel based on id
	
	@DeleteMapping("/deleteHotel/{hotelId}")
	public ResponseEntity<String> deleteHotel(@PathVariable Long hotelId) {
	    hotelService.deleteHotel(hotelId);
	    return ResponseEntity.status(HttpStatus.OK).body("Hotel deleted successfully!");
	}
	
	//update hotel based on id
	
	@PutMapping("/{hotelId}")
	public ResponseEntity<Hotel> updateHotel(@PathVariable Long hotelId, @RequestBody Hotel hotelDetails) {
	    Hotel updatedHotel = hotelService.updateHotel(hotelId, hotelDetails);
	    return ResponseEntity.ok(updatedHotel);
	}

	
	

}
