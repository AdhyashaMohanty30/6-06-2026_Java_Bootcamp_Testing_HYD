package list;

import java.util.ArrayList;

public class C_03_ArrayList_EnchancedForLoop {
    public static void main(String[] args) {

        ArrayList<String> arr = new ArrayList<String>();

   
        arr.add("Selenium");
        arr.add("QTP");
        arr.add("POSTMAN");
        arr.add("JMeter");
        arr.add("Appium");

      
        for ( String v : arr ) {
        	   System.out.println("Elements are :" + v );
        }
    }
}
    