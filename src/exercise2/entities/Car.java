package exercise1.entities;

import exercise2.exceptions.ValidationException;

public class Car {
    private double km;
    private double litri;

    public Car(double km, double litri) {
        this.km = km;
        this.setLitri(litri);
    }

    public void setLitri(double litri) {
        if (litri == 0) {
            throw new ValidationException("Errore: Impossibile dividere per zero litri!");
        }
        this.litri = litri;
    }

    public double calcolaKmALitro() {
        return this.km / this.litri;
    }
}