package Java.Asistensi2;

import java.util.ArrayList;
import java.util.List;

public abstract class RegressionModel
        implements Predictable, Displayable {

    protected List<Parameter> parameters =
            new ArrayList<>();

    public List<Parameter> getParameters() {
        return parameters;
    }

    public void updateParameter(String name,
                                double value) {

        for(Parameter p : parameters) {
            if(p.getName().equals(name)) {
                p.setValue(value);
                return;
            }
        }
    }

    public abstract String getModelEquation();
}