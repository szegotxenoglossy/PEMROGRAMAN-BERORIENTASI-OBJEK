public class MainEmployee {
    public static void main(String[] args) {
        Lecturer lec = new Lecturer();
        Staff stf = new Staff();
        Security sec = new Security();

        System.out.println("Lecturer -> Salary: " + lec.salary + ", Benefit: " + lec.benefits);
        System.out.println("Staff    -> Salary: " + stf.salary + ", Overtime: " + stf.overtimePay);
        System.out.println("Security -> Salary: " + sec.salary + ", Shift: " + sec.shiftAllowance);
    }
}