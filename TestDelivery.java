public class TestDelivery {

    public static void main(String[] args) {
        double weight = 10; // น้ำหรัก 10 กิโลกรัม

        Deliverable express = new ExpressDelivery("Express Service");
        Deliverable economy = new EconomyDelivery("Economy Service");

        double expressCost = express.calculateShippingCost(weight);
        double economyCost = economy.calculateShippingCost(weight);

        System.out.println("Express Delivery (" + ((ExpressDelivery)express).getServiceType() + ") : " + expressCost);
        System.out.println("Economy Delivery (" + ((EconomyDelivery)economy).getServiceType() + ") : " + economyCost);

        if (expressCost < economyCost){
            System.out.println("เลือก Express ถูกกว่า");
        } else if (expressCost > economyCost) {
            System.out.println("เลือก Economy ถูกกว่า");
        } else {
            System.out.println("ค่าขนส่งเท่ากัน");
        }
    }
}
