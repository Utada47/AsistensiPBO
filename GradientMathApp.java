package Java.Asistensi2;

public class GradientMathApp {

    public static void main(String[] args) {

        Dataset dataset = new Dataset();

        dataset.addDataPoint(
                new DataPoint(1,3));

        dataset.addDataPoint(
                new DataPoint(2,5));

        dataset.addDataPoint(
                new DataPoint(3,7));

        dataset.addDataPoint(
                new DataPoint(4,9));

        LinearRegressionModel model =
                new LinearRegressionModel(
                        0,0);

        LossFunction loss =
                new MeanSquaredErrorLoss();

        Optimizer optimizer =
                new GradientDescentOptimizer(
                        0.01);

        Trainer trainer =
                new Trainer(
                        loss,
                        optimizer);

        trainer.train(
                model,
                dataset,
                1000);

        System.out.println(
                "\nModel Akhir:");

        model.display();
    }
}