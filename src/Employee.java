class Employee extends OrganizationComponent {
    private String position;
    private double salary;
    private boolean isContractor;

    public Employee(String name, String position, double salary, boolean isContractor) {
        super(name);
        this.position = position;
        this.salary = salary;
        this.isContractor = isContractor;
    }

    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public void display(String indent) {
        System.out.println(indent + "- " + name + " (" + position + "), Жалақы: " + salary);
    }

    @Override
    public double getBudget() { return isContractor ? 0 : salary; }

    @Override
    public int getEmployeeCount() { return 1; }

    @Override
    public OrganizationComponent findEmployee(String name) {
        return this.name.equalsIgnoreCase(name) ? this : null;
    }
}