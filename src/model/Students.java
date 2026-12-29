package model;
public class Students extends universitymember {
    private String rollNumber;
    private String departmentName;
    private int semesterNumber;
    public Students(int memberId,String fullName,String emailAddress,String rollNumber,String departmentName,int semesterNumber) {
        super(memberId,fullName,emailAddress);
        this.rollNumber=rollNumber;
        this.departmentName=departmentName;
        this.semesterNumber=semesterNumber;
    }
    public String getRollNumber() {
        return rollNumber;
    }
    public String getDepartmentName() {
        return departmentName;
    }
    public int getSemesterNumber() {
        return semesterNumber;
    }
    public void setRollNumber(String rollNumber) {
        if(rollNumber!=null&&!rollNumber.isEmpty()) {
            this.rollNumber=rollNumber;
        }
    }
    public void setDepartmentName(String departmentName) {
        if(departmentName!=null&&!departmentName.isEmpty()) {
            this.departmentName=departmentName;
        }
    }
    public void setSemesterNumber(int semesterNumber) {
        if(semesterNumber>0) {
            this.semesterNumber=semesterNumber;
        }
    }
    @Override
    public String getRoleDetails() {
        return "Student: "+getFullName()+" | Roll Number: "+rollNumber;
    }
}