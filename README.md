# Wildlife Tracker: List Indexing Operations (JavaBasics_Task_483_V0.1)

## 📖 Description
Tracking occurrences within an ordered data set is a fundamental task in log analysis and auditing systems. This project explores the **List Searching** in Java. We simulate a wildlife explorer's log to pinpoint the exact sequence positions of a target element ("cat"). By leveraging `indexOf()` and `lastIndexOf()`, we efficiently determine the boundaries of an element's presence within an `ArrayList` without manual iteration, showcasing clean and optimized collection traversal.

## 📋 Requirements Compliance
- **Sequence Analysis**: Populated an `ArrayList` with a specific sequence of animal sightings.
- **Forward Search**: Used `List.indexOf()` to find the first occurrence of the target element.
- **Backward Search**: Used `List.lastIndexOf()` to find the final appearance of the target.
- **Contextual Logging**: Outputted the resulting indices cleanly with human-readable tracking info.

## 🚀 Architectural Stack
- Java 17+ (Collections Framework, List API)

## 🏗️ Implementation Details
- **WildlifeTrackerApp**: The main execution engine managing the sightings log and performing the boundary searches.

## 📋 Expected result
```text
Sighting Timeline for 'cat':
First appearance index: 0
Last appearance index: 2
```

## 💻 Code Example

Project Structure:

    JavaBasics_Task_483/
    ├── src/
    │   └── com/yurii/pavlenko/
    │                 └── app/
    │                     └── WildlifeTrackerApp.java
    ├── LICENSE
    ├── TASK.md
    ├── THEORY.md
    └── README.md

Code
```java
package com.yurii.pavlenko.app;

import java.util.ArrayList;
import java.util.List;

public class WildlifeTrackerApp {

    public static void main(String[] args) {

        List<String> animalSightings = new ArrayList<>();

        animalSightings.add("cat");
        animalSightings.add("dog");
        animalSightings.add("cat");
        animalSightings.add("mouse");

        int firstIndex = animalSightings.indexOf("cat");
        int lastIndex = animalSightings.lastIndexOf("cat");

        System.out.println("Sighting Timeline for 'cat':");
        System.out.println("First appearance index: " + firstIndex);
        System.out.println("Last appearance index: " + lastIndex);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
