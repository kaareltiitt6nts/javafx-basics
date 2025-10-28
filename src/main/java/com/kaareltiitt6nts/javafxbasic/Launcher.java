package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;

public class Launcher {
    public static void main(String[] args) {
        for (String arg : args) {
            System.out.println(arg);
        }
        Application.launch(BorderPaneApplication.class, args);
    }
}
