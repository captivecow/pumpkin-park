package io.github.captivecow.pumpkinpark;

public class PumpkinPark {
    public String getGreeting() {
        return "Hello World!";
    }

    public static void main(String[] args) {
        System.out.println(new PumpkinPark().getGreeting());
    }
}
