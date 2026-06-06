package Java.Asistensi2;

public abstract class LossFunction {

    public abstract double calculateLoss(
            RegressionModel model,
            Dataset dataset);

    public abstract GradientVector calculateGradient(
            RegressionModel model,
            Dataset dataset);

    public abstract String getLossName();
}