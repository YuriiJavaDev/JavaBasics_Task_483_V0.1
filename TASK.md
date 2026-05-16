### You are a wildlife explorer, diligently recording the sequence of animal sightings in a mysterious forest. Sometimes you need to know not just *if* an animal was seen, but also exactly *when* it first appeared and when it was last seen in your log.

#### - Your task begins by creating a list to store your animalSightings. Fill this list with the following sequence: "cat", "dog", "cat", "mouse".

#### - Now your specific mission is to track the elusive "cat". Using the built-in capabilities of your list, determine the very first position (index) where the "cat" was seen. Immediately after that, find the very last position (index) where the "cat" appeared.

#### - Finally, display both of these important indices on the screen, separated by a space, providing a clear timeline of the "cat's" presence.

```java

import java.util.ArrayList;
import java.util.List;

public class WildlifeTrackerApp {
    public static void main(String[] args) {
        // Create a list of animal sightings
        List<String> animalSightings = new ArrayList<>();
        // Populate the list in the desired order
        animalSightings.add("cat");
        animalSightings.add("dog");
        animalSightings.add("cat");
        animalSightings.add("mouse");
        
        // Find the index of the first occurrence of "cat" (built-in List method)
        
        // Find the index of the last occurrence of "cat"
        
        // Print both indices separated by a space
        System.out.println(firstIndex + " " + lastIndex);
    }
}
```
