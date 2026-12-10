package dao;

import model.Employee;
import java.sql.SQLException;
import java.util.List;

public interface Dao
{
    void addEmployee(Employee employee) throws SQLException;

    boolean updateEmployee(Employee employee) throws SQLException;

    boolean deleteEmployee(int id) throws SQLException;

    List<Employee> listEmployees() throws SQLException;
    
    boolean resetEmployees() throws SQLException;
    
    List<Employee>searchByName (String name) throws SQLException;
    
    int countEmployees() throws SQLException;
    
    List<Employee> greaterSalary( double salary) throws SQLException;
    
    List<Employee> searchById(int id) throws SQLException;
    
    List<Employee> searchByDepa(String department) throws SQLException;
    
    List<Employee> orderBySalary() throws SQLException;
    
    double average() throws SQLException; 
    
    
    boolean deleteByDp (String department) throws SQLException; 
    
    boolean raiseSalary(String department, int raise) throws SQLException;
    
    
            
    
 }
