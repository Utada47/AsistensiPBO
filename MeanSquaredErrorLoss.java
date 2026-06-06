package Java.Asistensi2;

public class MeanSquaredErrorLoss
        extends LossFunction {

    @Override
    public double calculateLoss(
            RegressionModel model,
            Dataset dataset) {

        double sum = 0;

        for(DataPoint dp :
                dataset.getAllData()) {

            double prediction =
                    model.predict(dp.getXValue());

            double error =
                    prediction -
                    dp.getTargetValue();

            sum += error * error;
        }

        return sum / dataset.size();
    }

    @Override
    public GradientVector calculateGradient(
            RegressionModel model,
            Dataset dataset) {

        GradientVector gv =
                new GradientVector();

        double dw = 0;
        double db = 0;

        for(DataPoint dp :
                dataset.getAllData()) {

            double x = dp.getXValue();
            double y = dp.getTargetValue();

            double prediction =
                    model.predict(x);

            double error =
                    prediction - y;

            dw += error * x;
            db += error;
        }

        dw *= 2.0 / dataset.size();
        db *= 2.0 / dataset.size();

        gv.addGradientComponent(
                new GradientComponent(
                        "w", dw));

        gv.addGradientComponent(
                new GradientComponent(
                        "b", db));

        return gv;
    }

    @Override
    public String getLossName() {
        return "MSE";
    }
}