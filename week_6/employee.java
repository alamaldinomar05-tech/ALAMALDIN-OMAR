class EmployeeRecord {

    protected String id;
    protected String name;

    public EmployeeRecord(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public void displayInfo() {
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
    }
}