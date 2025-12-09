package cs1302.api;

import com.google.gson.annotations.SerializedName;

import cs1302.api.CurrentWeather;

/**
 * Response class for the weather.
 */
public class WeatherResponse {

    @SerializedName("current_weather")
    CurrentWeather currentWeather;
}
