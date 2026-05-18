/**
 *  Java program to demonstrate Map interface and realization.
 */

package com.mymaps;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/**
 *  MapDemo class.
 */
public class MapDemo {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a HashMap.
        Map map = new HashMap();

        // Printing a map to console.
        System.out.println("Map is : " + map); // Output: Map is : {}

        // adding values to a map.
        map.put(1, "alpha");
        map.put(2, "beta");
        map.put(3, "gamma");

        // Printing the map to console.
        System.out.println("Map after adding elements" + map); // Output: Map after adding elements{1=alpha, 2=beta,
                                                               // 3=gamma}

        // Removing element 2.
        map.remove(2);

        // Printing a map after remove() to console.
        System.out.println("Map is : " + map); // Output: Map is : {1=alpha, 3=gamma}

        // Adding element 2 back.
        map.put(2, "beta");

        // Iterating through the map.
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {

            System.out.println("The values inside the map is: " + map.get(it.next()));
            // Output: The values inside the map is: alpha
                      //The values inside the map is: beta
                      //The values inside the map is: gamma

        }
    }
}