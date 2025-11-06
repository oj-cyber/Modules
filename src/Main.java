import Add_item.*;
import Users.*;
public class Main {
    public static void main(String[] args) {
        System.out.println("====liabilities====");
        new liabilities("Accounts Payable",200000).ShowInfo();
        System.out.println();
        System.out.println("====Profits=====");
       new Profits("cash inflows",47897).ShowInfo();
        System.out.println();
        System.out.println("===Customers====");
        new Customers("Kalamazi Nicholas","Nicholax0025@gmail.com","0787853709","Kasanga").DisplayInfo();
        System.out.println();
        System.out.println("===Bank_workers====");
        new Bank_workers("Nalwanga Scovia","cashier","Accounts",500000).Details();
    }
}
