package com.abc.staff;

public class BankAccount {

    private String bankAccountNumber;
    private int atmPinCode;
    private String nameofAccountHolder;
    private String addressOfAccountHolder;
    private int ageOfAccountHolder;
    private float balance;
    private String loginUser;
    private String pwd;

    public BankAccount(String bankAccountNumber, int atmPinCode, String nameofAccountHolder, String addressOfAccountHolder, int ageOfAccountHolder, float balance, String loginUser, String pwd) {
        this.bankAccountNumber = bankAccountNumber;
        this.atmPinCode = atmPinCode;
        this.nameofAccountHolder = nameofAccountHolder;
        this.addressOfAccountHolder = addressOfAccountHolder;
        this.ageOfAccountHolder = ageOfAccountHolder;
        this.balance = balance;
        this.loginUser = loginUser;
        this.pwd = pwd;
    }

    public float withDrawMoney(String userName, String password, int digitCode, float amount ) {

        if(this.loginUser.equals(userName) && this.pwd.equals(password) && atmPinCode == digitCode) {

            if ( balance >= amount){

                this.balance = this.balance-amount;
                return amount;

            }
            else {
                return 0.0f;
            }

        } else {
            return 0.0f;
        }

    }






}
