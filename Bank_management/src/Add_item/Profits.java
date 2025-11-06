package Add_item;

public class Profits {
    private String source;
    private double Amount;

    public Profits(String source, double amount) {
        this.source = source;
        this.Amount = amount;
    }


    public void ShowInfo(){
        System.out.println("Source:"+" "+source);
        System.out.println("Amount:"+" "+"UGX"+Amount);
    }
}
