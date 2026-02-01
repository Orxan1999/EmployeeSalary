public class Company {

    private Employee[] employees;
    static int totalEmployees = 20;
    int count;

    public Company() {

        employees = new Employee[totalEmployees];
    }

    public void addEmployee(Employee employee) {

        if (count == totalEmployees) {
            System.out.println("No available place for new employee");
            return;
        }
        employees[count++] = employee;
        System.out.println("New employee added");
    }


    public void listEmployees() {
        if (count == 0) {
            System.out.println("No any employee for this company");
            return;
        }
        StringBuilder listEmployees=new StringBuilder();

        for (int i = 0; i < count; i++) {
            listEmployees.append(employees[i].getInfo());

        }

        System.out.println(listEmployees);


    }


}
