package com.pft;

import com.pft.ui.ConsoleMenu;

public class App {

    public static void main(String[] args) {

        System.out.println("Starting Personal Finance Tracker...");

        ConsoleMenu menu = new ConsoleMenu();

        menu.start();
    }
}