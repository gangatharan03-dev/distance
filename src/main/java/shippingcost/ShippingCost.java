package shippingcost;

import java.util.Scanner;

public class ShippingCost {

    public static void main(String[] args) {

        int first100kmRate = 5;
        int next200kmRate = 4;
        int above300kmRate = 3;

        int userkm;
        int cost = 0;

        Scanner s = new Scanner(System.in);

        System.out.println("Enter your Km distance:");
        userkm = s.nextInt();

        if (userkm <= 100) {

            cost = userkm * first100kmRate;

        } else if (userkm <= 300) {

            cost = (100 * first100kmRate)
                    + ((userkm - 100) * next200kmRate);

        } else {

            cost = (100 * first100kmRate)
                    + (200 * next200kmRate)
                    + ((userkm - 300) * above300kmRate);
        }

        System.out.println("Total Shipping Cost = ₹" + cost);

        s.close();
    }
}