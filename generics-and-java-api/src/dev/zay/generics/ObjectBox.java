package dev.zay.generics;

public class ObjectBox {

    private final Object item; // Object: anything fits

    ObjectBox(Object item) {
        this.item = item;
    }

    public Object getItem() {
        return item;
    }
}
