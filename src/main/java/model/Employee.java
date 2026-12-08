package model;

public class Employee extends Person
{
    private String department;
    private double salary;

    public Employee(int id, String name, int age, String email, String phone, String department, double salary)
    {
        super(id, name, age, email, phone);
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment()
    {
        return department;
    }

    public void setDepartment(String department)
    {
        this.department = department;
    }

    public double getSalary()
    {
        return salary;
    }

    public void setSalary(double salary)
    {
        this.salary = salary;
    }

    @Override
    public String toString()
    {
        return "Employee{" + "id=" + getId() + ", name=" + getName() + ", age=" + getAge() +", email= "+ getEmail() + ", department=" + department + ", salary=" + salary + '}';
    }
}
