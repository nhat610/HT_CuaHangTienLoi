package custom_Gui;

import java.awt.Color;
import java.awt.Graphics2D;
import custom_Gui.BlankPlotChart;


public class ColumnChart extends Chart {
	@Override
	public void renderSeries(BlankPlotChart chart, Graphics2D g2, SeriesSize size, int index) {
	    // Lấy dữ liệu cần vẽ từ mô hình dữ liệu
	    double[] values = model.get(index).getValues();
	    
	    // Lấy kích thước và vị trí của biểu đồ
	    double width = size.getWidth();
	    double height = size.getHeight();
	    double x = size.getX();
	    double y = size.getY();
	    
	    // Tính toán kích thước và vị trí của mỗi cột dữ liệu
	    int barCount = values.length;
	    double barWidth = width / barCount;
	    
	    // Vẽ từng cột dữ liệu
	    for (int i = 0; i < barCount; i++) {
	        double barHeight = values[i] * height; // Chiều cao của cột
	        double barX = x + i * barWidth; // Vị trí x của cột
	        double barY = y + height - barHeight; // Vị trí y của cột
	        
	        // Vẽ cột dữ liệu
	        g2.setColor(legends.get(i).getColor()); // Màu sắc của cột
	        g2.fillRect((int) barX, (int) barY, (int) barWidth, (int) barHeight);
	    }
	}


    
}

