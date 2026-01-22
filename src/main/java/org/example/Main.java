package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.util.Duration;

import org.example.model.Grid;
import org.example.neighborhood.MooreNeighborhood;
import org.example.neighborhood.VonNeumannNeighborhood;
import org.example.simulation.Simulator;
import org.example.ui.CompareSIRChartView;
import org.example.ui.GridView;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        int SIZE = 60;

        // Simulation parameters
        double pr = 0.05;  // probability of recovery per step
        double pi = 0.25;  // probability of infecting a neighbor
        int T = 40;        // immunity duration (in steps)

        // Single seed for reproducible comparison
        long seed = 12345L;

        // Identical initial conditions
        Grid gridVN = new Grid(SIZE);
        Grid gridMoore = new Grid(SIZE);

        int center = SIZE / 2;
        gridVN.infectAt(center, center);
        gridMoore.infectAt(center, center);

        Simulator simVN = new Simulator(
                gridVN, pr, pi, T,
                new VonNeumannNeighborhood(), seed
        );
        Simulator simMoore = new Simulator(
                gridMoore, pr, pi, T,
                new MooreNeighborhood(), seed
        );

        // Display the cellular automaton grid (Von Neumann only)
        GridView gridView = new GridView(SIZE, 10);
        gridView.draw(simVN.getGrid());

        // Comparison chart with 6 lines (S/I/R for both neighborhoods)
        CompareSIRChartView chart = new CompareSIRChartView();
        chart.setPrefWidth(750);

        // Initial data point at t = 0
        chart.addVonNeumann(simVN.countNow());
        chart.addMoore(simMoore.countNow());

        Timeline timeline = new Timeline(
                new KeyFrame(Duration.millis(80), e -> {
                    var resVN = simVN.tick();
                    var resMoore = simMoore.tick();

                    // Update grid visualization
                    gridView.draw(simVN.getGrid());

                    // Update comparison chart
                    chart.addVonNeumann(resVN);
                    chart.addMoore(resMoore);
                })
        );
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        HBox root = new HBox(10, gridView, chart);

        stage.setScene(new Scene(root));
        stage.setTitle("SIR comparison: Von Neumann vs Moore (6 lines)");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
