package ru.netology;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RadioTest {

    @Test
    public void shouldSetNumberChanelBorderMax() {
        Radio radio = new Radio();

        int newNumberCurrentStation = 9;

        radio.setNumberChanel(newNumberCurrentStation);
        int expected = 9;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetNumberChanelBorderMin() {
        Radio radio = new Radio();

        int newNumberCurrentStation = 0;

        radio.setNumberChanel(newNumberCurrentStation);
        int expected = 0;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetNumberChanelNegative() {
        Radio radio = new Radio();

        int newNumberCurrentStation = -1;

        int expected = radio.getNumberCurrentStation();
        radio.setNumberChanel(newNumberCurrentStation);
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetNumberChanelBiggerMax() {
        Radio radio = new Radio();

        int newNumberCurrentStation = 10;

        int expected = radio.getNumberCurrentStation();
        radio.setNumberChanel(newNumberCurrentStation);
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetNextChanelNormal() {
        Radio radio = new Radio();
        radio.setNumberChanel(6);
        radio.next();
        int expected = 7;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetNextChanelMax() {
        Radio radio = new Radio();
        radio.setNumberChanel(9);
        radio.next();
        int expected = 0;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetPrevChanelNormal() {
        Radio radio = new Radio();
        radio.setNumberChanel(6);
        radio.prev();
        int expected = 5;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetPrevChanelMin() {
        Radio radio = new Radio();
        radio.prev();
        int expected = 9;
        int actual = radio.getNumberCurrentStation();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetIncreaseVolumeSoundNormal() {
        Radio radio = new Radio();
        radio.setCurrentVolumeSound(66);
        radio.increaseVolumeSound();
        int expected = 67;
        int actual = radio.getCurrentVolumeSound();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetIncreaseVolumeSoundMax() {
        Radio radio = new Radio();
        radio.setCurrentVolumeSound(100);
        radio.increaseVolumeSound();
        int expected = 100;
        int actual = radio.getCurrentVolumeSound();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetReductionVolumeSoundNormal() {
        Radio radio = new Radio();
        radio.setCurrentVolumeSound(66);
        radio.reductionVolumeSound();
        int expected = 65;
        int actual = radio.getCurrentVolumeSound();
        Assertions.assertEquals(expected, actual);
    }
    @Test
    public void shouldSetReductionVolumeSoundMin() {
        Radio radio = new Radio();
        radio.reductionVolumeSound();
        int expected = 0;
        int actual = radio.getCurrentVolumeSound();
        Assertions.assertEquals(expected, actual);
    }
}
