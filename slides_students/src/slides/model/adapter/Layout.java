package slides.model.adapter;

import java.util.List;

import slides.content.Placeholder;
import slides.ui.Canvas;

public interface Layout {
	void show(Canvas canvas);
	String getPosition(Placeholder placeholder);
	List<Placeholder> getPlaceholders();
	void addPlaceholder(String position, Placeholder placeholder) ;
}
