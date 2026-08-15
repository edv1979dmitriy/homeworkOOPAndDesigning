package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class RadioTest {

    // Конструкторы
    @Test
    public void testRadio(){
        Radio radio = new Radio();
        Assertions.assertEquals(0, radio.getNumberCurrentStation());
        Assertions.assertEquals(0, radio.getCurrentVolumeSound());
        Assertions.assertEquals(10, radio.getTheNumberOfStations());
        Assertions.assertEquals(9, radio.getNumberMaxStation());
    }

    @ParameterizedTest
    @CsvSource({
            "10, -1",
            "10, 0",
            "1, 1",
            "2, 2",
            "2147483646, 2147483646",
            "2147483647, 2147483647"
    })
    public void testRadioParamTheNumberOfStations(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        Assertions.assertEquals(expected, radio.getTheNumberOfStations());
    }

    @ParameterizedTest
    @CsvSource({
            "9, -1",
            "9, 0",
            "0, 1",
            "1, 2",
            "2147483645, 2147483646",
            "2147483646, 2147483647"
    })
    public void testRadioParamNumberMaxStation(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        Assertions.assertEquals(expected, radio.getNumberMaxStation());
    }

    // Номер текущей радиостанции
    @ParameterizedTest
    @CsvSource({
            "0, -1",
            "0, 0",
            "1, 1",
            "8, 8",
            "9, 9",
            "0, 10"
    })
    public void testSetNewNumberCurrentStation(int expected, int newNumberCurrentStation) {
        Radio radio = new Radio();
        radio.setNumberCurrentStation(newNumberCurrentStation);
        Assertions.assertEquals(expected, radio.getNumberCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 2",
            "2147483645, 2147483646",
            "2147483646, 2147483647"
    })
    public void testSetNextNumberCurrentStation(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        for (int i = 1; i < theNumberOfStations; i++) {
            radio.next();
        }
        Assertions.assertEquals(expected, radio.getNumberCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "0, 2",
            "0, 2147483646"
    })
    public void testSetNextNumberCurrentStationAfterMax(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        for (int i = 1; i <= theNumberOfStations; i++) {
            radio.next();
        }
        Assertions.assertEquals(expected, radio.getNumberCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "0, 2",
            "0, 2147483646",
            "0, 2147483647"
    })
    public void testSetPrevNumberCurrentStation(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        for (int i = theNumberOfStations; i > 0; i--) {
            radio.prev();
        }
        Assertions.assertEquals(expected, radio.getNumberCurrentStation());
    }

    @ParameterizedTest
    @CsvSource({
            "0, 1",
            "1, 2",
            "2147483645, 2147483646",
            "2147483646, 2147483647"
    })
    public void testSetPrevNumberCurrentStationAfterMin(int expected, int theNumberOfStations) {
        Radio radio = new Radio(theNumberOfStations);
        for (int i = theNumberOfStations; i >= 0; i--) {
            radio.prev();
        }
        Assertions.assertEquals(expected, radio.getNumberCurrentStation());
    }

    // Уровень громкости

    @Test
    public void testIncreaseVolumeSound() {
        Radio radio = new Radio();
        for (int i = 0; i <= 101; i++) {
            radio.increaseVolumeSound();
        }
        int expected = 100;
        Assertions.assertEquals(expected, radio.getCurrentVolumeSound());
    }

    @Test
    public void testReductionVolumeSound() {
        Radio radio = new Radio();
        radio.setCurrentVolumeSound(100);
        for (int i = 100; i >= -1; i--) {
            radio.reductionVolumeSound();
        }
        int expected = 0;
        Assertions.assertEquals(expected, radio.getCurrentVolumeSound());
    }
}
