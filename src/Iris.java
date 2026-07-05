
public class Iris {

    private double[] dimensions;
    private String type;

    public Iris(double[] dimensions, String type) {
        this.dimensions = dimensions;
        this.type = type;
    }
    public Iris(double[] dimensions) {
        this.dimensions = dimensions;
        this.type = "";
    }

    public double[] getDimensions() {
        return dimensions;
    }

    public void setDimensions(double[] dimensions) {
        this.dimensions = dimensions;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
