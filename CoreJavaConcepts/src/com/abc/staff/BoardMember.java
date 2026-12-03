package com.abc.staff;

public class BoardMember extends Employee {

    int noOfShares;
    String coreResponsiblity ;
    String extraBenefits;

    public BoardMember(){

    }

    public BoardMember(String name, float age, String address, int noOfShares, String coreResponsiblity, String extraBenefits) {
        super(name, age, address);
        this.noOfShares = noOfShares;
        this.coreResponsiblity = coreResponsiblity;
        this.extraBenefits = extraBenefits;
    }

    public int getNoOfShares() {
        return noOfShares;
    }

    public void setNoOfShares(int noOfShares) {
        this.noOfShares = noOfShares;
    }

    public String getCoreResponsiblity() {
        return coreResponsiblity;
    }

    public void setCoreResponsiblity(String coreResponsiblity) {
        this.coreResponsiblity = coreResponsiblity;
    }

    public String getExtraBenefits() {
        return extraBenefits;
    }

    public void setExtraBenefits(String extraBenefits) {
        this.extraBenefits = extraBenefits;
    }


    public void setSal(float salary) {

      this.sal = salary+1000000;


    }





}
