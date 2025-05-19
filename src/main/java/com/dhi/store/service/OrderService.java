package com.dhi.store.service;

public class OrderService {

    private IPayementService payementService;

  //  public OrderService(PayementService payementService) {
    //    this.payementService = payementService;
   // }

    public void processOrder() {
        payementService.processPayment(400);
    }

    public void setPayementService(IPayementService payementService) {
        this.payementService = payementService;
    }
}
