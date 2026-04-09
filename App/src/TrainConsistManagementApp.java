import java.util.Scanner;

class Coach {
    private int coachId;
    private String type;
    private Coach next;

    public Coach(int coachId, String type) {
        this.coachId = coachId;
        this.type = type;
    }

    public int getCoachId() {
        return coachId;
    }

    public String getType() {
        return type;
    }

    public Coach getNext() {
        return next;
    }

    public void setNext(Coach next) {
        this.next = next;
    }
}

class Train {
    private Coach head;

    public void addCoach(int id, String type) {
        if (exists(id)) {
            System.out.println("Duplicate coach ID not allowed");
            return;
        }
        Coach newCoach = new Coach(id, type);
        if (head == null) {
            head = newCoach;
            return;
        }
        Coach current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }
        current.setNext(newCoach);
    }

    public void removeCoach(int id) {
        if (head == null) {
            return;
        }
        if (head.getCoachId() == id) {
            head = head.getNext();
            return;
        }
        Coach current = head;
        while (current.getNext() != null && current.getNext().getCoachId() != id) {
            current = current.getNext();
        }
        if (current.getNext() != null) {
            current.setNext(current.getNext().getNext());
        }
    }

    public void display() {
        if (head == null) {
            System.out.println("Train is empty");
            return;
        }
        Coach current = head;
        while (current != null) {
            System.out.print("[" + current.getCoachId() + " - " + current.getType() + "] -> ");
            current = current.getNext();
        }
        System.out.println("NULL");
    }

    public void searchCoach(int id) {
        Coach current = head;
        while (current != null) {
            if (current.getCoachId() == id) {
                System.out.println("Coach Found: " + id + " " + current.getType());
                return;
            }
            current = current.getNext();
        }
        System.out.println("Coach not found");
    }

    private boolean exists(int id) {
        Coach current = head;
        while (current != null) {
            if (current.getCoachId() == id) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Train train = new Train();

        while (true) {
            System.out.println("\n1. Add Coach");
            System.out.println("2. Remove Coach");
            System.out.println("3. Display Train");
            System.out.println("4. Search Coach");
            System.out.println("5. Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Coach ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter Coach Type: ");
                    String type = scanner.nextLine();
                    train.addCoach(id, type);
                    break;

                case 2:
                    System.out.print("Enter Coach ID to remove: ");
                    train.removeCoach(scanner.nextInt());
                    break;

                case 3:
                    train.display();
                    break;

                case 4:
                    System.out.print("Enter Coach ID to search: ");
                    train.searchCoach(scanner.nextInt());
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}