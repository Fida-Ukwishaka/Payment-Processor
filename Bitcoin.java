public class Bitcoin {

    private int id;

    public Bitcoin(int id){
        this.id = id;
    }

    public void setId(int id){
        this.id = id;
    }

    public int setId(){
        return id;
    }

    public void getMessage(){
        System.out.println("Thank you for chosing Bitcoin!");
        System.out.println("Transaction ID: "+id);
    }
    
}
