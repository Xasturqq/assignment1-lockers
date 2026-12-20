public class Locker {
    private int number;
    private int size;
    private Student owner;
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("wrong locker number");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a locker size must be 1-100");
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
        if (!isFree()) {
            throw new IllegalArgumentException("locker is busy");
        }
        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("bag is too big");
        }
        owner = student;
    }
    public void take() {
        if (isFree()) {
            throw new IllegalArgumentException("locker is already free");
        }
        owner = null;
    }
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }
        return size - owner.getBagSize();
    }
}

