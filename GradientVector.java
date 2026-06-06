package Java.Asistensi2;

import java.util.ArrayList;
import java.util.List;

public class GradientVector {

    private List<GradientComponent> gradients =
            new ArrayList<>();

    public void addGradientComponent(
            GradientComponent gradient) {

        gradients.add(gradient);
    }

    public List<GradientComponent> getGradients() {
        return gradients;
    }
}