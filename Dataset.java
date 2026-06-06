package Java.Asistensi2;

import java.util.ArrayList;
import java.util.List;

public class Dataset {

    private List<DataPoint> dataPoints;

    public Dataset() {
        dataPoints = new ArrayList<>();
    }

    public void addDataPoint(DataPoint dataPoint) {
        dataPoints.add(dataPoint);
    }

    public List<DataPoint> getAllData() {
        return dataPoints;
    }

    public int size() {
        return dataPoints.size();
    }
}
