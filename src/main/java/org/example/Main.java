package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.

       /*შენი პროგრამა კითხულობს პროდუქტზე ფასს და მომხმარებლის ასაკს. თუ ასაკი > 65,
       დაბეჭდავს ფასს 20%-ით მცირებულს, სხვაგვარად — ფულს უცვლელს.*/

        Scanner sc = new Scanner(System.in);
        String[] product = {"banani", "vashvli", "kartofili"};
        int[] price = {100, 50, 30};


        System.out.print("sheiyvanet tkveni asaki: ");
        int asaki = sc.nextInt();
        System.out.println("sheiyvane indexi:");
        int indexi = sc.nextInt();
        System.out.println(product[indexi]);
//        System.out.print("Sheiyvanet produqtis nomeri(1=banani," +
//                "2=kartofili," +
//                "3=vashli: ");

        if (indexi == 0 && asaki > 65) {
            System.out.println(" tqventvis bananis fasi iqneba:" + (price[0] - (price[0] * 20 / 100)));
        } else if (indexi == 1 && asaki > 65) {
            System.out.println(" tqventvis vashli fasi iqneba:" + (price[1] - (price[1] * 20 / 100)));
        } else if (indexi == 2 && asaki > 65) {
            System.out.println(" tqventvis kartofili fasi iqneba:" + (price[2] - (price[2] * 20 / 100)));


        }


    }}

