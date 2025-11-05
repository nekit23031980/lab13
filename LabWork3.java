import java.util.ArrayList;
import java.util.List;

/**
 * Main class to demonstrate Lab Work 1.3.
 * Executes tasks for all three levels.
 */
public class LabWork3 {

    public static void main(String[] args) {
        System.out.println("Lab Work 1.3 | Variant 1");

        // --- Level 1: Create, Insert, and Traverse ---
        //
        demoLevel1();

        // --- Level 2: Search by Criteria ---
        //
        demoLevel2();

        // --- Level 3: Delete by Criteria ---
        //
        demoLevel3();
    }

    /**
     * Demonstration of Level 1.
     */
    public static void demoLevel1() {
        System.out.println("\n--- LEVEL 1: Create, Insert, and Traverse ---");
        // 1. Describe binary tree and create instance
        BinarySearchTree tree = new BinarySearchTree();

        // 2. Add elements to the tree
        System.out.println("Inserting students...");
        tree.insert(new Student("Petrenko", "Petro", 1, 101, "Lviv"));
        tree.insert(new Student("Ivanenko", "Ivan", 1, 105, "Kyiv"));
        tree.insert(new Student("Sydorenko", "Sydir", 2, 103, "Odesa"));

        // 3. Print contents (In-order traversal)
        System.out.println("Tree contents (In-order traversal):");
        printTableBorder();
        System.out.println("| ID (Key) | Surname    | Name       | Course | City of Arrival |");
        printTableBorder();
        tree.printInOrder();
        printTableBorder();
    }

    /**
     * Demonstration of Level 2.
     */
    public static void demoLevel2() {
        System.out.println("\n--- LEVEL 2: Search by Criteria ---");
        // 1. Create and populate the tree
        BinarySearchTree tree = createTestTree();
        System.out.println("Populated tree for search test.");

        // 2. Print tree contents
        System.out.println("Full tree contents (In-order):");
        printTableBorder();
        System.out.println("| ID (Key) | Surname    | Name       | Course | City of Arrival |");
        printTableBorder();
        tree.printInOrder();
        printTableBorder();

        // 3. Find and print nodes by criteria
        // Criteria: "1st year students who arrived from other cities"
        // "Other cities" = any city that is NOT "Kyiv"
        System.out.println("\nSearching for: 1st year students NOT from Kyiv...");
        List<Student> results = tree.searchByCriteria(1, "Kyiv");

        // 4. Print search results
        if (results.isEmpty()) {
            System.out.println("No students found matching the criteria.");
        } else {
            System.out.println("Search results:");
            printStudentTable(results);
        }
    }

    /**
     * Demonstration of Level 3.
     */
    public static void demoLevel3() {
        System.out.println("\n--- LEVEL 3: Delete by Criteria ---");
        // 1. Create and populate the tree
        BinarySearchTree tree = createTestTree();

        // 2. Print contents BEFORE deletion
        System.out.println("Tree contents BEFORE deletion (In-order):");
        printTableBorder();
        System.out.println("| ID (Key) | Surname    | Name       | Course | City of Arrival |");
        printTableBorder();
        tree.printInOrder();
        printTableBorder();

        // 3. Delete nodes by criteria
        // Criteria: "1st year students who arrived from other cities"
        System.out.println("\nDeleting: 1st year students NOT from Kyiv...");
        tree.deleteByCriteria(1, "Kyiv");

        // 4. Print contents AFTER deletion
        System.out.println("\nTree contents AFTER deletion (In-order):");
        printTableBorder();
        System.out.println("| ID (Key) | Surname    | Name       | Course | City of Arrival |");
        printTableBorder();
        tree.printInOrder();
        printTableBorder();
    }

    // --- Helper Methods ---

    /**
     * Creates a test tree with various students.
     */
    private static BinarySearchTree createTestTree() {
        BinarySearchTree tree = new BinarySearchTree();
        // Key = studentId
        tree.insert(new Student("Petrenko", "Petro", 1, 101, "Lviv"));   // Match
        tree.insert(new Student("Ivanenko", "Ivan", 1, 105, "Kyiv"));   // No match (city)
        tree.insert(new Student("Sydorenko", "Sydir", 2, 103, "Odesa"));  // No match (course)
        tree.insert(new Student("Romanenko", "Roman", 1, 102, "Kharkiv"));// Match
        tree.insert(new Student("Hryhorenko", "Hryhir", 3, 104, "Dnipro")); // No match
        tree.insert(new Student("Oleshko", "Oleh", 1, 100, "Vinnytsia"));// Match
        tree.insert(new Student("Koval", "Anna", 1, 107, "Lviv"));      // Match
        return tree;
    }

    /**
     * Prints a list of students in a table format.
     */
    private static void printStudentTable(List<Student> students) {
        printTableBorder();
        System.out.println("| ID (Key) | Surname    | Name       | Course | City of Arrival |");
        printTableBorder();
        for (Student s : students) {
            System.out.println(s);
        }
        printTableBorder();
    }

    /**
     * Prints the table border.
     */
    private static void printTableBorder() {
        System.out.println("+----------+------------+------------+--------+-----------------+");
    }
}

/**
 * Describes a Student according to Variant 1.
 * Fields: Surname, Name, Course, Student ID, City of Arrival.
 */
