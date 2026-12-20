public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be at least 1");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }
    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalStateException("Error: locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count] = locker;
        count++;
    }
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: student cannot be null");
        }
        if (findByStudentName(student.getName()) != null) {
            throw new IllegalStateException("Error: " + student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }
        if (best == null) {
            throw new IllegalStateException("Error: no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }
    public Locker take(String name) {
        Locker locker = findByStudentName(name);
        if (locker == null) {
            throw new IllegalArgumentException("Error: " + name + " has no locker");
        }
        locker.take();
        return locker;
    }
    public Locker findByStudentName(String name) {
        if (name == null || name.isBlank()) {
            return null;
        }
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (!current.isFree() && current.getOwner().getName().equals(name)) {
                return current;
            }
        }
        return null;
    }
    public String getStatus() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) {
            sb.append(lockers[i].formatStatus());
            if (i < count - 1) {
                sb.append("\n");
            }
        }
        return sb.toString();
    }
    public String getReport() {
        StringBuilder sb = new StringBuilder();
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            sb.append(current.formatReportLine()).append("\n");
            if (current.isFree()) {
                freeVolume += current.getSize();
            } else {
                occupiedCount++;
                occupiedVolume += current.getSize();
                bagsVolume += current.getOwner().getBagSize();
                emptyVolume += current.getEmptySpace();
            }
        }
        sb.append("Occupied lockers: ").append(occupiedCount).append(" of ").append(count).append("\n");
        sb.append("Free volume: ").append(freeVolume).append(" l\n");
        sb.append("Occupied volume: ").append(occupiedVolume)
                .append(" l (bags ").append(bagsVolume)
                .append(" l, empty ").append(emptyVolume).append(" l)");
        return sb.toString();
    }
}
