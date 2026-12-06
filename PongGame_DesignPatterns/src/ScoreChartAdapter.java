import java.awt.*;
import java.awt.geom.Rectangle2D;

import org.jfree.chart.*;
import org.jfree.chart.plot.*;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.ui.TextAnchor;
import org.jfree.chart.axis.NumberAxis;
import org.jfree.chart.labels.*;
import org.jfree.data.category.DefaultCategoryDataset;

// ADAPTER PATTERN: adapts JFreeChart (Adaptee) to GameObject (Target)
public class ScoreChartAdapter implements GameObject {

    private JFreeChart externalChart;   // Adaptee
    private Score score;
    private DefaultCategoryDataset dataset;
    private Rectangle2D chartArea;
    private NumberAxis rangeAxis;

    public ScoreChartAdapter(Score score, int x, int y,
                             int width, int height) {

        this.score = score;
        dataset = new DefaultCategoryDataset();

        dataset.addValue(0, "Player 1", "Score");
        dataset.addValue(0, "Player 2", "Score");

        JFreeChart chart = ChartFactory.createBarChart(
            "Game Score", null, null, dataset,
            PlotOrientation.VERTICAL, true, false, false
        );

        externalChart = chart;
        chart.setBackgroundPaint(new Color(0, 0, 0, 0));

        CategoryPlot plot = chart.getCategoryPlot();
        plot.setBackgroundPaint(new Color(0, 0, 0, 0));
        plot.setBackgroundAlpha(0.0f);
        plot.setOutlineVisible(false);
        plot.setRangeGridlinePaint(new Color(70, 70, 70));

        // Dynamic range with 3 levels
        rangeAxis = (NumberAxis) plot.getRangeAxis();
        rangeAxis.setAutoRange(false);
        rangeAxis.setRange(0, 3);
        rangeAxis.setTickUnit(new org.jfree.chart.axis.NumberTickUnit(1.5));
        rangeAxis.setNumberFormatOverride(new java.text.DecimalFormat("0"));

        // Title and axis formatting
        chart.getTitle().setFont(new Font("Arial", Font.BOLD, 18));
        chart.getTitle().setPaint(Color.WHITE);

        plot.getDomainAxis().setTickLabelFont(
            new Font("Arial", Font.PLAIN, 12));
        plot.getDomainAxis().setTickLabelPaint(Color.WHITE);

        rangeAxis.setTickLabelFont(new Font("Arial", Font.PLAIN, 11));
        rangeAxis.setTickLabelPaint(Color.WHITE);

        // Legend
        chart.getLegend().setBackgroundPaint(new Color(0, 0, 0, 0));
        chart.getLegend().setItemPaint(Color.WHITE);

        // Bars and score labels
        BarRenderer renderer = (BarRenderer) plot.getRenderer();
        renderer.setSeriesPaint(0, new Color(40, 130, 255, 60));
        renderer.setSeriesPaint(1, new Color(255, 65, 75, 60));


        chartArea = new Rectangle2D.Double(10, y, width, height);
    }

    @Override
    public void move() {
        // Chart does not need movement
    }

    // Target method: draw(Graphics) -> Adaptee method: draw(Graphics2D, Rectangle2D)
    @Override
    public void draw(Graphics g) {

        dataset.setValue(score.player1, "Player 1", "Score");
        dataset.setValue(score.player2, "Player 2", "Score");

        int maxScore = Math.max(score.player1, score.player2);
        int upperLimit = Math.max(3, (int) Math.ceil(maxScore / 2.0) * 2);

        rangeAxis.setRange(0, upperLimit);
        rangeAxis.setTickUnit(
            new org.jfree.chart.axis.NumberTickUnit(upperLimit / 2.0));

        Graphics2D g2 = (Graphics2D) g.create();
        externalChart.draw(g2, chartArea);
        g2.dispose();
    }
}

