package Java.Asistensi2;

public class GradientComponent {

    private String parameterName;
    private double derivativeValue;

    public GradientComponent(String parameterName,
                             double derivativeValue) {

        this.parameterName = parameterName;
        this.derivativeValue = derivativeValue;
    }

    public String getParameterName() {
        return parameterName;
    }

    public double getDerivativeValue() {
        return derivativeValue;
    }
}