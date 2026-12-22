package com.example.demo.model;

public class Employee {
    private Integer id;
    private String firstName;
    private String lastName;
    //private String email;

    public Employee(){
        // Default Constructor
    }
    public Employee(Integer id, String firstName, String lastName){
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        //this.email = email;
    }
    public Integer getEmployeeID(){
        return id;
    }
    public void setEmployeeID(int id){
        this.id = id;
    }
    public String getFirstName(){
        return firstName;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }

    @Override
    public String toString(){
        return "Employee ID " + id + "First Name " + firstName +
        "Last Name " + lastName;
    }
    
}
