//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employee employee1=new Employee(1,"Orxan",1000);
        Employee employee2=new Employee(2,"Emin",1000);
employee2.printInfo();
        employee2.increaseSalary(10);
        Company company=new Company();
        company.addEmployee(employee1);
        company.addEmployee(employee2);



        company.listEmployees();
    }
}