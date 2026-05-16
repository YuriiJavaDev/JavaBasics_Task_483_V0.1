package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.List;

/**
 * Application for tracking first and last occurrences of animal sightings in a log.
 */
public class WildlifeTrackerApp {

    public static void main(String[] args) {
        // Create a list of animal sightings
        List<String> animalSightings = new ArrayList<>();

        // Populate the list in the exact required order
        animalSightings.add("cat");
        animalSightings.add("dog");
        animalSightings.add("cat");
        animalSightings.add("mouse");

        // Find the index of the first occurrence (searches from left to right)
        int firstIndex = animalSightings.indexOf("cat");

        // Find the index of the last occurrence (searches from right to left)
        int lastIndex = animalSightings.lastIndexOf("cat");

        // Print both indices with clear, professional context
        System.out.println("Sighting Timeline for 'cat':");
        System.out.println("First appearance index: " + firstIndex);
        System.out.println("Last appearance index: " + lastIndex);
    }
}