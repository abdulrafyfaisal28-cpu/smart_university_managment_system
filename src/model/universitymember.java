package model;// package

public class universitymember {
    private int memberId;
    private String fullName;
    private String emailAddress;
    public universitymember(int memberId,String fullName,String emailAddress) {
        this.memberId=memberId;
        this.fullName=fullName;
        this.emailAddress=emailAddress;
    }
    public int getMemberId() {
        return memberId;
    }
    public String getFullName() {
        return fullName;
    }
    public String getEmailAddress() {
        return emailAddress;
    }
    public void setFullName(String fullName) {
        if(fullName!=null&&!fullName.isEmpty()) {
            this.fullName=fullName;
        }
    }
    public void setEmailAddress(String emailAddress) {
        if(emailAddress!=null&&!emailAddress.isEmpty()) {
            this.emailAddress=emailAddress;
        }
    }
    public String getRoleDetails() {
        return "University Member";
    }
}