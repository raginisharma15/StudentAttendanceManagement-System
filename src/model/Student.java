package model;

public class Student {
    private String collegeId, name, batch;
    private int totalClasses, attendedClasses;

    public Student(String collegeId, String name, String batch, int totalClasses, int attendedClasses) {
        this.collegeId = collegeId;
        this.name = name;
        this.batch = batch;
        this.totalClasses = totalClasses;
        this.attendedClasses = attendedClasses;
    }

    public String getCollegeId()     { return collegeId; }
    public String getName()          { return name; }
    public String getBatch()         { return batch; }
    public int getTotalClasses()     { return totalClasses; }
    public int getAttendedClasses()  { return attendedClasses; }

    public void setName(String name)               { this.name = name; }
    public void setBatch(String batch)             { this.batch = batch; }
    public void setTotalClasses(int totalClasses)  { this.totalClasses = totalClasses; }
    public void setAttendedClasses(int n)          { this.attendedClasses = n; }

    public double getAttendancePercentage() {
        return totalClasses == 0 ? 0 : (attendedClasses * 100.0) / totalClasses;
    }

    @Override
    public String toString() {
        return String.format("ID: %s | Name: %s | Batch: %s | Attended: %d/%d (%.2f%%)",
            collegeId, name, batch, attendedClasses, totalClasses, getAttendancePercentage());
    }
}
