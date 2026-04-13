class Cylinder {
    double radius = 5, height = 10;

    void draw() {
        System.out.println("Drawing Cylinder");
    }

    void calculateArea() {
        double area = 2 * Math.PI * radius * (radius + height);
        System.out.println("Surface Area: " + area);
    }
}