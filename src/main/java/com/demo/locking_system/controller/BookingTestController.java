package com.demo.locking_system.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.locking_system.service.OptimisticSeatBookingTestService;
import com.demo.locking_system.service.PessimisticSeatBookingTestService;

@RestController
@RequestMapping("/booking")
public class BookingTestController {
  @Autowired
    private OptimisticSeatBookingTestService optimisticSeatBookingTestService;
    @Autowired
    private PessimisticSeatBookingTestService pessimisticSeatBookingTestService;


    @GetMapping("/optimistic/{seatId}")
    public String testOptimistic(@PathVariable Long seatId) throws InterruptedException {
        optimisticSeatBookingTestService.testOptimisticLocking(seatId);
        return "Optimistic locking test started! Check logs for results.";
    }

    @GetMapping("/pessimistic/{seatId}")
    public String testPessimistic(@PathVariable Long seatId) throws InterruptedException {
        pessimisticSeatBookingTestService.testPessimisticLocking(seatId);
        return "Pessimistic locking test started! Check logs for results.";
    }
}
