package org.nltechtrainings.enums;

public enum Laptop {
    Mackbook(2000), XPS(2200), Surface, ThinkPad(1800);

    private int price;

    private Laptop()
    {
        price=500;
    }

    private Laptop(int price)
    {
        this.price=price;
    }

    public int getPrice()
    {
        return price;
    }
    public void setPrice(int price)
    {
        this.price=price;
        System.out.println("in Laptop" + this.name());
    }

}
