package com.recadinho.backend.Models;

import java.time.LocalDateTime;
import java.util.List;

import com.recadinho.backend.Models.Constellation.ConstellationEnum;
import com.recadinho.backend.Models.Constellation.ConstellationShape;
import com.recadinho.backend.Models.Constellation.StarPosition;

public class NewStarDTO {
    
    private String message;
    private StarPosition position;
    private List<List<Integer>> connections;
    private LocalDateTime nextRequestMessageDate;
    private boolean finished;

    public NewStarDTO(String message, int releasedMessages, LocalDateTime nextRequestMessageDate, ConstellationEnum type, boolean finished) {
        this.message = message;
        this.position = getStarPosition(type, releasedMessages);
        this.connections = getStarConnections(type, releasedMessages);
        this.nextRequestMessageDate = nextRequestMessageDate;
        this.finished = finished;
    }

    private StarPosition getStarPosition(ConstellationEnum constellationEnum, int releasedMessages) {
        StarPosition starPosition = null;

        switch (constellationEnum) {
            case ConstellationEnum.HEART:
                starPosition = ConstellationShape.getHeartAllStars().get(releasedMessages - 1);
                break;
            case ConstellationEnum.CUPIDHEART:
                starPosition = ConstellationShape.getCupidHeartAllStars().get(releasedMessages - 1);
                break;
            case ConstellationEnum.CAT:
                starPosition = ConstellationShape.getCatAllStars().get(releasedMessages - 1);
                break;

            case ConstellationEnum.TEAMO:
                starPosition = ConstellationShape.getTeAmoAllStars().get(releasedMessages - 1);
                break;  
        }

        return starPosition;
    }

    private List<List<Integer>> getStarConnections(ConstellationEnum constellationEnum, int releasedMessages) {
        List<List<Integer>> starLines = null;

        switch (constellationEnum) {
            case ConstellationEnum.HEART:
                starLines = ConstellationShape.getHeartAllLines();
                break;
            case ConstellationEnum.CUPIDHEART:
                starLines = ConstellationShape.getCupidHeartAllLines();
                break;
            case ConstellationEnum.CAT:
                starLines = ConstellationShape.getCatAllLines();
                break;

            case ConstellationEnum.TEAMO:
                starLines = ConstellationShape.getTeAmoAllLines();
                break;  
        }

        starLines = starLines.stream()
                .filter(line -> line.contains(releasedMessages - 1))
                .filter(line -> line.stream()
                    .allMatch(num -> num <= releasedMessages - 1))
                .toList();

        return starLines;
    }

    public String getMessage() {
        return message;
    }

    public StarPosition getPosition() {
        return position;
    }

    public List<List<Integer>> getConnections() {
        return connections;
    }

    public LocalDateTime getNextRequestMessageDate() {
        return nextRequestMessageDate;
    }

    public boolean isFinished() {
        return finished;
    }

    public void setFinished(boolean finished) {
        this.finished = finished;
    }

    
    
}
