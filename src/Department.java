import java.util.*;

class Department extends OrganizationComponent {
    private List<OrganizationComponent> components = new ArrayList<>();

    public Department(String name) { super(name); }

    public void add(OrganizationComponent component) { components.add(component); }

    @Override
    public void display(String indent) {
        System.out.println(indent + "[Бөлім: " + name + "]");
        for (OrganizationComponent c : components) {
            c.display(indent + "  ");
        }
    }

    @Override
    public double getBudget() {
        double total = 0;
        for (OrganizationComponent c : components) total += c.getBudget();
        return total;
    }

    @Override
    public int getEmployeeCount() {
        int count = 0;
        for (OrganizationComponent c : components) count += c.getEmployeeCount();
        return count;
    }

    @Override
    public OrganizationComponent findEmployee(String name) {
        for (OrganizationComponent c : components) {
            OrganizationComponent found = c.findEmployee(name);
            if (found != null) return found;
        }
        return null;
    }
}