package Users;

public class Customers {
private String name;
private String email;
private String tel;



    public Customers(String name, String email, String tel) {
        this.name = name;
        this.email = email;
        this.tel = tel;

    }
    public void DisplayInfo(){
        System.out.println("Name:"+" "+name);
        System.out.println("Email:"+" "+email);
        System.out.println("Tel:"+" "+tel);
    }
}
