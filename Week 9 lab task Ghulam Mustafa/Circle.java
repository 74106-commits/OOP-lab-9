class Circle {
    double radius = 5;

    void draw() {
        System.out.println("Drawing Circle");
    }

    void calculateArea() {
        double area = Math.PI * radius * radius;
        System.out.println("Area: " + area);
    }
}