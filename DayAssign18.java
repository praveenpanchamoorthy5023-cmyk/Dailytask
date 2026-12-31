// create getter and setter for rollno, name , mark of the class student


import java.io.*;

class StudentDetails{
 private int rollno;
 private String name;
 private int marks;

StudentDetails(){} 


StudentDetails(int rollno,String name,int marks){
 this.rollno = rollno;
 this.name = name;
 this.marks = marks;
}

void setRollno(int rollno){
 this.rollno = rollno;
}
int getRollno(){
return rollno;
}

void setName(String name){
 this.name = name;
}
String getName(){
 return this.name;
}

void setMarks(int marks){
this.marks = marks;
}

int getMarks(){
return marks;
}
}



class  DayAssign18{
 public static void main(String[] args){
   StudentDetails s1 = new StudentDetails(1,"Praveen",95);
   System.out.println("Rollno:" +s1.getRollno());
   System.out.println("Name:" +s1.getName());
   System.out.println("Marks:" +s1.getMarks());

 }
}
