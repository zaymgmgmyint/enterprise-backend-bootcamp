package dev.zay.record.after;

public record Person(String name, String address) {
    /*
    1. private, final field for each piece of data
    2. getter for each fields
    3. public constructor with each fields
    4. equals method return for objects of the all fields match
    5. hashCode method return for same values when all fields match
    6. toString method includes for the all field names
     */
}
