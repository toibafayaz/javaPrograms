class Rectangle {
    // Private data members
    private double length;
    private double breadth;

    // Constructor
    Rectangle(double length, double breadth) {
        this.length = length; // 'this' resolves name conflict
        this.breadth = breadth;
    }

    // Getter and Setter for length
    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    // Getter and Setter for breadth
    public double getBreadth() {
        return breadth;
    }

    public void setBreadth(double breadth) {
        this.breadth = breadth;
    }

    // Method to calculate area
    public double area() {
        return length * breadth;
    }

    // Method to calculate perimeter
    public double perimeter() {
        return 2 * (length + breadth);
    }

    // Method to display rectangle details
    public void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
        System.out.println("-------------------------");
    }

    // Main method inside Rectangle class
    public static void main(String[] args) {
        // Create rectangle objects
        Rectangle r1 = new Rectangle(5.0, 3.0);
        Rectangle r2 = new Rectangle(7.5, 4.5);

        // Display details of rectangles
        r1.displayDetails();
        r2.displayDetails();

        // Update dimensions using setters
        r1.setLength(6.0);
        r1.setBreadth(4.0);
        System.out.println("After updating dimensions of r1:");
        r1.displayDetails();
    }
}
