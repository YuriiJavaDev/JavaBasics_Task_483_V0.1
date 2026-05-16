## Searching and Sorting Elements in Java Collections.

### 1. Searching for Elements in Collections

#### Searching with Standard Methods

When we have a list, for example, of names:

```java
List<String> names = List.of("Anna", "Boris", "Victoria", "Anna", "Dmitry");
```

Java offers several convenient methods for searching:

- contains(Object o) — checks if the element is in the collection.
- indexOf(Object o) — returns the first index of the element (or -1 if not found).
- lastIndexOf(Object o) — returns the last index of the element (or -1).

**Examples:**

```java
System.out.println(names.contains("Anna")); // true
System.out.println(names.indexOf("Anna")); // 0
System.out.println(names.lastIndexOf("Anna")); // 3
System.out.println(names.contains("Sergey")); // false
```

**Fact:** Set collections don't have indexOf or lastIndexOf methods—Sets don't have indices at all, only unique values.

#### Conditional Search

Sometimes you need to find not a specific value, but an element that matches a condition. For example, find the first name longer than 6 characters. A regular for loop works well: once you've found a matching element, use break.

```java
    List<String> names = List.of("Anna", "Boris", "Victoria", "Anna", "Dmitry");
    
    String found = null;
    for (String name : names) {
        if (name.length() > 6) {
            found = name;
            break; // Found the first matching value, we can exit the loop
        }
    }
    System.out.println(found); // Victoria
```

#### Finding the maximum and minimum values

For collections with comparable elements (for example, numbers), you can quickly find the maximum and minimum using the Collections class.

```java
    List<Integer> numbers = List.of(10, 5, 20, 7, 20, 3);
    
    int max = Collections.max(numbers); // 20
    int min = Collections.min(numbers); // 3
    
    System.out.println("Maximum: " + max);
    System.out.println("Minimum: " + min);
```

**Important:** The elements must be comparable (implement Comparable), otherwise you will need to pass a comparator.

- **Comparator version for objects**

👉 You can set the minimum search rule on the fly.

```java
Collections.min(list, comparator);
//or
Collections.min(list, (a,b)->Integer.compare(a.getName().length(),b.getName().length()));
//or "minimum" by name
Collections.min(list,(a,b)->a.getName().compareTo(b.getName()))
```

### 2. Sorting Collections

#### Default List Sorting

Only mutable lists (e.g., ArrayList, LinkedList) can be sorted. Set and Map collections do not support direct sorting.

By default, sorting is in "natural order": ascending for numbers and alphabetical for strings.

```java
List<Integer> numbers = new ArrayList<>(List.of(5, 1, 7, 3));
    Collections.sort(numbers);
    System.out.println(numbers); // [1, 3, 5, 7]
```

The same can be done using the list's sort method:

```java
List<Integer> numbers = new ArrayList<>(List.of(5, 1, 7, 3));
    numbers.sort(null); // null means: use natural order
    System.out.println(numbers); // [1, 3, 5, 7]
```

#### Sorting with a comparator

If you need a custom rule—for example, sorting strings by length:

```java
List<String> words = new ArrayList<>(List.of("cat", "elephant", "fly", "rhinoceros"));
    
    words.sort(Comparator.comparingInt(String::length));
    System.out.println(words); // [cat, fly, elephant, rhinoceros]
```

**Reversed:**

```java
    words.sort(Comparator.comparingInt(String::length).reversed());
    System.out.println(words); // [rhinoceros, fly, elephant, cat]
```

**Old style via** Collections.sort:

```java
    Collections.sort(words, Comparator.comparingInt(String::length));
```

### 3. Sorting Specifics for Different Collections

#### Sorting only modifies the list

Sorting methods (sort, Collections.sort) only work with collections that maintain element order (e.g., List). Set and Map do not have such methods.

**Attempt to sort a Set:**

```java
Set<Integer> mySet = new HashSet<>(List.of(3, 1, 2));
    Collections.sort(mySet); // Compilation error: sort expects a List!
```

If you need to get a sorted list from a Set:

```java
List<Integer> sortedFromSet = new ArrayList<>(mySet);
    Collections.sort(sortedFromSet);
    System.out.println(sortedFromSet); // [1, 2, 3]
```

#### Sorting a Map: by keys and by values

You can't sort a Map directly, but you can:

- Get a list of key-value pairs
- Sort it as needed
- Build a new Map if needed

**Example: sorting by values**

```java
Map<String, Integer> scores = Map.of(
"Anna", 15,
"Boris", 20,
"Vika", 12
);

List<Map.Entry<String, Integer>> entries = new ArrayList<>(scores.entrySet());
    entries.sort(Map.Entry.comparingByValue());
    
    for (Map.Entry<String, Integer> entry : entries) {
        System.out.println(entry.getKey() + ": " + entry.getValue());
    }
        // Vika: 12
        // Anna: 15
        // Boris: 20
```

#### Sorting objects by field

Let's say we have a user class:

```java
class User {
    String name;
    int age;
    
    User(String name, int age) {
        this.name = name;
        this.age = age;
    }
    @Override
    public String toString() {
        return name + " (" + age + ")";
    }
}
```

And a list of users:

```java
List<User> users = new ArrayList<>(List.of(
new User("Anna", 22),
new User("Boris", 18),
new User("Vika", 25)
));
```

**Sorting by age:**

```java
    users.sort(Comparator.comparingInt(u -> u.age));
    System.out.println(users); // [Boris (18), Anna (22), Vika (25)]
```

**In reverse order:**

```java
    users.sort(Comparator.comparingInt((User u) -> u.age).reversed());
    System.out.println(users); // [Vika (25), Anna (22), Boris (18)]
```

### 4. Common Errors When Searching and Sorting Collections

**Error №1: Sorting an immutable list.** Lists created using List.of(...) cannot be modified – calling sort will result in an UnsupportedOperationException.

```java
    List<Integer> immutable = List.of(3, 1, 2);
    immutable.sort(null); // Throws an exception!
```

**Error №2: Sorting a Set or Map directly.** Sorting methods don't work with Sets and Maps. If you need to sort, first convert the data to a list.

**Error №3: Incorrect object comparison.** Don't subtract integers directly when comparing - overflows are possible. Instead of u1.age - u2.age, use Integer.compare or Comparator.comparingInt.

```java
// users.sort((u1, u2) -> u1.age - u2.age); // Works, but is dangerous when overflowing!
```
**Error №4: Using contains for complex searches.** The contains method only checks for an exact match (using equals). If you need to search by part of a string or an object field, use a loop with a conditional check or comparators/streams.
