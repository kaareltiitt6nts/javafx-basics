package com.kaareltiitt6nts.javafxbasic;

import javafx.application.Application;

import java.io.InputStreamReader;
import java.io.Reader;
import java.util.Scanner;

public class Launcher {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter window title: ");
        String title = scanner.nextLine();

        Application.launch(WindowTitleApplication.class, "--title="+title);
    }
}
