package ru.netology;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data

public class Radio {

    int numberCurrentStation;
    int currentVolumeSound;
    int theNumberOfStations = 10;
    int numberMaxStation = 9;

//    public Radio(){}

    public Radio(int theNumberOfStations) {
        if (theNumberOfStations < 1) {
            return;
        }
        this.theNumberOfStations = theNumberOfStations;
        this.numberMaxStation = theNumberOfStations - 1;
    }

    public  int getTheNumberOfStations() {
        return theNumberOfStations;
    }

    public int getNumberMaxStation() {
        return numberMaxStation;
    }

    public int getNumberCurrentStation(){
        return numberCurrentStation;
    }

    public int getCurrentVolumeSound() {
        return currentVolumeSound;
    }

    public void setNumberCurrentStation(int newNumberCurrentStation) {
        if (newNumberCurrentStation < 0) {
            return;
        }
        if (newNumberCurrentStation > numberMaxStation) {
            return;
        }
        numberCurrentStation = newNumberCurrentStation;
    }

    public void next() {
        if (numberCurrentStation == numberMaxStation) {
            numberCurrentStation = 0;
        } else {
            numberCurrentStation++;
        }
    }

    public void prev() {
        if (numberCurrentStation == 0) {
            numberCurrentStation = numberMaxStation;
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
