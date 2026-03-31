abstract class OrganizationComponent {
    protected String name;
    public OrganizationComponent(String name) { this.name = name; }
    public abstract void display(String indent);
    public abstract double getBudget();
    public abstract int getEmployeeCount();
    public abstract OrganizationComponent findEmployee(String name);
}