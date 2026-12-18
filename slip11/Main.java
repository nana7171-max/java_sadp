package slip11;
interface BeatModelInterface {
    void initialize();
    void on();
    void off();
    void setBPM(int bpm);
    int getBPM();
}


interface HeartModelInterface {
    int getHeartRate();
}

class HeartModel implements HeartModelInterface {
    public int getHeartRate() {
        return 72;   
    }
}

class HeartAdapter implements BeatModelInterface {
    HeartModelInterface heart;

    HeartAdapter(HeartModelInterface heart) {
        this.heart = heart;
    }

    public void initialize() { System.out.println("Heart model initialized"); }
    public void on()  { System.out.println("Heart monitor ON"); }
    public void off() { System.out.println("Heart monitor OFF"); }

    public void setBPM(int bpm) {
     
        System.out.println("setBPM() is not supported for Heart");
    }

    public int getBPM() {
        return heart.getHeartRate();   
    }
}

public class Main {
    public static void main(String[] args) {
        HeartModelInterface heart = new HeartModel();
        BeatModelInterface beat = new HeartAdapter(heart);

        beat.initialize();
        beat.on();
        System.out.println("Current BPM: " + beat.getBPM());
        beat.setBPM(90);
        beat.off();
    }
}