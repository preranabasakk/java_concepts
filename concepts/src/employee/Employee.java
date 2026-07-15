package employee;

abstract class Employee {
    String name;
    int salary ;

    Employee(String name,int salary){
        this.name=name;
        this.salary=salary;
    }
    public void displayInfo(){
        System.out.println("Name is "+name);
        System.out.println("Salary is "+salary);
    }
    abstract double calculateBonus();
}
