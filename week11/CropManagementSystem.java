package week11;



public class CropManagementSystem {

    public static void main(String[] args) {

        Crop[] crops = new Crop[3];
        crops[0] = new Rice(2);
        crops[1] = new Wheat(1.5);
        crops[2] = new Maize(1);

        for (Crop c : crops) {
            c.displayCropInfo();
            System.out.println("Estimated Yield: " + c.calculateYield() + " tons");
            System.out.println("Water Required: " + c.calculateWaterRequirement() + " liters");
            System.out.println("----------------------");
        }
    }
}
