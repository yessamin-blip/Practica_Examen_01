package dao;

import model.Employee;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DaoImplJDBC implements Dao
{
    private static final String CONNECTION_DATA = "jdbc:mysql://localhost:3306/";
    private static final String DATABASE = "MP0485_employee";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private boolean initialized;

    private Connection connect() throws SQLException
    {
        if (!initialized)
        {
            try (Connection server = DriverManager.getConnection(CONNECTION_DATA, USER, PASSWORD);
                    Statement stmt = server.createStatement())
            {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + DATABASE);
            }
            try (Connection database = DriverManager.getConnection(CONNECTION_DATA + DATABASE, USER, PASSWORD);
                    Statement stmt = database.createStatement())
            {
                stmt.executeUpdate("CREATE TABLE IF NOT EXISTS employees ("
                        + "id INT PRIMARY KEY AUTO_INCREMENT, "
                        + "name VARCHAR(50), "
                        + "age INT, "
                        + "email VARCHAR(100),"
                        + "phone VARCHAR(50),"
                        + "department VARCHAR(50), "
                        + "salary DOUBLE)");
            }
            initialized = true;
        }
        return DriverManager.getConnection(CONNECTION_DATA + DATABASE, USER, PASSWORD);
    }

    @Override
    public void addEmployee(Employee employee) throws SQLException
    {
        String query = "INSERT INTO employees (name, age, email, phone, department, salary) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            assignData(ps, employee);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean updateEmployee(Employee employee) throws SQLException
    {
        String query = "UPDATE employees SET name=?, age=?, email=?, phone=?, department=?, salary=? WHERE id=?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            assignData(ps, employee);
            ps.setInt(7, employee.getId());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteEmployee(int id) throws SQLException
    {
        String query = "DELETE FROM employees WHERE id=?";
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query))
        {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Employee> listEmployees() throws SQLException
    {
        List<Employee> employees = new ArrayList<>();
        try (Connection con = connect();
                PreparedStatement ps = con.prepareStatement("SELECT id, name, email, phone,  age, department, salary FROM employees");
                ResultSet rs = ps.executeQuery())
        {
            while (rs.next())
            {
                employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"),rs.getString("department"), rs.getDouble("salary")));
            }
        }
        return employees;
    }
    
    @Override
    public boolean resetEmployees() throws SQLException{
        
        String query = "DELETE FROM employees";
        
        try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
            
            return ps.executeUpdate()> 0;
            
        }
    }
    
    @Override 
    public List<Employee> searchByName (String name) throws SQLException{
     
    List<Employee> employees = new ArrayList<>();
    
    String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE name = ?";
    
    try (Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
        
        ps.setString(1, name);
        ResultSet rs = ps.executeQuery();
        
        while(rs.next()){
            
            employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));
            }
        }
    
    return employees;
    
    }
    
    public int countEmployees() throws SQLException{
        
        String query = "SELECT COUNT(*) FROM employees";
        
        try(Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
            
            ResultSet rs = ps.executeQuery();
            
            if(rs.next()){
                return rs.getInt(1); 
            }
            
            return 0;
        }
       
    }
    
    public List<Employee> greaterSalary(double salary) throws SQLException{
        
          List<Employee> employees = new ArrayList<>();
        
         String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE salary > ?";
        
         try( Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
             
            ps.setDouble(1, salary);
            
            ResultSet rs = ps.executeQuery();
            
            
            while(rs.next()){
                
                 employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));
            }
            
         }          
             
        return employees;
        
    }
    
    public List<Employee> searchById(int id) throws SQLException{
        
        List <Employee> employees = new ArrayList<>();
        
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE id = ?";
        
        try(Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
            
            ps.setInt(1, id);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                     employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));
            }
            
            
        }
        
        return employees;
    }
            
    public List<Employee> searchByDepa (String department) throws SQLException{
        
        List<Employee> employees = new ArrayList<>();
        
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees WHERE department = ?";
        
        try(Connection con = connect(); PreparedStatement ps= con.prepareCall(query)){
            
            ps.setString(1, department);
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                employees.add(new Employee(rs.getInt("id"), rs.getString("name"),
                        rs.getInt("age"), rs.getString("email"), rs.getString("phone"), rs.getString("department"), rs.getDouble("salary")));
            }
        }
        
        return employees; 
    }
    
    public List<Employee> orderBySalary() throws SQLException{
        
        List<Employee> employees = new ArrayList<>();
        
        String query = "SELECT id, name, age, email, phone, department, salary FROM employees ORDER BY salary DESC";
        
        try (Connection con = connect(); PreparedStatement ps= con.prepareStatement(query)){
            
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                
                employees.add(new Employee(rs.getInt("id"), rs.getString("name"), rs.getInt("age"), rs.getString("email"),
                rs.getString("phone"),rs.getString("department"),rs.getDouble("salary")));
            }
            
        }
        
        return employees;
    }
    
    public double average() throws SQLException{
        
        String query = "SELECT AVG(salary) FROM employees";
        
        try(Connection con = connect(); PreparedStatement ps= con.prepareStatement(query)){
            
            ResultSet rs = ps.executeQuery();
            
             if(rs.next()){
                 return rs.getDouble(1);
             }
        }
        
        return 0;
    }
    
    public boolean deleteByDp (String department) throws SQLException{
        
        String query = "DELETE FROM employees WHERE department = ?";
        
        try(Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
            
            
            ps.setString(1, department);
            return ps.executeUpdate() > 0;
            

            
        }
    }
    
    public boolean raiseSalary(String department, int raise) throws SQLException{
        
        String query = "UPDATE employees SET salary = salary + (salary * ? / 100) WHERE department = ?";
        
        try(Connection con = connect(); PreparedStatement ps = con.prepareStatement(query)){
            
            ps.setInt(1, raise);
            
            ps.setString(2, department);
            
            return ps.executeUpdate() > 0;
            
        }
        
        
    }


    private void assignData(PreparedStatement ps, Employee employee) throws SQLException
    {
        ps.setString(1, employee.getName());
        ps.setInt(2, employee.getAge());
        ps.setString(3, employee.getEmail());
        ps.setString(4, employee.getPhone());
        ps.setString(5, employee.getDepartment());
        ps.setDouble(6, employee.getSalary());
    }

  
}
