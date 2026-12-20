public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("a Locker number must be at least 1");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a Locker size must be 1-100");
        }
        this.number = number;
        this.size = size;
        this.owner = null;
    }

    public int getNumber() {
        return number;
    }
    public int getSize() {
        return size;
    }
    public Student getOwner() {
        return owner;
    }

    public boolean isFree() {
        return owner == null;
    }
    public void put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (!isFree()) {
            throw new IllegalStateException("Locker " + number + " is already occupied");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Bag does not fit in locker " + number);
        }
        this.owner = student;
    }
    public Student take() {
        Student previousOwner = this.owner;
        this.owner = null;
        return previousOwner;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
    public String formatStatus() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l";
    }
    public String formatReportLine() {
        if (isFree()) {
            return "Locker " + number + " (" + size + " l): free";
        }
        return "Locker " + number + " (" + size + " l): " + owner.getName()
                + ", bag " + owner.getBagSize() + " l, empty " + getEmptySpace() + " l";
    }
}