//ACCOUNTING CLASS

package posttest2;

public class Accounting extends Employee implements Payable {
    private String SPECIAL_ID = "A001";
    private double baseSalaryStaff = 5000.0;
    private double baseSalaryManager = 7000.0;

    public Accounting(String id, String name, String gender, int age) {
        super(id, name, gender, age, "Accounting");
    }

    public String getAccountingInfo() {
        if (this.getId().equals(SPECIAL_ID)) {
            return "Can calculate salaries for Staff & Manager | Special Accounting";
        } else {
            return "Can calculate salaries for Staff & Manager | Tried by non-special Accounting";
        }
    }

    @Override
    public String getEmployeeInfo() {
        return super.getEmployeeInfo() + " | " + getAccountingInfo();
    }

    private double coreSalary(Employee e) {
        if (!this.getId().equals(SPECIAL_ID)) {
            System.out.println("You do not have access to calculate salary!");
            return 0.0;
        }

        if (e.getRole().equals("Staff")) {
            return baseSalaryStaff;
        } else if (e.getRole().equals("Manager")) {
            return baseSalaryManager;
        }
        return 0.0;
    }

    @Override
    public double calculateSalary(Employee e) {
        return coreSalary(e);
    }

    @Override
    public double calculateSalary(Employee e, double bonusFactor) {
        double base = coreSalary(e);
        if (base == 0.0) return 0.0;
        return base + (base * bonusFactor);
    }
}