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
import java.text.DecimalFormat;
import javafx.scene.layout.Priority;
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
import cs1302.api.Countries;
import cs1302.api.Country;
import cs1302.api.WeatherResponse;
import cs1302.api.CurrentWeather;
import cs1302.api.CurrentWeatherUnits;
import cs1302.api.Name;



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
    VBox weatherSection;
    VBox countryInfo;
    Label countryLabel;
    Label capitalLabel;
    Label coordsLabel;

    //weather info
    VBox weatherInfo;
    Label tempLabel;
    Label windLabel;
    Label humidityLabel;

    //Extra vars
    String countryName;
    String capital;
    double lat;
    double lon;



    private static final String WEATHER_API = "https://api.open-meteo.com/v1/forecast?";

    private static final String COUNTRIES_API = "https://restcountries.com/v3.1/translation";

    /** HTTP client. */
    public static final HttpClient HTTP_CLIENT = HttpClient.newBuilder()
        .version(HttpClient.Version.HTTP_2)           // uses HTTP protocol version 2 where possible
        .followRedirects(HttpClient.Redirect.NORMAL)  // always redirects, except from HTTPS to HTTP
        .build();                                     // builds and returns a HttpClient object

    /** Google {@code Gson} object for parsing JSON-formatted strings. */
    public static Gson GSON = new GsonBuilder()
        .setPrettyPrinting()                          // enable nice output when printing
        .create();                                    // builds and returns a Gson object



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
        weatherSection = new VBox(countryInfo, weatherInfo);

        searchBox.setHgrow(countryInput, Priority.ALWAYS);
        searchBox.setMaxWidth(Double.MAX_VALUE);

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
     * Main method for the search button action, calls the method to start
     * the API searches.
     */
    public void searchAction() {
        String term = URLEncoder.encode(countryInput.getText(), StandardCharsets.UTF_8);
        term = term.replace("+", "%20");
        String query = "/" + term + "?fields=name,capital,latlng";
        String countriesUri = COUNTRIES_API + query;
        countryApiSearch(countriesUri);

    }


    /**
     * Searches the RestCountries API.
     * @param uri
     */
    public void countryApiSearch(String uri) {
        try {
            System.out.println(uri);
            //build request
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .build();
            //Send request / recieve response
            HttpResponse<String> response = HTTP_CLIENT
                .send(request, BodyHandlers.ofString());
            // ensure the request is okay
            if (response.statusCode() != 200) {
                throw new IOException(response.toString());
            } //if

            //get request body (the content we requested)
            String jsonString = response.body();
            //System.out.println(uri);
            System.out.println(jsonString.trim());
            Country[] countries = GSON
                .<Country[]>fromJson(jsonString, Country[].class);
            //System.out.println(GSON.toJson(itunesResponse));
            apiBridge(countries);
        } catch (IOException | InterruptedException e) {
            //System.err.println(e);
            //e.printStackTrace();
            Alert alert = new Alert(AlertType.ERROR,
                "The country you typed in is not in the API, please try again");
            alert.showAndWait();
        }


    }

    /**
     * Bridge method between two API search methods for readability.
     * @param countries
     */
    public void apiBridge(Country[] countries) {
        if (countries == null || countries.length == 0) {
            Alert alert = new Alert(AlertType.ERROR, "Something went wrong, try again.");
            alert.showAndWait();
        } else {
            System.out.println("progress");
            Country country = countries[0];
            this.lat = country.latlng[0];
            this.lon = country.latlng[1];
            this.capital = country.capital[0];
            this.countryName = country.name.common;

            String field = "latitude=" + lat + "&longitude=" + lon + "&current_weather=true";
            String uri = WEATHER_API + field;

            weatherApiSearch(uri);
        }
    }

    /**
     * Searches the Open Meteo API.
     * @param uri
     */
    public void weatherApiSearch(String uri) {
        try {
            //build request
            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(uri))
                .build();
            //Send request / recieve response
            HttpResponse<String> response = HTTP_CLIENT
                .send(request, BodyHandlers.ofString());
            // ensure the request is okay
            if (response.statusCode() != 200) {
                throw new IOException(response.toString());
            } //if

            //get request body (the content we requested)
            String jsonString = response.body();
            System.out.println(uri);
            System.out.println(jsonString.trim());
            WeatherResponse weatherResponse = GSON
                .fromJson(jsonString, WeatherResponse.class);
            System.out.println(GSON.toJson(weatherResponse));
            changeScene(weatherResponse);

        } catch (IOException | InterruptedException e) {
            //System.err.println(e);
            //e.printStackTrace();
            Alert alert = new Alert(AlertType.ERROR,
                "The country you typed in is not in the API, please try again");
            alert.showAndWait();
        }
    }

    /**
     * Changes all the scene components with the new input.
     * @param weatherResponse
     */
    public void changeScene(WeatherResponse weatherResponse) {
        CurrentWeather currentWeather = weatherResponse.currentWeather;
        CurrentWeatherUnits weatherUnits = weatherResponse.currentWeatherUnits;
        DecimalFormat df = new DecimalFormat("0.00");

        countryLabel.setText("Country:    " + countryName);
        capitalLabel.setText("Capital:    " + capital);
        coordsLabel.setText("Coordinates: " + df.format(lat) + "/" + df.format(lon));
        tempLabel.setText("Temperature:  " + currentWeather.temperature +
            " " + weatherUnits.temperature);
        windLabel.setText("Windspeed:     " + currentWeather.windspeed +
            " " + weatherUnits.windspeed);
        humidityLabel.setText("Wind Direction: " + currentWeather.winddirection + "°");
        stage.sizeToScene();

    }

} // ApiApp
