package list;

import java.util.*;

public class ArrayList_Iterator {
    public static void main(String[] args) {
        
        ArrayList<String> arr = new ArrayList<String>();

        arr.add("Selenium WebDriver");
        arr.add("QTP");
        arr.add("POSTMAN");
        arr.add("JMeter");
        arr.add("Appium");

        Iterator<String> itr = arr.iterator();

        while (itr.hasNext()) {
            String val = itr.next();
            System.out.println("Element is : " + val);
        }
    }
}