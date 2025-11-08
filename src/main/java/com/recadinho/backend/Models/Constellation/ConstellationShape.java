package com.recadinho.backend.Models.Constellation;

import java.util.List;
import java.util.stream.Collectors;

public class ConstellationShape {

    public List<StarPosition> starPositions;

    public List<List<Integer>> lines;

    ConstellationShape(ConstellationEnum constellationEnum, int releasedMessages) {
        List<StarPosition> allStars = List.of();
        List<List<Integer>> allLines = List.of();

        switch (constellationEnum) {
            case ConstellationEnum.HEART:
                allStars = getHeartAllStars();

                allLines = getHeartAllLines();
                break;
            case ConstellationEnum.CUPIDHEART:
                allStars = getCupidHeartAllStars();

                allLines = getCupidHeartAllLines();
                break;
            case ConstellationEnum.CAT:
                allStars = getCatAllStars();

                allLines = getCatAllLines();
                break;

            case ConstellationEnum.TEAMO:
                allStars = getTeAmoAllStars();

                allLines = getTeAmoAllLines();
                break;  
        }

        this.starPositions = filterStarsByMessages(allStars, releasedMessages);
        this.lines = filterLinesByVisibleStars(allLines, releasedMessages);
    }

    public static List<List<Integer>> getTeAmoAllLines() {
        List<List<Integer>> allLines;
        allLines = List.of(
            List.of(0, 1), List.of(1, 2),
            List.of(1, 3), List.of(4, 5),
            List.of(4, 6), List.of(6, 7),
            List.of(6, 8), List.of(8, 9),
            List.of(10, 11), List.of(11, 12),
            List.of(11, 13), List.of(13, 14),
            List.of(10, 13), List.of(15, 16),
            List.of(15, 17), List.of(17, 18),
            List.of(18, 19), List.of(20, 21),
            List.of(21, 22), List.of(20, 23),
            List.of(22, 23)
        );
        return allLines;
    }

    public static List<StarPosition> getTeAmoAllStars() {
        List<StarPosition> allStars;
        allStars = List.of(
            new StarPosition("31.40%", "36.79%"),
            new StarPosition("40.34%", "36.79%"),
            new StarPosition("49.52%", "36.79%"),
            new StarPosition("40.34%", "47.38%"),
            new StarPosition("54.35%", "36.79%"),
            new StarPosition("66.43%", "36.79%"),
            new StarPosition("54.35%", "42.08%"),
            new StarPosition("66.43%", "42.08%"),
            new StarPosition("54.35%", "47.38%"),
            new StarPosition("66.43%", "47.38%"),
            new StarPosition("20.05%", "58.31%"),
            new StarPosition("14.01%", "65.77%"),
            new StarPosition("11.84%", "69.23%"),
            new StarPosition("25.36%", "65.77%"),
            new StarPosition("27.54%", "69.23%"),
            new StarPosition("34.54%", "58.31%"),
            new StarPosition("34.54%", "69.23%"),
            new StarPosition("47.54%", "69.23%"),
            new StarPosition("60.54%", "58.31%"),
            new StarPosition("60.54%", "69.23%"),
            new StarPosition("67.54%", "58.31%"),
            new StarPosition("77.54%", "61.54%"),
            new StarPosition("87.54%", "58.31%"),
            new StarPosition("77.54%", "69.23%")
        );
        return allStars;
    }

    public static List<List<Integer>> getCatAllLines() {
        List<List<Integer>> allLines;
        allLines = List.of(
            List.of(0, 1), List.of(1, 2),
            List.of(2, 3), List.of(3, 4),
            List.of(4, 5), List.of(5, 6),
            List.of(6, 7), List.of(7, 8),
            List.of(8, 9), List.of(8, 10),
            List.of(10, 11), List.of(11, 12),
            List.of(12, 13), List.of(12, 14),
            List.of(14, 15), List.of(15, 16),
            List.of(16, 17), List.of(17, 18),
            List.of(14, 17), List.of(18, 19),
            List.of(17, 20), List.of(20, 21),
            List.of(21, 22), List.of(22, 23),
            List.of(23, 24), List.of(24, 25),
            List.of(25, 26), List.of(26, 27),
            List.of(27, 28), List.of(28, 29),
            List.of(29, 30), List.of(30, 31),
            List.of(31, 32), List.of(32, 33),
            List.of(33, 34), List.of(34, 0)
        );
        return allLines;
    }

