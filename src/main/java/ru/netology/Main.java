package ru.netology;

public class Main {
    public static void main(String[] args) {

        Radio radio = new Radio();
        int actual = radio.getNumberCurrentStation();
        System.out.println(actual);
    }
}