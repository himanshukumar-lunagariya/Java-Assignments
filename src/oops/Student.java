/* Create a class Student with attributes and methods, and display student details. */

package oops;

public class Student {
    private String name;
    private int rollNo;

    public void setName(String name) {
        this.name = name;
    }
    public String getName() { return name; }
    public int getRollNo() {
        return rollNo;
    }
    public void setRollNo(int rollNo) {
        this.rollNo = rollNo;
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.setName("Himanshu");
        s.setRollNo(101);

        System.out.println("Student name is: " +s.name);
        System.out.println(s.name+ " roll no is: " +s.rollNo);
    }
}