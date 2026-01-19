package com.projekti2;

public class Car {
    private String merkki;
    private String malli;
    private int nopeus;
    
    public Car(String merkki, String malli, int nopeus) {
        this.merkki = merkki;
        this.malli = malli;
        this.nopeus = 0;
    }

    public void tila(){
        System.out.println("Auto: " + merkki + " " + malli + ", Nopeus: " + nopeus + " km/h");
    }

    public void setMerkki(String merkki){
        this.merkki = merkki;
    }

    public void setMalli(String malli){
        this.malli = malli;
    }

    public void kiihdytä(int kmh ){
        if (kmh < 0){
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
            return;
        }
        nopeus += kmh;
    }

     public void hidasta(int kmh ){
        if (kmh < 0){
            System.out.println("Nopeuden täytyy olla positiivinen luku.");
            return;
        }
        nopeus -= kmh;
        if (nopeus < 0){
            nopeus = 0;
        }
    }
}