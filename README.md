# Java Program: Number Conversion and String Manipulation

This project demonstrates **fundamental Java concepts** including:
- Number-to-String and String-to-Number conversions  
- String reversal  
- Usage of static constants and methods from `java.lang.Math`  
- Character and Character class operations  
- Autoboxing and unboxing  

---

## 🧩 Key Concepts Explained

### 1. Converting Between Numbers and Strings
- **To convert a number to a string:**
  ```java
  String str = String.valueOf(123);
  ```
- **To convert a string to a number:**
  ```java
  int num = Integer.parseInt("123");
  ```

### 2. Reversing a String
We use the `StringBuilder` class for efficient string manipulation:
```java
String reversed = new StringBuilder("hello world").reverse().toString();
```
**Output:**  
```
dlrow olleh
```

### 3. Static Constants and Methods in `java.lang.Math`
The `Math` class provides useful constants and static methods:
- `Math.PI` – constant for π  
- `Math.pow(a, b)` – raises a to the power of b  
- `Math.sqrt(x)` – square root of x  

Example:
```java
double area = Math.PI * Math.pow(5, 2);
```

### 4. Characters and the Character Class
The `Character` class provides methods for testing and converting characters:
```java
Character.isLetter('a'); // true
Character.toUpperCase('a'); // 'A'
```

### 5. Conversions Between Numbers and Strings
Java provides wrapper classes like `Integer`, `Double`, and `Float` for handling primitive conversions easily.

### 6. String Manipulation
`StringBuilder` and `StringBuffer` are mutable alternatives to `String` for performance efficiency in concatenation and reversal.

### 7. Autoboxing and Unboxing
Java automatically converts between primitive types and their wrapper classes:
```java
Integer boxed = 10; // Autoboxing
int unboxed = boxed; // Unboxing
```

---

## 🧮 Example Output
```
Number to String: 12345
String back to Number: 12345
Original String: hello world
Reversed String: dlrow olleh
Area of circle with radius 5: 78.53981633974483
'a' is a letter.
Uppercase: A
Autoboxed Integer: 12345
Unboxed int: 12345
```

---

## 🏁 Summary
This program illustrates:
- Efficient **string manipulation**
- **Conversions** between primitive types and wrapper classes
- Use of **Math** and **Character** utilities
- Concept of **autoboxing/unboxing**

**Author:** Ejiofor Joshua  
**Topic:** Java Number Conversion & String Manipulation
