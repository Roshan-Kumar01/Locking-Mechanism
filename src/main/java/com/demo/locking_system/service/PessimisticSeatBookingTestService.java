package com.demo.locking_system.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PessimisticSeatBookingTestService {
    @Autowired
    private MovieTicketBookingService movieTicketBookingService;

    public void testPessimisticLocking(Long seatId) throws InterruptedException {
        Thread th1 = new Thread(()->{
            try{
                movieTicketBookingService.bookSeatWithPessimisticLock(seatId);
            }catch(RuntimeException e){
                System.out.println(Thread.currentThread().getName()+" failed:"+e.getMessage());
            }
        });

        Thread th2 = new Thread(()->{
            try{
                movieTicketBookingService.bookSeatWithPessimisticLock(seatId);
            }catch(RuntimeException e){
                System.out.println(Thread.currentThread().getName()+" failed:"+ e.getMessage());
            }
        });

        th1.start();
        th2.start();

        th1.join();
        th2.join();
    }
}
