public class Main {
    public static void main(String[]args){
        PaymentProcess pay = new PaymentProcess("Fida Ukwishaka", "School fees");

        CreditCard creditcard = new CreditCard(24554);
        pay.PaymentProcess(creditcard);
        System.out.println();

        Bitcoin bitcoin = new Bitcoin(45);
        pay.setNames("Remy Nteziryayo");
        pay.setPayingFor("Transport");
        pay.PaymentProcess(bitcoin);
        System.out.println();

        PayPal paypal = new PayPal(22);
        pay.setNames("Emelyne Ihumure");
        pay.setPayingFor("Lunch");
        pay.PaymentProcess(paypal);
    }
}
