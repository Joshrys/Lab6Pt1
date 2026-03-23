import java.util.Scanner;
/**
 * Allows creation and manipulation of a triangle object including its name, base, 
 * and height
 *
 * @author Joshua Rysedorph, jrysedorph@student.sdccd.edu
 * @version V1.0
 * @since 3/23/2026
 */
public class Triangle
{
    private double base, height;
    private String name;
    
    /**
     * Default constructor for objects of class Triangle
     */
    public Triangle() {
        name = "Unknown";
        base = 0.0;
        height = 0.0;
    }
    
    /**
     * Paramaterized constructor for Triangle objects
     * 
     * @param inName name for the triangle
     * @param inBase base of the triangle
     * @param inHeight height of the triangle
     */
    public Triangle( String inName, double inBase, double inHeight) {
        name = inName;
        base = inBase;
        height = inHeight;
    }

    /**
     * Writes to the terminal a triangle object's name, base, height, and area
     */
    public void writeOutput() {
        System.out.println("Triangle name is: " + this.name);
        System.out.println("Triangle base is: " + this.base);
        System.out.println("Triangle height is: " + this.height);
        System.out.printf("Triangle area is: %.1f\n\n", this.getArea());
    }
    
    /**
     * Reads from user input a triangle object's name, base, and height
     */
    public void readInput() {
        Scanner userIn = new Scanner(System.in);
        
        System.out.print("What is the triangle's name: ");
        name = userIn.next();
        System.out.print("What is the triangle's base: ");
        base = userIn.nextDouble();
        System.out.print("What is the triangle's height: ");
        height = userIn.nextDouble();
        System.out.println();
    }
    
    /**
     * Method for changing name of a triangle object
     *
     * @param  newName  new name for the triangle
     */
    public void setName(String newName) {
        name = newName;        
    }
    
    /**
     * Method for changing the base of a triangle object
     *
     * @param  newBase  new base for the triangle
     */
    public void setBase(double newBase) {
        base = newBase;        
    }
    
    /**
     * Method for changing the height of a triangle object
     *
     * @param  newHeight  new height for the triangle
     */
    public void setHeight(double newHeight) {
        height = newHeight;        
    }
    
    /**
     * Method for finding the area of a triangle object
     *
     * @return  area of the triangle, unformatted
     */
    private double getArea() {
        double area;
        area = (this.height * this.base) / 2;
        return area;
    }
}
