public class Employee {

    private String id;
    private String name;
    private int salary;

    public Employee(String id, String name, int salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public int getAnnualSalary() {
        return salary * 12;
    }

    public int raisedSalary(int percent) {
        double multiplier = percent / 100.0 + 1;

        int raisedSalary = (int) (salary * multiplier);

        this.salary = raisedSalary;

        return raisedSalary;
    }

    @Override
    public String toString() {
        return "======== " + this.name + " (Employee #" + this.id + ") ========\n" +
                "Salary: " + this.salary + " SAR\n" +
                "Annual salary: " + this.getAnnualSalary() + " SAR\n" +
                "================================================";
    }
}