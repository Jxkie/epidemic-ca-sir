package org.example.ui;

import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import org.example.simulation.StepResult;

public class CompareSIRChartView extends LineChart<Number, Number> {

    private final XYChart.Series<Number, Number> vnS = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> vnI = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> vnR = new XYChart.Series<>();

    private final XYChart.Series<Number, Number> moS = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> moI = new XYChart.Series<>();
    private final XYChart.Series<Number, Number> moR = new XYChart.Series<>();

    public CompareSIRChartView() {
        super(new NumberAxis(), new NumberAxis());

        setAnimated(false);
        setCreateSymbols(false);

        ((NumberAxis) getXAxis()).setLabel("t (step)");
        ((NumberAxis) getYAxis()).setLabel("Count");

        vnS.setName("VN: S(t)");
        vnI.setName("VN: I(t)");
        vnR.setName("VN: R(t)");

        moS.setName("Moore: S(t)");
        moI.setName("Moore: I(t)");
        moR.setName("Moore: R(t)");

        getData().addAll(vnS, vnI, vnR, moS, moI, moR);
    }

    public void reset() {
        vnS.getData().clear();
        vnI.getData().clear();
        vnR.getData().clear();
        moS.getData().clear();
        moI.getData().clear();
        moR.getData().clear();
    }

    public void addVonNeumann(StepResult res) {
        int t = res.step();
        vnS.getData().add(new XYChart.Data<>(t, res.s()));
        vnI.getData().add(new XYChart.Data<>(t, res.i()));
        vnR.getData().add(new XYChart.Data<>(t, res.r()));
    }

    public void addMoore(StepResult res) {
        int t = res.step();
        moS.getData().add(new XYChart.Data<>(t, res.s()));
        moI.getData().add(new XYChart.Data<>(t, res.i()));
        moR.getData().add(new XYChart.Data<>(t, res.r()));
    }
}
