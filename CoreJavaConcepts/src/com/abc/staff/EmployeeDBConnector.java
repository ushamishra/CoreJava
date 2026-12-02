package com.abc.staff;


public class EmployeeDBConnector {

    public static void main(String[] args) {

        boolean doYouStillNeedToEnterData = true;

        System.out.println("Welcome to Employee system to save data");
        System.out.println("Do you want to save emplyee data ? Pass  Y or N as second argument along with employee name");

        if(args[1] != null &&  args[1].equalsIgnoreCase("N"))
            doYouStillNeedToEnterData = false;

        System.out.println("Bye bye !");


         while(doYouStillNeedToEnterData){

            String name  = args[0];

             Employee emp = new Employee();

             emp.setName(name);
             emp.setAddress("address 1");
             emp.setAge(45.6f);
             emp.setDepartment("Research");
             emp.setSal(23000.89f);


             Employee emp1 = new Employee("Thomas",2345.65f,"ABC",32.2f,"ashgdgs dsahj");



             //save in the database

             System.out.println("Employee save in DB "+ emp.getName());

         }

    }
}
