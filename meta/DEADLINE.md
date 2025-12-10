# Deadline

Modify this file to satisfy a submission requirement related to the project
deadline. Please keep this file organized using Markdown. If you click on
this file in your GitHub repository website, then you will see that the
Markdown is transformed into nice-looking HTML.

## Part 1.1: App Description

> Please provide a friendly description of your app, including
> the primary functions available to users of the app. Be sure to
> describe exactly what APIs you are using and how they are connected
> in a meaningful way.

> **Also, include the GitHub `https` URL to your repository.**

    > My application takes a user input for the name of a country and then outputs the
    > current weather the capital of that country. The Open Meteo API that has the weather information
    > uses latitude and longitude to determine the weather, which explains the use for the first api
    > which is the RestCountries API. Since the RestCountries API might return more than one country
    > associated with whatever the user typed into the input box, I have it set so that it always chooses the first
    > one. For example if you type in United States, the capital and weather information will be for that of the US
    > Virgin Islands. If you wanted the US we live in, you would type in United States of America. So in otherwords,
    > you need to be specific with what you type in. The RestCountries and Open Meteo APIs are connected in a meaningful way because
    > the RestCountries API gives me coordinates for the capital of the country the user searched for, and the Open Meteo gives the
    > current weather for that capital city using the coordinates from the RestCountries API.
https://github.com/nrw39351/cs1302-api-app.git

## Part 1.2: APIs

> For each RESTful JSON API that your app uses (at least two are required),
> include an example URL for a typical request made by your app. If you
> need to include additional notes (e.g., regarding API keys or rate
> limits), then you can do that below the URL/URI. Placeholders for this
> information are provided below. If your app uses more than two RESTful
> JSON APIs, then include them with similar formatting.

### API 1

```
https://restcountries.com/v3.1/translation/canada?fields=capital,latlng
```

> Replace this line with notes (if needed) or remove it (if not needed).

### API 2

```
https://api.open-meteo.com/v1/forecast?latitude=60.0&longitude=-95.0&current_weather=true
```

> This API depends on coordinates in order to find the current weather.

## Part 2: New

> What is something new and/or exciting that you learned from working
> on this project?

I learned how to parse APIs and am now inspired to do this on my personal projects.

## Part 3: Retrospect

> If you could start the project over from scratch, what do
> you think might do differently and why?

For starters I would start earlier. I also wish I set up the project so that I stored
the different countries outputted by the restcountries API in an array and then gave the user
the option to cycle through the different countries and their capitals, instead of making them,
be specific with what they type in.
