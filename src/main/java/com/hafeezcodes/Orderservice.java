package com.hafeezcodes;

import notificationservices.Notificationservice;
import notificationservices.smsservice;

public class Orderservice {
    Notificationservice nss;
    public Orderservice(Notificationservice notificationservice){
        this.nss = notificationservice;
    }
    void ordernotify(){

        System.out.println("Order placed ");
        nss.notificationservice();

    }
}
