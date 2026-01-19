package week11;



public class Wheat extends Crop {

    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 2.5;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 800;
    }
}
