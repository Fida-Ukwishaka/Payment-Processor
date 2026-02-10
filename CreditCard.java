public class CreditCard {

    private int creditNo;

    
    public CreditCard(int creditNo) {
        this.creditNo = creditNo;
    }

    public void setCreditNo(int creditNo){
        this.creditNo = creditNo;
    }

    public int getCreditNo(){
        return creditNo;
    }

    public void getMessage(){
        System.out.println("Welcome to Credit Card transaction!");
        System.out.println("Transaction number: "+ creditNo);
    }

}
