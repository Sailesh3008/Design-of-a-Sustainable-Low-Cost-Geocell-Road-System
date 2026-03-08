import java.util.Scanner;
public class GeocellRoadSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("====================================");
        System.out.println(" GEOCELL ROAD DESIGN SYSTEM ");
        System.out.println(" Sustainable Low Cost Road Model ");
        System.out.println("====================================");
        System.out.println("\nEnter Soil Details");
        System.out.print("Enter CBR Value: ");
        double CBR = sc.nextDouble();
        System.out.print("Enter Moisture Content: ");
        double moisture = sc.nextDouble();
        System.out.print("Soil Type (1=Clay, 2=Silt, 3=Sand): ");
        int soil = sc.nextInt();
        System.out.print("Traffic Level (1=Low, 2=Medium, 3=High): ");
        int traffic = sc.nextInt();
        System.out.println("\n------ ANALYSIS RESULT ------");
        boolean geocellRequired = false;
        if (CBR <= 4 || soil == 1) {
            geocellRequired = true;
        }
        if (geocellRequired) {
            System.out.println("Geocell Reinforcement Required");
        } else {
            System.out.println("Normal Road Structure is Enough");
        }
        int thickness;
        if (CBR < 3) {
            thickness = 300;
        } 
        else if (CBR < 5) {
            thickness = 250;
        } 
        else if (CBR < 8) {
            thickness = 200;
        } 
        else {
            thickness = 150;
        }
        if (traffic == 3) {
            thickness += 50;
        }
        System.out.println("Recommended Base Thickness: " + thickness + " mm");
        System.out.println("\n------ COST ANALYSIS ------");
        System.out.print("Enter Normal Road Cost per km: ");
        double normalCost = sc.nextDouble();
        System.out.print("Enter Geocell Road Cost per km: ");
        double geocellCost = sc.nextDouble();
        double saving = normalCost - geocellCost;
        double percentage = (saving / normalCost) * 100;
        System.out.println("Cost Saving: " + saving);
        System.out.println("Saving Percentage: " + percentage + "%");
        System.out.println("\n------ SUSTAINABILITY REPORT ------");
        double aggregateSaved = thickness * 0.2;
        double carbonReduction = aggregateSaved * 0.5;
        System.out.println("Aggregate Material Saved: " + aggregateSaved + " units");
        System.out.println("Estimated Carbon Reduction: " + carbonReduction + " kg");
        System.out.println("\nSystem Analysis Completed");
        System.out.println("Geocell Road System Improves Soil Stability and Reduces Construction Cost");
        sc.close();
    }
}
