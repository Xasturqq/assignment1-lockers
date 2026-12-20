public class Student {
    private String name;
    private int bagSize;
    public Student(String name, int bagSize) {
        if (name == null || name.equals("")) {
            throw new IllegalArgumentException("empty name");
        }
        this.name = name;
        setBagSize(bagSize);
    }
    public String getName() {
        return name;
    }
    public int getBagSize() {
        return bagSize;
    }
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("a bag must have 1-100 l");
        }
        this.bagSize = size;
    }
}

