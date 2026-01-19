package com.projekti2;

import java.util.Scanner;

public class App {
    public static void main( String[] args ){
        Scanner sc = new Scanner(System.in);

        System.out.print("Anna auton merkki: ");
        String merkki = sc.nextLine();

        System.out.print("Anna auton malli: ");
        String malli = sc.nextLine();

        Car car = new Car(merkki, malli, 0);

        boolean exit = false;
        while(!exit){
            System.out.println("1) Näytä auton tila");
            System.out.println("2) Muokkaa auton merkkiä ja mallia");
            System.out.println("3) Kiihdytä autoa");
            System.out.println("4) Hidasta autoa");
            System.out.println("0) Lopeta ohjelma");

            int valinta = Integer.parseInt(sc.nextLine());

                switch(valinta){
                    case 1:
                        car.tila();
                        break;

                    case 2:
                        System.out.print("Anna uusi auton merkki: ");
                        car.setMerkki(sc.nextLine());
                        System.out.print("Anna uusi auton malli: ");
                        car.setMalli(sc.nextLine());
                        break;
                    
                    case 3:
                        System.out.print("Kuinka monta km/h haluat kiihdyttää? ");
                        int i = Integer.parseInt(sc.nextLine());
                        car.kiihdytä(i);
                        break;
                    
                    case 4:
                        System.out.print("Kuinka monta km/h haluat hidastaa? ");
                        int x = Integer.parseInt(sc.nextLine());
                        car.hidasta(x);
                        break;
                    
                    case 0:
                        System.out.println("Kiitos ohjelman käytöstä.");
                        exit = true;
                        break;
                    
                    default:
                        System.out.println("Syöte oli väärä");

                }
        


        }

        sc.close();
    }
}