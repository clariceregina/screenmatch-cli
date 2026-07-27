package br.com.alura.screenmatch.main;

import br.com.alura.screenmatch.model.EpisodeData;
import br.com.alura.screenmatch.model.Episodes;
import br.com.alura.screenmatch.model.SeasonData;
import br.com.alura.screenmatch.model.SeriesData;
import br.com.alura.screenmatch.service.ApiConsumption;
import br.com.alura.screenmatch.service.ConvertData;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Main {

    private final Scanner read = new Scanner(System.in);
    private final ApiConsumption consumption = new ApiConsumption();
    private final ConvertData converter = new ConvertData();
    private static final String ADDRESS = "https://www.omdbapi.com/?t=";
    private static final String API_KEY = System.getenv("OMDB_API_KEY");


    public void showMenu() {
        System.out.println("Enter a series name: ");
        var seriesTitle = read.nextLine();
        var json = consumption.getData(ADDRESS + seriesTitle.replace(" ", "+") + "&apikey=" + API_KEY);
        SeriesData data = converter.getData(json, SeriesData.class);
        System.out.println(data);

        List<SeasonData> seasons = new ArrayList<>();

        for (int i = 1; i <= data.totalSeasons(); i++) {
            json = consumption.getData(ADDRESS + seriesTitle.replace(" ", "+") + "&season=" + i + "&apikey=" + API_KEY);
            SeasonData seasonData = converter.getData(json, SeasonData.class);
            seasons.add(seasonData);
        }
        seasons.forEach(System.out::println);

//        for (int i = 0; i < data.totalSeasons(); i++) {
//            List<EpisodeData> seasonEpisodes = seasons.get(i).episodes();
//            for (int j = 0; j < seasonEpisodes.size(); j++) {
//                System.out.println(seasonEpisodes.get(j).title());
//            }
//        }

        seasons.forEach(s -> s.episodes().forEach(e -> System.out.println(e.title())));

        List<EpisodeData> episodeData = seasons.stream()
                .flatMap(t -> t.episodes().stream())
                .collect(Collectors.toList());

//        System.out.println("\nTop 10 episodes");
//        episodeData.stream()
//                .filter(e -> !e.rating().equalsIgnoreCase("N/A"))
//                .peek(e -> System.out.println("First filter (N/A) " + e))
//                .sorted(Comparator.comparing(EpisodeData::rating).reversed())
//                .peek(e -> System.out.println("Second filter (Sorted)" + e))
//                .limit(10)
//                .peek(e -> System.out.println("Third filter (Limit) " + e))
//                .map(e -> e.title().toUpperCase())
//                .peek(e -> System.out.println("Forth filter (Mapper) " + e))
//                .forEach(System.out::println);

        List<Episodes> episodes = seasons.stream()
                .flatMap(t -> t.episodes().stream()
                        .map(d -> new Episodes(t.number(), d))
                ).collect(Collectors.toList());

        episodes.forEach(System.out::println);

//        System.out.println("Type an episode snippet: ");
//        var titleSnippet = read.nextLine();
//        Optional<Episodes> searchedEpisode = episodes.stream()
//                .filter(e -> e.getTitle().toUpperCase().contains(titleSnippet.toUpperCase()))
//                .findFirst();
//        if (searchedEpisode.isPresent()) {
//            System.out.println("Episode found!");
//            System.out.println("Season: " + searchedEpisode.get().getSeason());
//        } else {
//            System.out.println("Episode not found!");
//        }


//        System.out.println("From what year do you want to see the episodes?");
//        var year = read.nextInt();
//        read.nextLine();
//
//        LocalDate searchDate = LocalDate.of(year, 1, 1);
//
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//        episodes.stream()
//                .filter(e -> e.getReleaseDate().isAfter(searchDate))
//                .sorted(Comparator.comparing(Episodes::getReleaseDate))
//                .forEach(e -> System.out.println(
//                        "Season: " + e.getSeason() + " Episode: " + e.getTitle() + " Release date: " + e.getReleaseDate().format(formatter)
//                ));

        Map<Integer, Double> ratingBySeason = episodes.stream()
                .filter(e -> e.getRating() > 0.0)
                .collect(Collectors.groupingBy(Episodes::getSeason,
                        Collectors.averagingDouble(Episodes::getRating)));
        System.out.println(ratingBySeason);

        DoubleSummaryStatistics statistics = episodes.stream()
                .filter(e -> e.getRating() > 0.0)
                .collect(Collectors.summarizingDouble(Episodes::getRating));
        System.out.println("Average: " + statistics.getAverage());
        System.out.println("Best episode: " + statistics.getMax());
        System.out.println("Worst episode: " + statistics.getMin());
        System.out.println("Quantity: " + statistics.getCount());
    }
}
