public class CheckSparseVector {

  private static final String GREEN = "\u001B[32m";
  private static final String RED = "\u001B[31m";
  private static final String RESET = "\u001B[0m";

  public static void main(String[] args) {

    testTheConstructor();
    testSetAndGetElement();
    testRemoveElement();
    testEquals();
    testAdd();
    testExceptions();
  }

  // Method to check if a test was successful
  public static void check(boolean condition, String testName) {
    if (condition) {
      System.out.println(testName + ": " + GREEN + "PASSED" + RESET);
    } else {
      System.out.println(testName + ": " + RED + "FAILED" + RESET);
    }
  }

  // Test both constructors and getLength()
  public static void testTheConstructor() {

    System.out.println("\n--- Konstruktoren ---");

    SparseVector v1 = new SparseVector();
    SparseVector v2 = new SparseVector(5);

    check(v1.getLength() == 0, "Leerer Vektor erstellt");
    check(v2.getLength() == 5, "Vektor der Länge n erstellt");
  }

  // Test inserting, updating and returning values
  public static void testSetAndGetElement() {

    System.out.println("\n--- setElement & getElement ---");

    SparseVector v = new SparseVector(5);

    v.setElement(4, 8.0);
    v.setElement(0, 3.0);
    v.setElement(2, 5.0);

    check(v.getElement(0) == 3.0, "Element am Anfang eingefügt");
    check(v.getElement(2) == 5.0, "Element in der Mitte eingefügt");
    check(v.getElement(4) == 8.0, "Element am Ende eingefügt");

    v.setElement(2, 9.0);
    check(v.getElement(2) == 9.0, "Element überschrieben");

    check(v.getElement(1) == 0.0, "Nicht vorhandenes Element abgefragt");

    v.setElement(2, 0.0);
    check(v.getElement(2) == 0.0, "Element auf 0 gesetzt");
  }

  // Test removing elements at different positions
  // Also checks if the length of the vector remains unchanged
  public static void testRemoveElement() {

    System.out.println("\n--- removeElement ---");

    SparseVector v = new SparseVector(5);

    v.setElement(0, 2.0);
    v.setElement(2, 3.0);
    v.setElement(4, 6.8);

    v.removeElement(2);
    boolean middleRemoved = v.getElement(2) == 0.0;
    check(middleRemoved, "Mittleres Element entfernt");

    v.removeElement(0);
    boolean firstRemoved = v.getElement(0) == 0.0;
    check(firstRemoved, "Erstes Element entfernt");

    v.removeElement(4);
    boolean lastRemoved = v.getElement(4) == 0.0;
    check(lastRemoved, "Letztes Element entfernt");

    v.removeElement(1);
    boolean notExisting = v.getElement(1) == 0.0;
    check(notExisting, "Nicht vorhandenes Element entfernt");

    // The Length has to stay the same, even if we remove elements
    boolean sameLength = v.getLength() == 5;
    check(sameLength, "Dimension bleibt unverändert");
  }

  // Test equal and different SparseVectors

  public static void testEquals() {

    System.out.println("\n--- equals ---");

    SparseVector v1 = new SparseVector(5);
    SparseVector v2 = new SparseVector(5);

    v1.setElement(2, 5.0);
    v2.setElement(2, 5.0);

    check(v1.equals(v2), "Identische Vektoren");

    v2.setElement(3, 8.0);
    check(!v1.equals(v2), "Unterschiedliche Vektoren");

    check(!v1.equals(new SparseVector(10)), "Unterschiedliche Dimensionen");
  }

  // Test adding two SparseVectors
  // an add should only be possible if the dimensions are the same

  public static void testAdd() {

    System.out.println("\n--- add ---");

    SparseVector v1 = new SparseVector(5);
    SparseVector v2 = new SparseVector(5);

    v1.setElement(0, 3.0);
    v1.setElement(2, 5.0);

    v2.setElement(0, 2.0);
    v2.setElement(1, 4.0);
    v2.setElement(2, -5.0);

    v1.add(v2);

    check(v1.getElement(0) == 5.0, "Vorhandene Werte addiert");
    check(v1.getElement(1) == 4.0, "Neuer Wert hinzugefügt");
    check(v1.getElement(2) == 0.0, "Werte heben sich gegenseitig auf");
  }

  // Test to see if the exceptions are thrown as expected
  public static void testExceptions() {

    System.out.println("\n--- Exceptions ---");

    SparseVector v = new SparseVector(5);
    boolean exceptionThrown = false;

    // Test negative dimension
    try {
      new SparseVector(-1);
    } catch (IllegalArgumentException e) {
      exceptionThrown = true;
    }
    check(exceptionThrown, "Negative Dimension");

    // Test invalid index in setElement
    exceptionThrown = false;
    try {
      v.setElement(-1, 5.0);
    } catch (IndexOutOfBoundsException e) {
      exceptionThrown = true;
    }
    check(exceptionThrown, "Ungültiger Index bei setElement");

    // Test invalid index in getElement
    exceptionThrown = false;

    try {
      v.getElement(5);
    } catch (IndexOutOfBoundsException e) {
      exceptionThrown = true;
    }
    check(exceptionThrown, "Ungültiger Index bei getElement");

    // Test invalid index in removeElement
    exceptionThrown = false;
    try {
      v.removeElement(5);
    } catch (IndexOutOfBoundsException e) {
      exceptionThrown = true;
    }

    check(exceptionThrown, "Ungültiger Index bei removeElement");

    // Test addition with different dimensions
    exceptionThrown = false;

    try {
      v.add(new SparseVector(10));
    } catch (IllegalArgumentException e) {
      exceptionThrown = true;
    }

    check(exceptionThrown, "Addition unterschiedlicher Dimensionen");
  }
}