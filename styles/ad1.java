 
 import java.util.Scanner;
 abstract class plaineFigure{
    abstract void  display();
}



 interface calcArea{
    final double pi=3.14;
   abstract  double calculatearea();
}


 class circle extends plaineFigure implements calcArea {
double radius;
      
    public circle(double radius) {
        this.radius = radius;
    }

    @Override
    void display() {
        System.out.println("Circle with radius: " + radius);
       
    }

    @Override
    public double calculatearea() {
        double area = pi * radius  * radius; 
        
        System.out.println("Area of the circle: " + area);
        return area;
    }
 }

 
 
 class testclass{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);

      System.out.println("Enter radius: ");
        double radius=scanner.nextDouble();
        circle c=new circle(radius);
        circle op=new circle(6);
        op.display();

        c.display();
        c.calculatearea();
    }
 }
    
    
