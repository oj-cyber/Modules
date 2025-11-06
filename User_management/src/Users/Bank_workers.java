package Users;

public class Bank_workers {
    private String name;
    private String Area_of_work;
    private String department;
    private int Salary;

    public Bank_workers(String name, String area_of_work, String department, int salary) {
        this.name = name;
        Area_of_work = area_of_work;
        this.department = department;
        this.Salary = salary;
    }


    public void Details() {
        System.out.println("Name:" + " " + name);
        System.out.println("Area_of_work:" + " " + Area_of_work);
        System.out.println("Department:" + " " + department);
        System.out.println("Salary:" + " " + "UGX" + Salary);
    }
}