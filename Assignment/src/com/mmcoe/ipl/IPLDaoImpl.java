package com.mmcoe.ipl;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class IPLDaoImpl {

    public static void main(String[] args) {

        Map<Integer, String> map = new HashMap<>();

        map.put(45, "Rohit Sharma | Mumbai Indians | ₹16.30 Crore | Yes");
        map.put(18, "Virat Kohli | Royal Challengers Bengaluru | ₹21 Crore | Yes");
        map.put(7, "MS Dhoni | Chennai Super Kings | ₹4 Crore | Yes");
        map.put(63, "Suryakumar Yadav | Mumbai Indians | ₹16.35 Crore | Yes");
        map.put(30, "Pat Cummins | Sunrisers Hyderabad | ₹18 Crore | No");

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Jersey Number: ");
            int jersey = sc.nextInt();

            if (!map.containsKey(jersey)) {
                throw new Exception("Player Not Found");
            }

           
            System.out.println("Jersey Number : " + jersey);

            String details[] = map.get(jersey).split("\\|");

            System.out.println("Player Name   : " + details[0].trim());
            System.out.println("Team Name     : " + details[1].trim());
            System.out.println("Team Amount   : " + details[2].trim());
            System.out.println("Plays for India : " + details[3].trim());

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        sc.close();
    }
}7