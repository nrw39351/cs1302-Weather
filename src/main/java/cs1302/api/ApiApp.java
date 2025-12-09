package cs1302.api;

import java.net.http.HttpClient;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;

import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import java.net.http.HttpRequest;
import java.nio.charset.StandardCharsets;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;
import java.util.LinkedHashSet;
import java.util.Iterator;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Alert;

import javafx.scene.layout.BorderPane;
import javafx.application.Application;
import javafx.scene.control.TextField;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.layout.TilePane;
import javafx.application.Platform;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.stage.Stage;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;



/**
 * REPLACE WITH NON-SHOUTING DESCRIPTION OF YOUR APP.
 */
public class ApiApp extends Application {
    Stage stage;
    Scene scene;
    VBox root;

    //Search Bar
    HBox searchBox;
    TextField countryInput;
    Button searchButton;

    //Country Info
    HBox weatherSection;
    VBox countryInfo;
    Label countryLabel;
    Label capitalLabel;
    Label coordsLabel;

    //weather info
    VBox weatherInfo;
    Label tempLabel;
    Label windLabel;
    Label humidityLabel;





    /**
     * Constructs an {@code ApiApp} object. This default (i.e., no argument)
     * constructor is executed in Step 2 of the JavaFX Application Life-Cycle.
     */
    public ApiApp() {
        root = new VBox();
        countryInput = new TextField("Please enter a country");
        searchButton = new Button("Search");



        //Country info
        countryLabel = new Label("Country: ");
        capitalLabel = new Label("Capital: ");
        coordsLabel = new Label("Coordinates: ");
        countryInfo = new VBox(countryLabel, capitalLabel, coordsLabel);


        //Weather info
        tempLabel = new Label("Temperature: ");
        windLabel = new Label("Wind: ");
        humidityLabel = new Label("Humidity: ");


        //weatherSection.getChildren().addAll(countryInfo, weatherInfo);

        //root.getChildren().addAll(searchBox, countryInfo);


    } // ApiApp

    @Override
    public void init() {
        searchBox = new HBox(countryInput, searchButton);
        countryInfo = new VBox(countryLabel, capitalLabel, coordsLabel);
        weatherInfo = new VBox(tempLabel, windLabel, humidityLabel);
        weatherSection = new HBox(countryInfo, weatherInfo);

    }

    /** {@inheritDoc} */
    @Override
    public void start(Stage stage) {
        root.getChildren().addAll(searchBox, weatherSection);
        this.stage = stage;

        // demonstrate how to load local asset using "file:resources/"
        Image bannerImage = new Image("file:resources/readme-banner.png");
        ImageView banner = new ImageView(bannerImage);
        banner.setPreserveRatio(true);
        banner.setFitWidth(640);

        searchButton.setOnAction(event -> searchAction());

        // some labels to display information
        Label notice = new Label("Modify the starter code to suit your needs.");

        // setup scene

        //root.getChildren().addAll(banner, notice);
        scene = new Scene(root);

        // setup stage
        stage.setTitle("ApiApp!");
        stage.setScene(scene);
        stage.setOnCloseRequest(event -> Platform.exit());
        stage.sizeToScene();
        stage.show();

    } // start

    /**
     * TBW.
     */
    public void searchAction() {


    }

} // ApiApp
