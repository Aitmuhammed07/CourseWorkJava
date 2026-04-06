package org.example;

import org.example.app.Menu;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {


        new Thread(() -> System.out.println("App started...")).start();

        new Menu().start();


    }
}
