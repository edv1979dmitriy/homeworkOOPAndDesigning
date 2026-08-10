package ru.netology;

public class Radio {

    int numberCurrentStation;
    int currentVolumeSound;

    public int getNumberCurrentStation(){
        return numberCurrentStation;
    }

    public int getCurrentVolumeSound() {
        return currentVolumeSound;
    }

    public void setNumberChanel(int newNumberCurrentStation) {
        if (newNumberCurrentStation < 0) {
            return;
        }
        if (newNumberCurrentStation > 9) {
            return;
        }
        numberCurrentStation = newNumberCurrentStation;
    }

    public void next() {
        if (numberCurrentStation == 9) {
            numberCurrentStation = 0;
        } else {
            numberCurrentStation++;
        }
    }

    public void prev() {
        if (numberCurrentStation == 0) {
            numberCurrentStation = 9;
        } else {
            numberCurrentStation--;
        }
    }

    public void setCurrentVolumeSound(int newCurrentVolumeSound) {
        currentVolumeSound = newCurrentVolumeSound;
    }

    public void increaseVolumeSound() {
        if (currentVolumeSound >= 100) {
            return;
        }
        currentVolumeSound++;
    }

    public void reductionVolumeSound() {
        if (currentVolumeSound <= 0) {
            return;
        }
        currentVolumeSound--;
    }
}
