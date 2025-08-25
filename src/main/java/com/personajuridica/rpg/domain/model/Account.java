package com.personajuridica.rpg.domain.model;

public class Account {
    private String userId;
    private String program;
    private String timeDate;
    private String screenCode;
    private String operationCode;
    private String revaluationFlag;
    private String accountNumber;

    // Constructor vacío
    public Account() {}

    // Constructor con todos los parámetros
    public Account(String userId, String program, String timeDate, String screenCode, 
                   String operationCode, String revaluationFlag, String accountNumber) {
        this.userId = userId;
        this.program = program;
        this.timeDate = timeDate;
        this.screenCode = screenCode;
        this.operationCode = operationCode;
        this.revaluationFlag = revaluationFlag;
        this.accountNumber = accountNumber;
    }

    // Getters and setters
    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public String getTimeDate() {
        return timeDate;
    }

    public void setTimeDate(String timeDate) {
        this.timeDate = timeDate;
    }

    public String getScreenCode() {
        return screenCode;
    }

    public void setScreenCode(String screenCode) {
        this.screenCode = screenCode;
    }

    public String getOperationCode() {
        return operationCode;
    }

    public void setOperationCode(String operationCode) {
        this.operationCode = operationCode;
    }

    public String getRevaluationFlag() {
        return revaluationFlag;
    }

    public void setRevaluationFlag(String revaluationFlag) {
        this.revaluationFlag = revaluationFlag;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    @Override
    public String toString() {
        return "Account{" +
                "userId='" + userId + '\'' +
                ", program='" + program + '\'' +
                ", timeDate='" + timeDate + '\'' +
                ", screenCode='" + screenCode + '\'' +
                ", operationCode='" + operationCode + '\'' +
                ", revaluationFlag='" + revaluationFlag + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                '}';
    }
}
