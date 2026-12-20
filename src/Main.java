import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        if (!scanner.hasNextLine()) {
            return;
        }

        int n;
        try {
            n = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: number of lockers must be an integer");
            return;
        }

        LockerRoom room;
        try {
            room = new LockerRoom(n);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        if (!scanner.hasNextLine()) {
            return;
        }

        String[] sizes = scanner.nextLine().trim().split("\\s+");
        if (sizes.length != n) {
            System.out.println("Error: expected " + n + " locker sizes");
            return;
        }

        for (int i = 0; i < n; i++) {
            try {
                int size = Integer.parseInt(sizes[i]);
                room.addLocker(size);
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be 1-100");
                return;
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
                return;
            }
        }

        System.out.println(room.getStatus());

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");
            String command = words[0];

            try {
                if (command.equals("put")) {
                    if (words.length != 3) {
                        System.out.println("Error: usage: put <name> <bagSize>");
                        continue;
                    }
                    String name = words[1];
                    int bagSize = Integer.parseInt(words[2]);
                    Student student = new Student(name, bagSize);
                    Locker assigned = room.put(student);
                    System.out.println(name + " -> locker " + assigned.getNumber()
                            + " (" + assigned.getSize() + " l)");
                } else if (command.equals("take")) {
                    if (words.length != 2) {
                        System.out.println("Error: usage: take <name>");
                        continue;
                    }
                    String name = words[1];
                    Locker freed = room.take(name);
                    System.out.println(name + " took the bag from locker " + freed.getNumber());
                } else if (command.equals("where")) {
                    if (words.length != 2) {
                        System.out.println("Error: usage: where <name>");
                        continue;
                    }
                    String name = words[1];
                    Locker found = room.findByStudentName(name);
                    if (found == null) {
                        System.out.println("Error: " + name + " has no locker");
                    } else {
                        System.out.println(name + ": locker " + found.getNumber());
                    }
                } else if (command.equals("status")) {
                    System.out.println(room.getStatus());
                } else if (command.equals("report")) {
                    System.out.println(room.getReport());
                } else if (command.equals("exit")) {
                    break;
                } else {
                    System.out.println("Error: unknown command");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: bag size must be an integer");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}