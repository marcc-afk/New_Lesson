/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package new_lesson;

/**
 *
 * @author ALMEDA_CPE113
 */
public class New_Lesson {

    /**
     * @param args
     */
    public static void main(String[] args) {      

        System.out.println(" ENGINEERING DISTANCE AND SLOPE ANALYZER");

        
        EngineeringPoint pointA = new EngineeringPoint(3, 4);
        EngineeringPoint pointB = new EngineeringPoint(9, 12);
        EngineeringPoint pointC = new EngineeringPoint(3, 10);

        
        System.out.printf("\nPoint A: (%.2f, %.2f)%n",
                pointA.getX(), pointA.getY());

        System.out.printf("Point B: (%.2f, %.2f)%n",
                pointB.getX(), pointB.getY());

        System.out.printf("Point C: (%.2f, %.2f)%n",
                pointC.getX(), pointC.getY());

        
        System.out.println("\n--- Point A and Point B ---");

        System.out.printf("Distance: %.2f units%n",
                pointA.calculateDistance(pointB));

        double slopeAB = pointA.calculateSlope(pointB);

        if (Double.isNaN(slopeAB)) {
            System.out.println("Slope: Undefined");
        } else {
            System.out.printf("Slope: %.2f%n", slopeAB);
        }

        
        System.out.println("\n- Point A and Point C -");

        System.out.printf("Distance: %.2f units%n",
                pointA.calculateDistance(pointC));

        double slopeAC = pointA.calculateSlope(pointC);

        if (Double.isNaN(slopeAC)) {
            System.out.println("Slope: Undefined");
        } else {
            System.out.printf("Slope: %.2f%n", slopeAC);
        }

        
        System.out.println("\n- Point B and Point C -");

        System.out.printf("Distance: %.2f units%n",
                pointB.calculateDistance(pointC));

        double slopeBC = pointB.calculateSlope(pointC);

        if (Double.isNaN(slopeBC)) {
            System.out.println("Slope: Undefined");
        } else {
            System.out.printf("Slope: %.2f%n", slopeBC);
        }
    }
}

