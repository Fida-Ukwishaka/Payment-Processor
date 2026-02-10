public class PayPal {

    private int id;
    
    public PayPal(int id){
        this.id = id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int getId(){
        return id;
    }

    public void getMessage(){
        System.out.println("This is PayPal, Happy to have you!");
    }
    
        
}
