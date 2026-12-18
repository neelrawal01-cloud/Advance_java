package com.rays.modules.DigitialLocker.preparedstatement;

public class UserBean {

	private int id;
	private String lockerCode;
    private String branchName;
    public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getLockerCode() {
		return lockerCode;
	}
	public void setLockerCode(String lockerCode) {
		this.lockerCode = lockerCode;
	}
	public String getBranchName() {
		return branchName;
	}
	public void setBranchName(String branchName) {
		this.branchName = branchName;
	}
	public String getLockerStatus() {
		return lockerStatus;
	}
	public void setLockerStatus(String lockerStatus) {
		this.lockerStatus = lockerStatus;
	}
	public String getLockerSize() {
		return LockerSize;
	}
	public void setLockerSize(String lockerSize) {
		LockerSize = lockerSize;
	}
	public double getMonthlyRent() {
		return monthlyRent;
	}
	public void setMonthlyRent(double monthlyRent) {
		this.monthlyRent = monthlyRent;
	}
	private String  lockerStatus;
    private String LockerSize;
    private double monthlyRent;
    

}
