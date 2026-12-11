package org.example.Member;

public class Teacher extends Member{
    private String Department;
   public Teacher(String Department,int MembershipID, String name,
            String typeName){
        super(MembershipID,name,typeName,5);
        if(!Department.isBlank()){
            this.Department=Department;
        }

    }

    public String getDepartment() {
        return Department;
    }

    @Override
    public String getExtraDetail(){
        return "grade:"+this.Department;
    }

}
