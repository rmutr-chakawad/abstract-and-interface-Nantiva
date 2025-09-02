public class TestEmployee {
    public static void main(String[] args) {
        Employee e1 = new FullTimeEmployee("lisa", 600000);
        Employee e2 = new ContractEmployee("Midnight", 200, 800);

        e1.showSalary();
        e2.showSalary();

        double totalSalary = e1.calculateSalary() + e2.calculateSalary();
        System.out.println("Total Salary of Employee : " +totalSalary);
    }
}
