/*
 * Netflix-like Frontend (JavaFX)
 * Single-file demo: Main.java
 * Notes:
 * - Requires Java 17+ and JavaFX 17+ (or matching versions).
 * - To run locally, download JavaFX SDK and add to module path or use an IDE (IntelliJ/Eclipse) with JavaFX support.
 * - This is a visual mockup inspired by Netflix — not an exact copy but closely resembles Netflix's layout: dark theme, top nav, hero banner, rows of posters.
 * - Replace image URLs with your own assets for offline use.
 */

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class Main extends Application {

    private static final String DARK_BG = "#141414";
    private static final String NAV_BG = "linear-gradient(to bottom, rgba(20,20,20,0.85), rgba(20,20,20,0.6))";

    @Override
    public void start(Stage primaryStage) {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + DARK_BG + ";");

        // Top navigation bar
        HBox topNav = buildTopNav();
        root.setTop(topNav);

        // Center content: Hero + rows inside a ScrollPane
        VBox center = new VBox();
        center.setSpacing(20);

        StackPane hero = buildHero();
        center.getChildren().add(hero);

        // Add multiple rows
        for (int i = 0; i < 6; i++) {
            center.getChildren().add(buildPosterRow("Popular on NetFlix - Row " + (i + 1), sampleImageUrls()));
        }

        ScrollPane scroll = new ScrollPane(center);
        scroll.setFitToWidth(true);
        scroll.setStyle("-fx-background: transparent; -fx-padding: 0;");
        root.setCenter(scroll);

        Scene scene = new Scene(root, 1200, 800);

        primaryStage.setTitle("NetFlix-style Frontend - JavaFX Demo");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private HBox buildTopNav() {
        HBox nav = new HBox();
        nav.setPadding(new Insets(12, 24, 12, 24));
        nav.setSpacing(20);
        nav.setAlignment(Pos.CENTER_LEFT);
        nav.setStyle("-fx-background-color: rgba(20,20,20,0.7); -fx-border-color: transparent; -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.4), 5, 0, 0, 2);");

        Label logo = new Label("NETFLIX");
        logo.setTextFill(Color.web("#E50914"));
        logo.setFont(Font.font("Arial", FontWeight.BOLD, 28));

        HBox menu = new HBox();
        menu.setSpacing(12);
        menu.setAlignment(Pos.CENTER_LEFT);
        Label home = navItem("Home");
        Label tv = navItem("TV Shows");
        Label movies = navItem("Movies");
        Label newn = navItem("New & Popular");
        Label mylist = navItem("My List");
        menu.getChildren().addAll(home, tv, movies, newn, mylist);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        HBox right = new HBox();
        right.setSpacing(10);
        right.setAlignment(Pos.CENTER_RIGHT);

        TextField search = new TextField();
        search.setPromptText("Titles, people, genres");
        search.setPrefWidth(240);
        search.setStyle("-fx-background-radius: 4; -fx-prompt-text-fill: #9a9a9a; -fx-background-color: rgba(255,255,255,0.06); -fx-text-fill: white; -fx-border-color: transparent; -fx-padding: 6 8 6 8;");

        Label kids = navItem("Kids");
        Label bell = navItem("🔔");
        ImageView avatar = new ImageView(new Image("https://upload.wikimedia.org/wikipedia/commons/0/0b/Netflix-avatar.png", 34, 34, true, true));
        avatar.setSmooth(true);

        right.getChildren().addAll(search, kids, bell, avatar);

        nav.getChildren().addAll(logo, menu, spacer, right);
        return nav;
    }

    private Label navItem(String text) {
        Label lbl = new Label(text);
        lbl.setTextFill(Color.web("#e6e6e6"));
        lbl.setFont(Font.font("System", 14));
        lbl.setOnMouseEntered(e -> lbl.setStyle("-fx-underline: true; -fx-cursor: hand;"));
        lbl.setOnMouseExited(e -> lbl.setStyle("-fx-underline: false;"));
        return lbl;
    }

    private StackPane buildHero() {
        StackPane hero = new StackPane();
        hero.setPrefHeight(420);
        hero.setStyle("-fx-background-color: linear-gradient(to bottom, rgba(0,0,0,0.0), rgba(20,20,20,1.0));");

        // Background image
        Image bg = new Image("https://images.unsplash.com/photo-1524985069026-dd778a71c7b4?auto=format&fit=crop&w=1600&q=80", 1600, 420, true, true, true);
        ImageView bgView = new ImageView(bg);
        bgView.setFitHeight(420);
        bgView.setFitWidth(1200);
        bgView.setOpacity(0.45);

        VBox overlay = new VBox();
        overlay.setAlignment(Pos.BOTTOM_LEFT);
        overlay.setPadding(new Insets(24));
        overlay.setSpacing(12);

        Label title = new Label("Epic Story — A JavaFX Showcase");
        title.setTextFill(Color.WHITE);
        title.setFont(Font.font("System", FontWeight.BOLD, 32));

        Label desc = new Label("A captivating description. Add more text to make it dramatic and beautiful — just like a hero banner.");
        desc.setTextFill(Color.web("#dddddd"));
        desc.setWrapText(true);
        desc.setMaxWidth(720);
        desc.setFont(Font.font(14));

        HBox buttons = new HBox();
        buttons.setSpacing(10);

        Button play = new Button("▶ Play");
        play.setStyle("-fx-background-color: white; -fx-text-fill: black; -fx-font-weight: bold; -fx-padding: 8 18 8 18; -fx-background-radius: 4;");
        Button myList = new Button("+ My List");
        myList.setStyle("-fx-background-color: rgba(255,255,255,0.12); -fx-text-fill: white; -fx-padding: 8 16 8 16; -fx-background-radius: 4; -fx-border-color: transparent;");

        buttons.getChildren().addAll(play, myList);

        overlay.getChildren().addAll(title, desc, buttons);

        hero.getChildren().addAll(bgView, overlay);
        StackPane.setAlignment(overlay, Pos.CENTER_LEFT);
        return hero;
    }

    private VBox buildPosterRow(String rowTitle, List<String> imageUrls) {
        VBox row = new VBox();
        row.setSpacing(8);
        row.setPadding(new Insets(0, 18, 0, 18));

        Label title = new Label(rowTitle);
        title.setTextFill(Color.web("#e6e6e6"));
        title.setFont(Font.font("System", FontWeight.BOLD, 18));

        HBox posters = new HBox();
        posters.setSpacing(8);

        for (String url : imageUrls) {
            StackPane card = posterCard(url);
            posters.getChildren().add(card);
        }

        ScrollPane rowScroll = new ScrollPane(posters);
        rowScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rowScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        rowScroll.setFitToHeight(true);
        rowScroll.setPrefHeight(200);
        rowScroll.setStyle("-fx-background-color: transparent; -fx-padding: 8 0 8 0;");

        row.getChildren().addAll(title, rowScroll);
        return row;
    }

    private StackPane posterCard(String imageUrl) {
        StackPane card = new StackPane();
        card.setPrefSize(140, 200);

        ImageView poster = new ImageView();
        try {
            Image img = new Image(imageUrl, 140, 200, true, true, true);
            poster.setImage(img);
        } catch (Exception e) {
            // fallback rectangle if image fails
            poster.setImage(new Image("https://via.placeholder.com/140x200.png?text=Poster" , 140, 200, true, true));
        }

        poster.setStyle("-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 10, 0, 0, 2);");

        Label hoverPlay = new Label("▶");
        hoverPlay.setTextFill(Color.WHITE);
        hoverPlay.setStyle("-fx-font-size: 28; -fx-opacity: 0.0; -fx-background-color: rgba(0,0,0,0.5); -fx-background-radius: 50%; -fx-padding: 8;");

        card.getChildren().addAll(poster, hoverPlay);
        card.setOnMouseEntered((MouseEvent e) -> hoverPlay.setStyle("-fx-font-size: 28; -fx-opacity: 1.0; -fx-background-color: rgba(0,0,0,0.5); -fx-background-radius: 50%; -fx-padding: 8; -fx-cursor: hand;"));
        card.setOnMouseExited((MouseEvent e) -> hoverPlay.setStyle("-fx-font-size: 28; -fx-opacity: 0.0; -fx-background-color: rgba(0,0,0,0.5); -fx-background-radius: 50%; -fx-padding: 8;"));

        return card;
    }

    private List<String> sampleImageUrls() {
        List<String> urls = new ArrayList<>();
        // Using Unsplash sample images. Replace with your own assets for a polished look.
        urls.add("https://images.unsplash.com/photo-1524985069026-dd778a71c7b4?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1505682634904-d7c2a18f8a5e?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1542204637-8b6a8a0b1b7d?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1542204165-5c5a3f7c2c3b?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1517604931442-7d6d4f8b8f1e?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1504384308090-c894fdcc538d?auto=format&fit=crop&w=500&q=60");
        urls.add("https://images.unsplash.com/photo-1517602302552-471fe67acf66?auto=format&fit=crop&w=500&q=60");
        return urls;
    }

    public static void main(String[] args) {
        launch(args);
    }
}

