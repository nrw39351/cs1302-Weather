package cs1302.api;

import com.google.gson.annotations.SerializedName;

import cs1302.api.CurrentWeather;
import cs1302.api.CurrentWeatherUnits;

/**
 * Response class for the weather.
 */
public class WeatherResponse {

    @SerializedName("current_weather")
    CurrentWeather currentWeather;

    @SerializedName("current_weather_units")
    CurrentWeatherUnits currentWeatherUnits;
}
