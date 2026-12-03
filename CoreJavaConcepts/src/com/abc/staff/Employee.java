package com.abc.staff;

public class Employee {


    private String name;

    protected float sal;

    private String department;

    private float age;

    private String address;

    public static String companyName = "ABC";





    public Employee(){

    }
    public Employee(String name, float age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }


    public Employee(String name, float sal, String department, float age, String address) {
        this.name = name;
        this.sal = sal;
        this.department = department;
        this.age = age;
        this.address = address;
    }







    public String getName() {
        return name;
    }

    public void setName(String name) {

        this.name = name;
    }

    public float getSal() {
        return sal;
    }

    public void setSal(float sal) {
        this.sal = sal;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public float getAge() {
        return age;
    }

    public void setAge(float age) {
        this.age = age;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    public String getCompanyName() {
        return Employee.companyName;
    }

    public static void assignDepartment(int examScore, Employee obj){

        if(examScore > 90 && examScore <= 100){
            obj.department = "Reeasearch & development";
        } else if(examScore > 80 && examScore<= 90) {
            obj.department = "Admin";
        } else {
            obj.department = "Floor Worker";
            }
        }


    }



