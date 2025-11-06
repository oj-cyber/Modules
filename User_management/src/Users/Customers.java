package Users;

public class Customers {
private String name;
private String email;
private String tel;
private String Location;



    public Customers(String name, String email, String tel,String location) {
        this.name = name;
        this.email = email;
        this.tel = tel;
        this. Location=location;

    }
    public void DisplayInfo(){
        System.out.println("Name:"+" "+name);
        System.out.println("Email:"+" "+email);
        System.out.println("Tel:"+" "+tel);
        System.out.println("Location:"+" "+Location);
    }
}
