package Add_item;

public class liabilities {
    private String Particular;

        private double Amount;

    public liabilities(String particular,  double amount) {
        this.Particular= particular;

        this.Amount = amount;
    }

    public void ShowInfo(){
        System.out.println("Particular:"+" "+Particular);

        System.out.println("Amount:"+" "+"UGX"+Amount);
    }

}
