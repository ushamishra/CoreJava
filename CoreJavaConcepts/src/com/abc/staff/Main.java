package com.abc.staff;

public class Main {


    public static void main(String[] args) {

        Employee.companyName = "ABC";

        Employee emp1 = new Employee("Prasuna",27.0f,"ashch dshj");

        emp1.setSal(2000.0f);

        Employee.assignDepartment(90,emp1);


        Employee emp2 = new Employee("Thomas",29.0f,"dshggdsh siioo");

        Employee.assignDepartment(97,emp2);

        emp2.setSal(2000.0f);


        System.out.println(emp1.getSal());

        System.out.println(emp2.getSal());

        BoardMember member1 = new BoardMember("Ashok",30.0f,"sjdj lkklk",10000000,"Marketing Director","Insurence of 20 billion$");


        member1.setSal(2000.0f);

        System.out.println("member1 sal = "+member1.getSal());

        A o = new A();
        o.m1();
        o.m1(4);
        o.m1(2,4.0f);
        o.m1(2,7.0f,3);

        BankAccount bankAccount1 = new BankAccount("123",8888,"Thomas","hhghh",28,80000.0f,"abc","xyz");
        float f = bankAccount1.withDrawMoney("abc","xyz",8888,1000000);

        System.out.println(f);

    }

}
