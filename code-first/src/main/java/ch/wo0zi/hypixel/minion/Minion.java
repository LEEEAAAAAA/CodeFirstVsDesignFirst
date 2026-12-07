package ch.wo0zi.hypixel.minion;

import com.fasterxml.jackson.annotation.JsonProperty;

public record Minion (
    String type,
    int tier,
    double secondsPerAction,
    double dropsPerAction
){
    @JsonProperty("itemsPerHour") // Can also rename method to getItemsPerHour .. then it would get shown in the Endpoint JSON too
    public double itemsPerHour(){
        return 3600 / (secondsPerAction * 2) * dropsPerAction;
    }
}
