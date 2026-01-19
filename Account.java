package com.BankApplication.exponenet.models;

/**
 * @author Kartik Ingle
 */
public class Account {

    private long accountNumber;   
    private String accountName;
    private String aadharCard;
    private String panCard;
    private long contact;
    private String emailId;
    private double accountBalance;

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAadharCard() {
        return aadharCard;
    }

    public void setAadharCard(String aadharCard) {
        this.aadharCard = aadharCard;
    }

    public String getPanCard() {
        return panCard;
    }

    public void setPanCard(String panCard) {
        this.panCard = panCard;
    }

    public long getContact() {
        return contact;
    }

    public void setContact(long contact) {
        this.contact = contact;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double accountBalance) {
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return "\nAccount Number : " + accountNumber +
               "\nAccount Name   : " + accountName +
               "\nAadhar Card    : " + aadharCard +
               "\nPan Card       : " + panCard +
               "\nContact        : " + contact +
               "\nEmail ID       : " + emailId +
               "\nBalance        : ₹" + accountBalance;
    }
}
