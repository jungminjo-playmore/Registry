package com.kenter7317.domain;

import java.util.List;
import java.util.Map;

public class Company {
    private String name;
    private List<User> employees;
    private Map<String, User> userMap;
    private Map<String, List<User>> departments;
    private Map<String, Map<String, List<User>>> nestedDepartments;
    private User[] employeeArray;

    public Company() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<User> getEmployees() { return employees; }
    public void setEmployees(List<User> employees) { this.employees = employees; }

    public Map<String, User> getUserMap() { return userMap; }
    public void setUserMap(Map<String, User> userMap) { this.userMap = userMap; }

    public Map<String, List<User>> getDepartments() { return departments; }
    public void setDepartments(Map<String, List<User>> departments) { this.departments = departments; }

    public Map<String, Map<String, List<User>>> getNestedDepartments() { return nestedDepartments; }
    public void setNestedDepartments(Map<String, Map<String, List<User>>> nestedDepartments) { 
        this.nestedDepartments = nestedDepartments; 
    }

    public User[] getEmployeeArray() { return employeeArray; }
    public void setEmployeeArray(User[] employeeArray) { this.employeeArray = employeeArray; }

    @Override
    public String toString() {
        return "Company{name='" + name + "', employees=" + employees + 
               ", userMap=" + userMap + ", departments=" + departments + 
               ", nestedDepartments=" + nestedDepartments + "}";
    }
}
