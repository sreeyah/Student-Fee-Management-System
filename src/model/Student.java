package model;

public class Student {

    private int rollNo;
    private String name;
    private String email;
    private String course;

    private double fee;
    private double paid;
    private double due;

    public Student(int rollNo, String name, String email,
                   String course, double fee, double paid) {

        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
        this.course = course;

        this.fee = fee;
        this.paid = paid;
        this.due = fee - paid;
    }

    public int getRollNo() {
        return rollNo;
    }

    public String getName() {
        return name;
    }

    public String getCourse() {
        return course;
    }

    public double getFee() {
        return fee;
    }

    public double getPaid() {
        return paid;
    }

    public double getDue() {
        return due;
    }

    public void updatePayment(double paidAmount) {
        this.due = this.due - paidAmount;
        this.paid = this.paid + paidAmount;
    }

    @Override
    public String toString() {

        return rollNo + " | " +
                name + " | " +
                course + " | Fee: " + fee +
                " | Paid: " + paid +
                " | Due: " + due;
    }

    public String getEmail() {
        return email;
    }
}