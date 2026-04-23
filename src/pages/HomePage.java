package pages;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class HomePage {

	public Node getView() {

		// root container (splits screen left/right)
		HBox root = new HBox();
		root.getStyleClass().add("home-layout");

		// =========================
		// LEFT SIDE (beige content)
		// =========================
		VBox leftPanel = new VBox(18);
		leftPanel.getStyleClass().add("home-page");

		leftPanel.setPrefWidth(510);
		leftPanel.setMinWidth(510);
		leftPanel.setMaxWidth(510);

		leftPanel.setPadding(new Insets(115, 22, 40, 15));

		Label title = new Label("Lorem Ipsum");
		title.getStyleClass().add("hero-title");

		VBox textBox = new VBox(16);
		textBox.setPadding(new Insets(0, 0, 0, 16));

		String[] lines = {
				"Lorem ipsum dolor sit amet consectetur adipiscing elit. Elit",
				"quisque faucibus ex sapien vitae pellentesque sem. Sem placerat",
				"in id cursus mi pretium tellus. Tellus duis convallis tempus leo eu",
				"aenean sed. Sed diam urna tempor pulvinar vivamus fringilla",
				"lacus. Lacus nec metus bibendum egestas iaculis massa nisl. Nisl",
				"malesuada lacinia integer nunc posuere ut hendrerit."
		};

		for (String line : lines) {
				Label textLine = new Label(line);
				textLine.getStyleClass().add("hero-text");
				textBox.getChildren().add(textLine);
		}

		leftPanel.getChildren().addAll(title, textBox);

		// =========================
		// RIGHT SIDE (image area)
		// =========================
		// RIGHT SIDE (image area)
		StackPane rightPanel = new StackPane();
		rightPanel.getStyleClass().add("home-image-panel");

		// 🔥 IMPORTANT FIXES
		rightPanel.setMaxWidth(Double.MAX_VALUE);
		HBox.setHgrow(rightPanel, javafx.scene.layout.Priority.ALWAYS);

		Image image = new Image("https://picsum.photos/id/15/600/800", true);

		ImageView imageView = new ImageView(image);
		imageView.setPreserveRatio(false);
		imageView.fitWidthProperty().bind(rightPanel.widthProperty());
		imageView.fitHeightProperty().bind(rightPanel.heightProperty());

		// add image to panel
		rightPanel.getChildren().add(imageView);

		// ADD BOTH SIDES
		root.getChildren().addAll(leftPanel, rightPanel);

		return root;
	}
}