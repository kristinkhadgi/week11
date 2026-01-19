package week11;


public class Rice extends Crop {

    public Rice(double landArea) {
        super("Rice", "Monsoon", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 3.5;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 1500;
    }
}
