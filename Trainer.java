package Java.Asistensi2;

public class Trainer {

    private LossFunction lossFunction;
    private Optimizer optimizer;

    public Trainer(
            LossFunction lossFunction,
            Optimizer optimizer) {

        this.lossFunction = lossFunction;
        this.optimizer = optimizer;
    }

    public void train(
            RegressionModel model,
            Dataset dataset,
            int epoch) {

        for(int i=0;i<epoch;i++) {

            GradientVector gradient =
                    lossFunction.calculateGradient(
                            model,
                            dataset);

            optimizer.updateParameters(
                    model,
                    gradient);

            double loss =
                    lossFunction.calculateLoss(
                            model,
                            dataset);

            System.out.println(
                    "Epoch " + (i+1)
                    + " Loss = "
                    + loss);
        }
    }
}