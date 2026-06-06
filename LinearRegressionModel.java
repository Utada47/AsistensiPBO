package Java.Asistensi2;

public class LinearRegressionModel
        extends RegressionModel {

    private Parameter w;
    private Parameter b;

    public LinearRegressionModel(double w,
                                 double b) {

        this.w = new Parameter("w", w);
        this.b = new Parameter("b", b);

        parameters.add(this.w);
        parameters.add(this.b);
    }

    @Override
    public double predict(double x) {
        return w.getValue() * x + b.getValue();
    }

    @Override
    public String getModelEquation() {
        return "y = " +
                w.getValue() +
                "x + " +
                b.getValue();
    }

    @Override
    public void display() {
        System.out.println(getModelEquation());
    }
}