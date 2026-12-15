import java.util.ArrayList;
import java.util.List;

abstract class Staff {
    protected int id;
    protected String name;
    protected double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    abstract double calculatePay();

    void printPayroll() {
        System.out.printf("%-12s %-15s Total Pay: Rs. %.2f%n",
                          getClass().getSimpleName(), name, calculatePay());
    }
}

class Doctor extends Staff {
    private String specialization;
    private double consultationFee;
    private int patientsSeen;

    Doctor(int id, String name, double salary, String specialization,
           double consultationFee, int patientsSeen) {
        super(id, name, salary);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
        this.patientsSeen = patientsSeen;
    }

    @Override
    double calculatePay() {
        return salary + consultationFee * patientsSeen;
    }
}

class Nurse extends Staff {
    private String shift;
    private int wardNumber;
    private double nightAllowance;

    Nurse(int id, String name, double salary, String shift,
          int wardNumber, double nightAllowance) {
        super(id, name, salary);
        this.shift = shift;
        this.wardNumber = wardNumber;
        this.nightAllowance = nightAllowance;
    }

    @Override
    double calculatePay() {
        return salary + (shift.equalsIgnoreCase("Night") ? nightAllowance : 0);
    }
}

class Technician extends Staff {
    private String labName;
    private int certifications;
    private double bonusPerCertification;

    Technician(int id, String name, double salary, String labName,
               int certifications, double bonusPerCertification) {
        super(id, name, salary);
        this.labName = labName;
        this.certifications = certifications;
        this.bonusPerCertification = bonusPerCertification;
    }

    @Override
    double calculatePay() {
        return salary + certifications * bonusPerCertification;
    }
}

public class Q8_HospitalStaffManagement {
    public static void main(String[] args) {
        List<Staff> staffList = new ArrayList<>();
        staffList.add(new Doctor(1, "Dr. Anitha", 60000, "Cardiology", 500, 20));
        staffList.add(new Nurse(2, "Priya", 30000, "Night", 4, 3000));
        staffList.add(new Technician(3, "Manoj", 28000, "Pathology", 3, 1000));

        System.out.println("HOSPITAL PAYROLL REPORT");
        for (Staff staff : staffList) {
            staff.printPayroll();
        }
    }
}
