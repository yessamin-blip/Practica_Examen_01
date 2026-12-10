package controller;

import dao.Dao;
import model.Employee;
import java.sql.SQLException;
import java.util.List;

public class Controller
{
    private final Dao dao;

    public Controller(Dao dao)
    {
        this.dao = dao;
    }

    public void addEmployee(Employee employee) throws SQLException
    {
        
        
        dao.addEmployee(employee);
    }

    public boolean updateEmployee(Employee employee) throws SQLException
    {
        return dao.updateEmployee(employee);
    }

    public boolean deleteEmployee(int id) throws SQLException
    {
        return dao.deleteEmployee(id);
    }

    public List<Employee> listEmployees() throws SQLException
    {
        return dao.listEmployees();
    }
    
    public boolean resetEmployees() throws SQLException{
        
        return dao.resetEmployees();
    }
    
    public List<Employee> searchByName(String name) throws SQLException{
        
        return dao.searchByName(name);
 
        
    }
    
    public int countEmployees() throws SQLException{
        
        return dao.countEmployees();
    }
    
    public List<Employee> greaterSalary (double salary) throws SQLException{
        
        return dao.greaterSalary(salary);
    }
    
    public List<Employee> searchById (int id) throws SQLException{
        
        return dao.searchById(id);
    }
    
    public List<Employee> searchByDepa(String deparment) throws SQLException{
        
        return dao.searchByDepa(deparment);
    }
    
    public List<Employee> orderBySalary() throws SQLException{
        
        return dao.orderBySalary();
        
    }
    
    public double average() throws SQLException{
        
        return dao.average();
    }
    
    public boolean deleteByDp(String department) throws SQLException{
    
    return dao.deleteByDp(department);
}
    
    public boolean raiseSalary (String department, int raise) throws  SQLException{
        
        return dao.raiseSalary(department, raise);
        
    }
    
    public void exit()
    {
        System.exit(0);
    }
}