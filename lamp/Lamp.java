package lamp;
public class Lamp {

    public int minBrigtness;
    public int maxBrigtness;
    public String color;

    public Lamp() {
        this.color = "White";
        this.minBrigtness = 10;
        this.maxBrigtness = 30;
    }

    public Lamp(String color) {
        this(10, 100, color);
    }

    public Lamp(int minBrightness, int maxBrigtness, String color) {
        this.minBrigtness = minBrightness;
        this.maxBrigtness = maxBrigtness;
        this.color = color;
    }

    public Lamp(int minBrightness, int maxBrigtness) {
        this.minBrigtness = minBrightness;
        this.maxBrigtness = maxBrigtness;
    }

    // void toggle() {
    //     turnedOn = !turnedOn;
    // }

    // public void makeBrighter() {
    //     brigtness = Math.min(100, brigtness + 10);
    // }

    // public void makeDimmer() {
    //     brigtness = Math.max(10, brigtness - 10);
    // }
}