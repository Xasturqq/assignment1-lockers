public class LockerRoom {
    private Locker[] lockers;
    private int count;
    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("capacity must be > 0");
        }
        lockers = new Locker[capacity];
        count = 0;
    }
    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }
    public Locker find(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return lockers[i];
            }
        }
        return null;
    }
    public Locker put(Student student) {
        if (find(student.getName()) != null) {
            throw new IllegalArgumentException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            if (l.isFree() && l.getSize() >= student.getBagSize()) {
                if (best == null || l.getSize() < best.getSize()) {
                    best = l;
                }
            }
        }
        if (best == null) {
            throw new IllegalArgumentException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }
    public Locker take(String name) {
        Locker l = find(name);
        if (l == null) {
            throw new IllegalArgumentException(name + " has no locker");
        }
        l.take();
        return l;
    }
    public String getStatus() {
        String res = "";
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            res += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                res += "free";
            } else {
                res += l.getOwner().getName() + ", bag " + l.getOwner().getBagSize() + " l";
            }
            if (i < count - 1) {
                res += "\n";
            }
        }
        return res;
    }
    public String getReport() {
        String res = "";
        int busy = 0;
        int freeVol = 0;
        int busyVol = 0;
        int bagsVol = 0;
        int emptyVol = 0;
        for (int i = 0; i < count; i++) {
            Locker l = lockers[i];
            res += "Locker " + l.getNumber() + " (" + l.getSize() + " l): ";
            if (l.isFree()) {
                res += "free\n";
                freeVol += l.getSize();
            } else {
                int bag = l.getOwner().getBagSize();
                int empty = l.getEmptySpace();
                res += l.getOwner().getName() + ", bag " + bag + " l, empty " + empty + " l\n";
                busy++;
                busyVol += l.getSize();
                bagsVol += bag;
                emptyVol += empty;
            }
        }
        res += "Occupied lockers: " + busy + " of " + count + "\n";
        res += "Free volume: " + freeVol + " l\n";
        res += "Occupied volume: " + busyVol + " l (bags " + bagsVol + " l, empty " + emptyVol + " l)";
        return res;
    }
}

