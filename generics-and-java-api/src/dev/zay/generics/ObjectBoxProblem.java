package dev.zay.generics;

public class ObjectBoxProblem {

    static void main() {

        ObjectBox note = new ObjectBox("Happy Christams");

        ObjectBox parcel = new ObjectBox(new Product("Mouse", 1000));
        // Product product = (Product) note.getItem(); // compiles, them crashes
        Product product = (Product) parcel.getItem();

    }
}
