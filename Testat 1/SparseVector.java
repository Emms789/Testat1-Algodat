public class SparseVector {

  private Node first;
  private int length;

  public static void main(String[] args) {

    // Create a SparseVector of length 5 and an empty SparseVector
    SparseVector v = new SparseVector(5);
    SparseVector v1 = new SparseVector();

  }

  private static class Node {
    double value;
    int index;
    Node next;
  }

  // Standard constructor for an empty SparseVector
  public SparseVector() {
    first = null;
    length = 0;
  }

  // Constructor for a SparseVector with a specific dimension
  public SparseVector(int n) {
    if (n < 0) {
      throw new IllegalArgumentException("Länge des Vektors darf nicht negativ sein.");
    }
    length = n;
    first = null;
  }

  // Method to insert or update a value at a specific index
  // Removes the element if the value is 0.0
  public void setElement(int index, double value) {
    Node current = first;
    Node previous = null;

    if (index < 0 || index >= length) {
      throw new IndexOutOfBoundsException(
          "Es wurde versucht, auf einen Index zuzugreifen, der außerhalb der Grenzen des Vektors liegt.");
    }

    if (value == 0.0) {
      removeElement(index);
      return;
    }

    while (current != null && current.index < index) {
      previous = current;
      current = current.next;
    }

    if (current != null && current.index == index) {
      current.value = value;
      return;
    }

    Node tmp = new Node();
    tmp.index = index;
    tmp.value = value;

    if (previous == null) {
      tmp.next = first;
      first = tmp;
    } else {
      tmp.next = current;
      previous.next = tmp;
    }
  }

  // Method to remove an element by changing the references
  public void removeElement(int index) {
    if (index < 0 || index >= length) {
      throw new IndexOutOfBoundsException("Index außerhalb der Grenzen des Vektors.");
    }

    Node current = first;
    Node previous = null;

    while (current != null && current.index < index) {
      previous = current;
      current = current.next;
    }

    if (current != null && current.index == index) {
      if (previous == null) {
        first = current.next;
      } else {
        previous.next = current.next;
      }
    }
  }

  // Method to return the value at a specific index
  // Returns 0.0 if the node does not exist
  public double getElement(int index) {

    if (index < 0 || index >= length) {
      throw new IndexOutOfBoundsException("Invalid index");
    }

    Node current = first;

    while (current != null && current.index < index) {
      current = current.next;
    }

    if (current != null && current.index == index) {
      return current.value;
    } else {
      return 0.0;
    }
  }

  // Method to return the dimension of the SparseVector
  public int getLength() {
    return length;
  }

  // Method to compare two SparseVectors
  // Checks if the dimensions and values are equal
  public boolean equals(SparseVector other) {

    if (other == null || length != other.getLength()) {
      return false;
    }

    for (int i = 0; i < length; i++) {
      if (getElement(i) != other.getElement(i)) {
        return false;
      }
    }

    return true;
  }

  // Method to add another SparseVector to the current one
  // Only goes through the non-zero elements of the other vector
  public void add(SparseVector other) {

    if (other == null || length != other.getLength()) {
      throw new IllegalArgumentException("Dimensionen stimmen nicht überein.");
    }

    Node current = other.first;

    while (current != null) {
      double sum = getElement(current.index) + current.value;
      setElement(current.index, sum);

      current = current.next;
    }
  }
}