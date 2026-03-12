package DSA;
import java.util.*;

/* ==========================================
   TASK CLASS
========================================== */
class Task {

    String id;
    String name;
    String priority;
    String dueDate;
    boolean done;

    Task(String id, String name, String priority, String dueDate) {
        this.id = id;
        this.name = name;
        this.priority = priority;
        this.dueDate = dueDate;
        this.done = false;
    }

    public String toString() {
        return id + " | " + name + " | " + priority + " | Due: " + dueDate + " | Done: " + done;
    }
}


/* ==========================================
   CO2 — LINKED LIST
========================================== */
class TaskList {

    class Node {
        Task data;
        Node next;

        Node(Task t) {
            data = t;
        }
    }

    Node head;

    void add(Task t) {

        Node n = new Node(t);

        if (head == null) {
            head = n;
            return;
        }

        Node temp = head;
        while (temp.next != null)
            temp = temp.next;

        temp.next = n;
    }

    void display() {

        Node temp = head;

        if (temp == null) {
            System.out.println("No tasks found.");
            return;
        }

        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    Task search(String id) {

        Node temp = head;

        while (temp != null) {

            if (temp.data.id.equals(id))
                return temp.data;

            temp = temp.next;
        }

        return null;
    }

    void delete(String id) {

        if (head == null) return;

        if (head.data.id.equals(id)) {
            head = head.next;
            return;
        }

        Node temp = head;

        while (temp.next != null) {

            if (temp.next.data.id.equals(id)) {
                temp.next = temp.next.next;
                return;
            }

            temp = temp.next;
        }
    }

    Task[] toArray() {

        ArrayList<Task> list = new ArrayList<>();

        Node temp = head;

        while (temp != null) {
            list.add(temp.data);
            temp = temp.next;
        }

        return list.toArray(new Task[0]);
    }
}


/* ==========================================
   CO1 — SORTING
========================================== */
class Sorting {

    static void bubbleSort(Task arr[]) {

        for (int i = 0; i < arr.length - 1; i++) {

            for (int j = 0; j < arr.length - i - 1; j++) {

                if (arr[j].priority.compareTo(arr[j + 1].priority) > 0) {

                    Task temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}


/* ==========================================
   CO3 — STACK (Undo)
========================================== */
class TaskStack {

    Stack<Task> stack = new Stack<>();

    void push(Task t) {
        stack.push(t);
    }

    void undo() {

        if (!stack.isEmpty())
            System.out.println("Undo: " + stack.pop());
        else
            System.out.println("Nothing to undo.");
    }
}


/* ==========================================
   CO3 — QUEUE (Processing tasks)
========================================== */
class TaskQueue {

    Queue<Task> queue = new LinkedList<>();

    void add(Task t) {
        queue.add(t);
    }

    void process() {

        if (!queue.isEmpty())
            System.out.println("Processing task: " + queue.remove());
        else
            System.out.println("Queue empty.");
    }
}


/* ==========================================
   CO4 — HASH TABLE
========================================== */
class TaskHash {

    HashMap<String, Task> map = new HashMap<>();

    void add(Task t) {
        map.put(t.id, t);
    }

    Task get(String id) {
        return map.get(id);
    }
}


/* ==========================================
   MAIN PROGRAM
========================================== */
public class TaskWise {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        TaskList list = new TaskList();
        TaskStack stack = new TaskStack();
        TaskQueue queue = new TaskQueue();
        TaskHash table = new TaskHash();

        while (true) {

            System.out.println("\n==== TASKWISE MENU ====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Search Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Sort Tasks by Priority");
            System.out.println("6. Undo Last Task");
            System.out.println("7. Process Queue");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {

                System.out.print("Task ID: ");
                String id = sc.nextLine();

                System.out.print("Task Name: ");
                String name = sc.nextLine();

                System.out.print("Priority (High/Medium/Low): ");
                String priority = sc.nextLine();

                System.out.print("Due Date: ");
                String due = sc.nextLine();

                Task t = new Task(id, name, priority, due);

                list.add(t);
                stack.push(t);
                queue.add(t);
                table.add(t);

                System.out.println("Task Added!");

            }

            else if (choice == 2) {

                System.out.println("\n--- All Tasks ---");
                list.display();

            }

            else if (choice == 3) {

                System.out.print("Enter Task ID: ");
                String id = sc.nextLine();

                Task t = table.get(id);

                if (t != null)
                    System.out.println(t);
                else
                    System.out.println("Task not found.");

            }

            else if (choice == 4) {

                System.out.print("Enter Task ID to delete: ");
                String id = sc.nextLine();

                list.delete(id);
                System.out.println("Task Deleted.");

            }

            else if (choice == 5) {

                Task arr[] = list.toArray();

                Sorting.bubbleSort(arr);

                System.out.println("\nSorted Tasks:");
                for (Task t : arr)
                    System.out.println(t);

            }

            else if (choice == 6) {

                stack.undo();

            }

            else if (choice == 7) {

                queue.process();

            }

            else if (choice == 8) {

                System.out.println("Exiting TaskWise...");
                break;
            }

        }

    }
}