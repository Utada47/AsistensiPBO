package Java.Asistensi2;

public abstract class Optimizer {

    protected double learningRate;

    public Optimizer(double learningRate) {
        this.learningRate = learningRate;
    }

    public abstract void updateParameters(
            RegressionModel model,
            GradientVector gradient);
}