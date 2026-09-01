package br.com.alura.screenmatch.main;

import br.com.alura.screenmatch.model.*;
import br.com.alura.screenmatch.repository.SeriesRepository;
import br.com.alura.screenmatch.service.ApiConsumption;
import br.com.alura.screenmatch.service.ConvertData;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private final Scanner read = new Scanner(System.in);
    private final ApiConsumption consumption = new ApiConsumption();
    private final ConvertData converter = new ConvertData();
    private static final String ADDRESS = "https://www.omdbapi.com/?t=";
    private static final String API_KEY = System.getenv("OMDB_API_KEY");
    private List<SeriesData> seriesData = new ArrayList<>();
    private SeriesRepository seriesRepository;
    private List<Series> series = new ArrayList<>();
    private Optional<Series> seriesSearch;

    public Main(SeriesRepository seriesRepository) {
        this.seriesRepository = seriesRepository;
    }


    public void showMenu() {
        var option = -1;
        while (option != 0) {
            var menu = """
                    1 - Search for Series
                    2 - Search for Episodes
                    3 - List searched series
                    4 - Search series by title
                    5 - Search series by cast member
                    6 - Search Top 5 Series
                    7 - Search series by category
                    8 - Filter series
                    9 - Search episode by title part
                    10 - Search Top 5 episodes by series
                    11 - Search episodes from a date
                    
                    0 - Exit
                    """;

            System.out.println(menu);
            option = read.nextInt();
            read.nextLine();

            switch (option) {
                case 1:
                    searchSeriesWeb();
                    break;
                case 2:
                    searchEpisodeBySeries();
                    break;
                case 3:
                    listSearchedSeries();
                    break;
                case 4:
                    searchSeriesByTitle();
                    break;
                case 5:
                    searchSeriesByCastName();
                    break;
                case 6:
                    searchTop5Series();
                    break;
                case 7:
                    searchSeriesByCategory();
                    break;
                case 8:
                    findByTotalSeasonsLessThanEqualAndRatingGreaterThanEqual();
                    break;
                case 9:
                    searchEpisodesByTitleContaining();
                    break;
                case 10:
                    searchTop5EpisodesBySeries();
                    break;
                case 11:
                    searchEpisodesFromDate();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }




    private void searchSeriesWeb() {
        SeriesData data = getSeriesData();
        Series series = new Series(data);
        // seriesData.add(data);
        seriesRepository.save(series);
        System.out.println(data);
    }

    private SeriesData getSeriesData() {
        System.out.println("Type a series name for search: ");
        var seriesName = read.nextLine();
        var json = consumption.getData(ADDRESS + seriesName.replace(" ", "+") + "&apikey=" + API_KEY);
        SeriesData data = converter.getData(json, SeriesData.class);
        return data;
    }

    private void searchEpisodeBySeries() {
        listSearchedSeries();
        System.out.println("Enter the name of a series: ");
        var seriesName = read.nextLine();

        seriesSearch = seriesRepository.findByTitleContainingIgnoreCase(seriesName);

        if (seriesSearch.isPresent()) {

            var foundSeries = seriesSearch.get();
            List<SeasonData> seasons = new ArrayList<>();

            for (int i = 1; i <= foundSeries.getTotalSeasons(); i++) {
                var json = consumption.getData(ADDRESS + foundSeries.getTitle().replace(" ", "+") + "&Season=" + i + "&apikey=" + API_KEY);
                SeasonData seasonData = converter.getData(json, SeasonData.class);
                seasons.add(seasonData);
            }
            seasons.forEach(System.out::println);

            List<Episodes> episodes = seasons.stream()
                    .flatMap(d -> d.episodes().stream()
                            .map(e -> new Episodes(d.number(), e)))
                    .collect(Collectors.toList());
            foundSeries.setEpisodes(episodes);
            seriesRepository.save(foundSeries);
        } else {
            System.out.println("Series not found.");
        }
    }

    private void listSearchedSeries() {
        series = seriesRepository.findAll();
        series.stream()
                .sorted(Comparator.comparing(Series::getGenre))
                .forEach(System.out::println);
    }

    private void searchSeriesByTitle() {
        System.out.println("Enter the name of a series: ");
        var seriesName = read.nextLine();
        seriesSearch = seriesRepository.findByTitleContainingIgnoreCase(seriesName);

        if (seriesSearch.isPresent()) {
            System.out.println("Series data: " + seriesSearch.get());
        } else {
            System.out.println("Series not found.");
        }
    }

    private void searchSeriesByCastName() {
        System.out.println("Enter the name of a cast member: ");
        var actorsName = read.nextLine();
        System.out.println("Minimum rating: ");
        var rating = read.nextDouble();
        List<Series> foundSeries = seriesRepository.findByActorsContainingIgnoreCaseAndRatingGreaterThanEqual(actorsName, rating);
        System.out.println("Series featuring " + actorsName + ":");
        foundSeries.forEach(s ->
                System.out.println(s.getTitle() + " -> Rating: " + s.getRating())
        );
    }

    private void searchTop5Series() {
        List<Series> topSeries = seriesRepository.findTop5ByOrderByRatingDesc();
        topSeries.forEach(s ->
                System.out.println(s.getTitle() + " -> Rating: " + s.getRating())
        );
    }

    private void searchSeriesByCategory() {
        System.out.println("Which category/gender do you want to search for?");
        var categoryName = read.nextLine();
        Category category = Category.fromString(categoryName);
        List<Series> seriesByCategory = seriesRepository.findByGenre(category);
        System.out.println(category + " series");
        seriesByCategory.forEach(System.out::println);
    }

    private void findByTotalSeasonsLessThanEqualAndRatingGreaterThanEqual() {
        System.out.println("Filter series with up to how many seasons?");
        var totalSeasons = read.nextInt();
        read.nextLine();
        System.out.println("What should be the minimum rating?");
        var rating = read.nextDouble();
        read.nextLine();
        List<Series> seriesFilter = seriesRepository.seriesBySeasonAndRating(totalSeasons, rating);
        System.out.println("*** Filtered series ***");
        seriesFilter.forEach(s -> System.out.println(s.getTitle() + " - rating: " + s.getRating()));
    }

    private void searchEpisodesByTitleContaining() {
        System.out.println("Enter part of the episode title to search for: ");
        var titlePart = read.nextLine();
        List<Episodes> foundEpisodes = seriesRepository.episodesByTitlePart(titlePart);
        foundEpisodes.forEach(e ->
                System.out.printf("Series: %s - Season %s - Episode %s - %s\n",
                        e.getSeries().getTitle(), e.getSeason(), e.getNumber(), e.getTitle()));
    }

    private void searchTop5EpisodesBySeries() {
        searchSeriesByTitle();
        if (seriesSearch.isPresent()) {
            Series series = seriesSearch.get();
            List<Episodes> topEpisodes = seriesRepository.searchTop5EpisodesBySeries(series);
            topEpisodes.forEach(e ->
                    System.out.printf("Series: %s - Season %s - Episode %s - %s - %s\n",
                            e.getSeries().getTitle(), e.getSeason(), e.getNumber(), e.getTitle(), e.getRating()));
        }
    }

    private void searchEpisodesFromDate() {
        searchSeriesByTitle();
        if (seriesSearch.isPresent()){
            Series series = seriesSearch.get();
            System.out.println("Enter the release year limit: ");
            var releaseYear = read.nextInt();
            read.nextLine();

            List<Episodes> episodesYear = seriesRepository.episodesBySeriesAndYear(series, releaseYear);

            episodesYear.forEach(System.out::println);
        }
    }
}