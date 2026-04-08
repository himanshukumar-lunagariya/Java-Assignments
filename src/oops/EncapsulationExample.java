/* Demonstrate encapsulation using private variables and getter/setter methods. */

package oops;

public class EncapsulationExample {
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    private String name;
    private double balance;

    public static void main(String[] args) {
        EncapsulationExample object = new EncapsulationExample();
        object.setName("Himanshu");
        object.setBalance(10000);

        System.out.println(object.name);
        System.out.println(object.balance);

    }
}
