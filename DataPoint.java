package Java.Asistensi2;

public class DataPoint {
    private double xValue;
    private double targetValue;

    public DataPoint(double xValue, double targetValue) {
        this.xValue = xValue;
        this.targetValue = targetValue;
    }

    public double getXValue() {
        return xValue;
    }

    public double getTargetValue() {
        return targetValue;
    }
}
