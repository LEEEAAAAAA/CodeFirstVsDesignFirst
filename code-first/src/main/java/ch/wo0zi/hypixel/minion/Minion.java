package ch.wo0zi.hypixel.minion;

public record Minion (
    String type,
    int tier,
    double secondsPerAction,
    double dropsPerAction
){
    public double itemsPerHour(){
        return 3600 / (secondsPerAction * 2) * dropsPerAction;
    }
}
