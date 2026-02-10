public class PaymentProcess {

    private String names;
    private String payingFor;

    public PaymentProcess(String names, String payingFor){
        this.names = names;
        this.payingFor = payingFor;
    }

    public void PaymentProcess(CreditCard credit){
        credit.getMessage();
        System.out.println(displayInfo());
    }
    public void PaymentProcess(Bitcoin bitcoin){
        bitcoin.getMessage();
        System.out.println(displayInfo());
    }
    public void PaymentProcess(PayPal paypal){
        paypal.getMessage();
        System.out.println(displayInfo());
    }


    public void setNames ( String names){
        this.names = names;
    }
    public void setPayingFor( String payingFor){
        this.payingFor = payingFor;
    }

    public String getNames(){
        return names;
    }
    public String getPayingFor(){
        return payingFor;
    }

    public String displayInfo(){
        return names + " paid for " + payingFor;
    }
    
}
