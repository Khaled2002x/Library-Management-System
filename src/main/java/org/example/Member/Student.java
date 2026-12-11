package org.example.Member;

public class Student extends Member{
    private double grade;
     public Student(double grade,int MembershipID, String name,
              String typeName){
          super(MembershipID,name,typeName,3);
          if(grade>0&&grade<13){
              this.grade=grade;
          }

      }
    @Override
  public String getExtraDetail(){
        return "grade:"+this.grade;
    }

}
