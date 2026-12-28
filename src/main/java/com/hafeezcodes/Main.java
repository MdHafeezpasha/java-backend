package com.hafeezcodes;

import notificationservices.Emailservice;
import notificationservices.Notificationservice;
import notificationservices.PopupNotificationservice;
import notificationservices.smsservice;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        Notificationservice ns = new PopupNotificationservice();

        Orderservice os = new Orderservice(ns);
        os.ordernotify();

    }
}
