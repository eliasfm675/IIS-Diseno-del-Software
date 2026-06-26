package slides.layout;

import slides.content.Placeholder;
import slides.ui.Canvas;

public class LayoutColumns extends LayoutAbstract {

	@Override
	public void show(Canvas canvas) {
		 canvas.drawLine("┌────┬────┬─   ───┐");
	        canvas.drawLine("│    │    │       │");
	        canvas.drawLine("│    │    │  ...  │");
	        canvas.drawLine("│    │    │       │");
	        canvas.drawLine("│    │    │       │");
	        canvas.drawLine("└────┴────┴─   ───┘");        
	        for (Placeholder each : this.getPlaceholders()) {
	            canvas.drawLine("Dibujando en: " + this.getPosition(each) + "...");
	            each.paint(canvas);
	        }

	}

	@Override
	public String toString() {
		return "Layout Columns";
	}



}
