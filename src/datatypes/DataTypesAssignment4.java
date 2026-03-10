/* Write a Java program that stores the price of a product (float) and
quantity (int) and calculates the total cost.
 */

package datatypes;

public class DataTypesAssignment4 {

    private float productPrice = 65.99f;
    private int productQuantity = 10;
    private float productTotalCost = productPrice * productQuantity;

    public static void main(String[] args) {
        DataTypesAssignment4 data = new DataTypesAssignment4();

        System.out.println("Total cost of product is: " + data.productTotalCost);
    }
}