    public static List<StarPosition> getCatAllStars() {
        List<StarPosition> allStars;
        allStars = List.of(
            new StarPosition("68.27%", "15.80%"),
            new StarPosition("67.26%", "20.40%"),
            new StarPosition("73.10%", "26.72%"),
            new StarPosition("81.22%", "29.45%"),
            new StarPosition("69.54%", "30.17%"),
            new StarPosition("63.96%", "34.20%"),
            new StarPosition("74.37%", "38.94%"),
            new StarPosition("71.57%", "40.95%"),
            new StarPosition("57.36%", "38.36%"),
            new StarPosition("45.69%", "30.17%"),
            new StarPosition("65.48%", "44.25%"),
            new StarPosition("58.88%", "45.98%"),
            new StarPosition("52.03%", "43.10%"),
            new StarPosition("40.10%", "38.36%"),
            new StarPosition("51.27%", "53.02%"),
            new StarPosition("62.94%", "51.72%"),
            new StarPosition("62.44%", "54.74%"),
            new StarPosition("50.76%", "58.91%"),
            new StarPosition("43.15%", "52.16%"),
            new StarPosition("22.84%", "55.46%"),
            new StarPosition("54.57%", "63.94%"),
            new StarPosition("65.99%", "60.63%"),
            new StarPosition("69.29%", "63.51%"),
            new StarPosition("51.78%", "71.12%"),
            new StarPosition("36.80%", "70.40%"),
            new StarPosition("52.28%", "73.71%"),
            new StarPosition("67.26%", "69.25%"),
            new StarPosition("82.23%", "62.36%"),
            new StarPosition("88.83%", "63.94%"),
            new StarPosition("76.14%", "76.15%"),
            new StarPosition("44.42%", "79.31%"),
            new StarPosition("25.38%", "70.98%"),
            new StarPosition("8.88%", "59.20%"),
            new StarPosition("21.57%", "32.90%"),
            new StarPosition("58.38%", "18.68%")
        );
        return allStars;
    }

    public static List<List<Integer>> getCupidHeartAllLines() {
        List<List<Integer>> allLines;
        allLines = List.of(
            List.of(0, 1), List.of(1, 2),
            List.of(2, 3), List.of(3, 4),
            List.of(4, 5), List.of(5, 6),
            List.of(6, 7), List.of(7, 8),
            List.of(8, 9), List.of(9, 10),
            List.of(0, 10), List.of(11, 12),
            List.of(12, 13), List.of(12, 14),
            List.of(12, 15), List.of(15, 16),
            List.of(15, 17), List.of(15, 8),
            List.of(8, 18), List.of(4, 19),
            List.of(19, 20), List.of(19, 21)
        );
        return allLines;
    }

    public static List<StarPosition> getCupidHeartAllStars() {
        List<StarPosition> allStars;
        allStars = List.of(
            new StarPosition("42.58%","39.21%"),
            new StarPosition("19.53%", "30.58%"),
            new StarPosition("11.72%", "46.76%"),
            new StarPosition("25.39%", "63.67%"),
            new StarPosition("34.77%", "67.27%"),
            new StarPosition("46.88%", "72.66%"),
            new StarPosition("56.25%", "76.62%"),
            new StarPosition("69.53%", "57.55%"),
            new StarPosition("71.48%", "30.22%"),
            new StarPosition("53.91%", "23.38%"),
            new StarPosition("45.31%", "32.37%"),
            new StarPosition("89.06%", "16.55%"),
            new StarPosition("85.16%", "19.42%"),
            new StarPosition("85.55%", "13.67%"),
            new StarPosition("95.31%", "18.71%"),
            new StarPosition("81.64%", "22.66%"),
            new StarPosition("81.25%", "16.55%"),
            new StarPosition("90.23%", "21.58%"),
            new StarPosition("60.88%", "39.45%"),
            new StarPosition("24.22%", "83.09%"),
            new StarPosition("23.83%", "76.62%"),
            new StarPosition("32.42%", "78.78%")
        );
        return allStars;
    }

    public static List<List<Integer>> getHeartAllLines() {
        List<List<Integer>> allLines;
        allLines = List.of(
            List.of(0, 1), List.of(1, 2),
            List.of(0, 3), List.of(2, 4), 
            List.of(3, 5), List.of(4, 6),
            List.of(5, 7), List.of(6, 8), 
            List.of(7, 9), List.of(8, 9)  
        );
        return allLines;
    }

    public static List<StarPosition> getHeartAllStars() {
        List<StarPosition> allStars;
        allStars = List.of(
            new StarPosition("30%", "21.125%"),
            new StarPosition("50%", "28.625%"),
            new StarPosition("70%", "21.125%"),
            new StarPosition("12.5%", "33.625%"), 
            new StarPosition("87.5%", "33.625%"),
            new StarPosition("17.5%", "48.625%"),
            new StarPosition("82.5%", "48.625%"),
            new StarPosition("30%", "63.625%"),
            new StarPosition("70%", "63.625%"), 
            new StarPosition("50%", "78.625%")  
        );
        return allStars;
    }

    private List<StarPosition> filterStarsByMessages(List<StarPosition> allStars, int releasedMessages) {
        int starsToShow = Math.min(releasedMessages, allStars.size());
        return allStars.subList(0, starsToShow);
    }

    private List<List<Integer>> filterLinesByVisibleStars(List<List<Integer>> allLines, int visibleStarsCount) {
        return allLines.stream()
            .filter(line -> line.get(0) < visibleStarsCount && line.get(1) < visibleStarsCount)
            .collect(Collectors.toList());
    }

}