class Student {
    String surname;
    String name;
    int course;
    int studentId; // Key for the tree
    String cityOfArrival;

    public Student(String surname, String name, int course, int studentId, String cityOfArrival) {
        this.surname = surname;
        this.name = name;
        this.course = course;
        this.studentId = studentId;
        this.cityOfArrival = cityOfArrival;
    }

    public int getStudentId() {
        return studentId;
    }

    public int getCourse() {
        return course;
    }

    public String getCityOfArrival() {
        return cityOfArrival;
    }

    /**
     * Output in table format.
     */
    @Override
    public String toString() {
        return String.format("| %-8d | %-10s | %-10s | %-6d | %-15s |",
                studentId, surname, name, course, cityOfArrival);
    }
}

/**
 * Class describing a node in the binary tree.
 */
class Node {
    Student data;   // Node data
    int key;        // Key (studentId) for comparison
    Node left;      // Link to the left node
    Node right;     // Link to the right node

    public Node(Student student) {
        this.data = student;
        this.key = student.getStudentId();
        this.left = null;
        this.right = null;
    }
}

/**
 * Class implementing the "binary search tree" structure.
 */
class BinarySearchTree {
    private Node root; // Link to the root of the tree

    public BinarySearchTree() {
        this.root = null;
    }

    // --- Level 1: Insertion and Traversal ---

    /**
     * Public method to add an element (student).
     */
    public void insert(Student student) {
        root = insertRec(root, student);
    }

    /**
     * Recursive helper method for insertion.
     */
    private Node insertRec(Node current, Student student) {
        if (current == null) {
            return new Node(student);
        }

        int key = student.getStudentId();

        if (key < current.key) {
            current.left = insertRec(current.left, student);
        } else if (key > current.key) {
            current.right = insertRec(current.right, student);
        } else {
            // Key already exists. Don't add duplicate.
            System.err.println("Warning: Student with ID " + key + " already exists. Not added.");
        }
        return current;
    }

    /**
     * Public method for "In-order" traversal.
     */
    public void printInOrder() {
        printInOrderRec(root);
    }

    /**
     * Recursive helper method for In-order traversal (LNR).
     */
    private void printInOrderRec(Node node) {
        if (node != null) {
            printInOrderRec(node.left);
            System.out.println(node.data); // Print the node on a new line
            printInOrderRec(node.right);
        }
    }

    // --- Level 2: Search ---

    /**
     * Method that searches for nodes by criteria (Variant 1).
     * Criteria: 1st year, did NOT arrive from 'cityNotFrom'.
     */
    public List<Student> searchByCriteria(int course, String cityNotFrom) {
        List<Student> results = new ArrayList<>();
        searchRec(root, results, course, cityNotFrom);
        return results;
    }

    /**
     * Recursive helper method for search.
     * Note: This traversal must check EVERY node, as the
     * search criteria (course, city) are not related to the key (ID).
     */
    private void searchRec(Node node, List<Student> results, int course, String cityNotFrom) {
        if (node == null) {
            return;
        }

        // Check the criteria
        Student s = node.data;
        if (s.getCourse() == course && !s.getCityOfArrival().equals(cityNotFrom)) {
            results.add(s);
        }

        // Recursively search in both subtrees
        searchRec(node.left, results, course, cityNotFrom);
        searchRec(node.right, results, course, cityNotFrom);
    }

    // --- Level 3: Deletion ---

    /**
     * Method that deletes nodes by criteria.
     */
    public void deleteByCriteria(int course, String cityNotFrom) {
        // 1. Find all nodes matching the criteria
        List<Student> toDelete = searchByCriteria(course, cityNotFrom);

        // 2. Delete each found node by its key (ID)
        for (Student s : toDelete) {
            System.out.println("Deleting student with ID: " + s.getStudentId());
            delete(s.getStudentId());
        }
    }

    /**
     * Public method to delete a node by key.
     */
    public void delete(int key) {
        root = deleteRec(root, key);
    }

    /**
     * Recursive helper method for deletion.
     * Handles all 3 cases (0, 1, or 2 children).
     */
    private Node deleteRec(Node current, int key) {
        if (current == null) {
            return null; // Node not found
        }

        // 1. Find the node to delete
        if (key < current.key) {
            current.left = deleteRec(current.left, key);
        } else if (key > current.key) {
            current.right = deleteRec(current.right, key);
        } else {
            // Node found. Begin deletion.

            // Case 1: Node is a leaf (no children)
            if (current.left == null && current.right == null) {
                return null;
            }

            // Case 2: Node has one child
            if (current.right == null) {
                return current.left;
            }
            if (current.left == null) {
                return current.right;
            }

            // Case 3: Node has two children
            // Find the smallest element in the right subtree (in-order successor)
            Node smallest = findSmallest(current.right);
            
            // Copy the successor's data to this node
            current.data = smallest.data;
            current.key = smallest.key;
            
            // Delete the successor from the right subtree
            current.right = deleteRec(current.right, smallest.key);
        }
        return current;
    }

    /**
     * Helper method to find the smallest node in a subtree.
     */
    private Node findSmallest(Node node) {
        return node.left == null ? node : findSmallest(node.left);
    }
}