package com.demo.locking_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.locking_system.entity.Seat;
import com.demo.locking_system.repository.SeatRepository;

import jakarta.transaction.Transactional;

@Service
public class MovieTicketBookingService {
 @Autowired //The @Autowired annotation is part of the Spring Framework and is used for dependency injection. It allows Spring to automatically resolve and inject the required beans into a class.
 private SeatRepository seatRepository;

 @Transactional
 public Seat bookSeatWithOptimisticLock(Long seatId){
    //fetch the existing seat by id
   Seat seat=seatRepository.findById(seatId) 
              .orElseThrow(()->new RuntimeException("Seat not found with id "+seatId));
    
   System.out.println(Thread.currentThread().getName()+" fetched seat with version "+seat.getVersion());

   if(seat.isBooked()){
    throw new RuntimeException("Seat already booked !");
   }
   
   //booking seat
   seat.setBooked(true);
   
   //version check will occurs here
   return seatRepository.save(seat);
 }
 
 @Transactional
 public void bookSeatWithPessimisticLock(Long seatId){
  System.out.println(Thread.currentThread().getName()+" is attempting to fetch the seat");

  Seat seat=seatRepository.findByIdAndLock(seatId);

  System.out.println(Thread.currentThread().getName()+" acquired the lock for seat id "+ seatId);

  if(seat.isBooked()){
    System.out.println(Thread.currentThread().getName()+" failed Seat Id "+seatId+" is already booked");
    throw new RuntimeException("Seat already booked !");
  }

  //booking seat
  System.out.println(Thread.currentThread().getName()+" booking the seat "+seatId);

  seat.setBooked(true);

  seatRepository.save(seat);
  System.out.println(Thread.currentThread().getName()+" successfully book the seat with ID"+ seatId);
 }
}
