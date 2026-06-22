package list;

import java.util.ArrayList;

public class C_02_ArrayList_ForLoop {
    public static void main(String[] args) {

        ArrayList<String> arr = new ArrayList<String>();

   
        arr.add("Selenium");
        arr.add("QTP");
        arr.add("POSTMAN");
        arr.add("JMeter");
        arr.add("Appium");

        int ListSize  = arr.size();
        
        System.out.println("The size of the array list is :" + arr.size());
        
        for (int i = 0; i < arr.size(); i++) {
            System.out.println("Elements in sequence are:" + arr.get(i));
        }
    }
}