class ContractEmployee extends Employee {

    private int hourworked;
    private double hourlyRate;

    ContractEmployee(String name, int hourworked, double hourlyRate){
        super(name, 0); // Salary ยังไม่ต้องใส่จึงมีค่าเป็น 0
        this.hourworked = hourworked;
        this.hourlyRate = hourlyRate;
    }

    @Override
    double calculateSalary() {
        return hourworked * hourlyRate; // ชั่วโมงการทำงาน * ค่าแรงต่อชั่วโมง
    }
}
