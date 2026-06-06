package Java.Asistensi2;

public class GradientDescentOptimizer
        extends Optimizer {

    public GradientDescentOptimizer(
            double learningRate) {

        super(learningRate);
    }

    @Override
    public void updateParameters(
            RegressionModel model,
            GradientVector gradient) {

        for(GradientComponent gc :
                gradient.getGradients()) {

            for(Parameter p :
                    model.getParameters()) {

                if(p.getName().equals(
                        gc.getParameterName())) {

                    double newValue =
                            p.getValue()
                            - learningRate
                            * gc.getDerivativeValue();

                    p.setValue(newValue);
                }
            }
        }
    }
}