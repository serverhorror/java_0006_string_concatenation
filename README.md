# Assignment 06: String Concatenation

## Goal

* In Java 1, you made a class with fields, a constructor, getters, and setters.
* In Java 2, you used more than one constructor.
* In Java 3, you used setters in constructors.
* In Java 4, you made a class with rules and methods.
* In Java 5, you used objects together.

In this assignment, you will join `String` values and field values.
You will use a `toString()` method to format an address.

---

## Run the Tests

The project has tests for `Address`.
Complete the constructor, getters, and `toString()` before you run the tests.

On Windows, run:

```powershell
.\gradlew.bat test
```

On macOS or Linux, run:

```shell
./gradlew test
```

Gradle puts the test report in `build/reports/tests/test/index.html`.

---

## Part 1: Understand String Concatenation

Java joins text with the `+` operator.
For example:

```java
String firstName = "Ada";
String lastName = "Lovelace";
String fullName = firstName + " " + lastName;
```

The value of `fullName` is `"Ada Lovelace"`.

You can join a `String` with a number or another field.
Java converts the value to text.

```java
int number = 42;
String message = "Number " + number;
```

The value of `message` is `"Number 42"`.

You can add text in several steps:

```java
String text = "Address:";
text += " Main Street";
text += " 42";
text += " 12345 Berlin";
```

The `+=` operator adds text to the existing `text` value.
Use a space before or after text when you need separation.

---

## Part 2: Try the Address Class Before `toString()`

Create a BlueJ project named `Assignment_06`.
Create a class named `Address`.

Add these private fields:

* `street`: `String`
* `houseNumber`: `String`
* `postalCode`: `String`
* `city`: `String`
* `country`: `String`

Add a constructor with five parameters:

```java
public Address(String street, String houseNumber, String postalCode,
               String city, String country)
```

Set each field in the constructor.

Add getters for all five fields:

```java
public String getStreet()
public String getHouseNumber()
public String getPostalCode()
public String getCity()
public String getCountry()
```

Do not add `toString()` yet.

Create an address object in BlueJ:

```java
Address address = new Address(
    "Main Street",
    "42",
    "12345",
    "Berlin",
    "Germany"
);

System.out.println(address);
```

The output is similar to:

```text
Address@15db9742
```

The exact text after `@` can change.
This text is not useful to the pupil.
Java prints the class name and a default object identifier when `toString()` is
not implemented.

---

## Part 3: Add `toString()`

Add this public method to `Address`:

```java
public String toString()
```

The method must return one formatted address.
Use `String` concatenation to join the fields.
Use a newline character to separate the address lines.

The method must produce this format:

```text
Address:
Main Street 42
12345 Berlin
Germany
```

Use `\n` for a newline character.
For example:

```java
String text = "Address:\n";
text += this.street + " " + this.houseNumber + "\n";
```

Complete the remaining lines with `toString()`.

Create the same address object again.
Call `System.out.println(address)`.

Java calls `address.toString()` automatically.
The address now has readable output.

---

## Part 4: Test the Difference

Complete these tests:

1. Create an `Address` object without `toString()`.
2. Print the object.
3. Record the result.
4. Add `toString()`.
5. Create the object again.
6. Print the object.
7. Compare the two results.

Use at least three address values.
For each address:

* Check the street and house number.
* Check the postal code and city.
* Check the country.
* Check all newline positions.

Example test values:

```text
Main Street 42
12345 Berlin Germany

Oak Avenue 7A
54321 Hamburg Germany

High Street 12
E1 6AN London United Kingdom
```

The output must show the values in this order:

1. `Address:`
2. Street and house number
3. Postal code and city
4. Country

---

## Part 5: Reference Solution

Try to make the class first.
Open the example only when you need help.

<!-- markdownlint-disable MD033 -->
<details>
<summary>Show the complete Address class</summary>

```java
public class Address {
    private String street;
    private String houseNumber;
    private String postalCode;
    private String city;
    private String country;

    public Address(String street, String houseNumber, String postalCode,
                   String city, String country) {
        this.street = street;
        this.houseNumber = houseNumber;
        this.postalCode = postalCode;
        this.city = city;
        this.country = country;
    }

    public String getStreet() {
        return this.street;
    }

    public String getHouseNumber() {
        return this.houseNumber;
    }

    public String getPostalCode() {
        return this.postalCode;
    }

    public String getCity() {
        return this.city;
    }

    public String getCountry() {
        return this.country;
    }

    public String toString() {
        String text = "Address:\n";
        text += this.street + " " + this.houseNumber + "\n";
        text += this.postalCode + " " + this.city + "\n";
        text += this.country;
        return text;
    }

    public static void main(String[] args) {
        Address address = new Address(
            "Main Street",
            "42",
            "12345",
            "Berlin",
            "Germany"
        );

        System.out.println(address);
    }
}
```

</details>
<!-- markdownlint-enable MD033 -->