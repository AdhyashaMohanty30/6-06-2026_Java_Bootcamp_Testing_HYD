package list;

import java.util.*;

public class C_01_ArrayList {
    public static void main(String[] args) {
        
        ArrayList<String> arr = new ArrayList<String>();

        arr.add("Selenium WebDriver");
        arr.add("QTP");
        arr.add("POSTMAN");
        arr.add("JMeter");
        arr.add("Appium");

        String output = arr.get(3);  // Index starts from 0

        System.out.println("The Element is : " + output);
        System.out.println("***********************");

        System.out.println("The Elements are : " + arr);
    }
}