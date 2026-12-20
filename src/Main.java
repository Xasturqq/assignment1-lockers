import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LockerRoom room = null;
        while (room == null && sc.hasNextLine()) {
            try {
                int n = Integer.parseInt(sc.nextLine().trim());
                LockerRoom temp = new LockerRoom(n);
                String[] sizes = sc.nextLine().trim().split(" ");
                if (sizes.length != n) {
                    throw new IllegalArgumentException("wrong number of sizes");
                }
                for (int i = 0; i < n; i++) {
                    temp.addLocker(Integer.parseInt(sizes[i]));
                }
                room = temp;
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        if (room == null) {
            return;
        }
        System.out.println(room.getStatus());
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.equals("")) {
                continue;
            }
            String[] w = line.split(" ");
            try {
                if (w[0].equals("put")) {
                    if (w.length != 3) {
                        throw new IllegalArgumentException("use: put <name> <size>");
                    }
                    int size = Integer.parseInt(w[2]);
                    Student s = new Student(w[1], size);
                    Locker l = room.put(s);
                    System.out.println(s.getName() + " -> locker " + l.getNumber() + " (" + l.getSize() + " l)");
                } else if (w[0].equals("take")) {
                    if (w.length != 2) {
                        throw new IllegalArgumentException("use: take <name>");
                    }
                    Locker l = room.take(w[1]);
                    System.out.println(w[1] + " took the bag from locker " + l.getNumber());
                } else if (w[0].equals("where")) {
                    if (w.length != 2) {
                        throw new IllegalArgumentException("use: where <name>");
                    }
                    Locker l = room.find(w[1]);
                    if (l == null) {
                        System.out.println("Error: " + w[1] + " has no locker");
                    } else {
                        System.out.println(w[1] + ": locker " + l.getNumber());
                    }
                } else if (w[0].equals("status")) {
                    System.out.println(room.getStatus());
                } else if (w[0].equals("report")) {
                    System.out.println(room.getReport());
                } else if (w[0].equals("day")) {
                    if (w.length != 2 || w[1].length() != 6) {
                        throw new IllegalArgumentException("use: day <6-digit barcode>");
                    }
                    runDay(w[1]);
                } else if (w[0].equals("exit")) {
                    break;
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
    public static void runDay(String barcode) {
        int[] sizes = {10, 20, 20, 30, 50, 80};
        LockerRoom r = new LockerRoom(6);
        for (int i = 0; i < 6; i++) {
            r.addLocker(sizes[i]);
        }
        for (int i = 0; i < 6; i++) {
            int d = barcode.charAt(i) - '0';
            int bag = (d + 1) * 5;
            try {
                r.put(new Student("S" + (i + 1), bag));
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        try { r.take("S2"); } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        try { r.take("S5"); } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        try { r.put(new Student("S7", 40)); } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        try { r.put(new Student("S8", 15)); } catch (Exception e) { System.out.println("Error: " + e.getMessage()); }
        System.out.println(r.getReport());
    }
}
