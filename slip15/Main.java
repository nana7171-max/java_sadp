package slip15;


class Amplifier {
    void on()  { System.out.println("Amplifier on"); }
    void off() { System.out.println("Amplifier off"); }
    void setVolume(int level) { System.out.println("Amplifier volume set to " + level); }
}

class DvdPlayer {
    void on()  { System.out.println("DVD Player on"); }
    void off() { System.out.println("DVD Player off"); }
    void play(String movie) { System.out.println("DVD Player playing \"" + movie + "\""); }
    void stop() { System.out.println("DVD Player stopped"); }
}

class Projector {
    void on()  { System.out.println("Projector on"); }
    void off() { System.out.println("Projector off"); }
    void wideScreenMode() { System.out.println("Projector in widescreen mode"); }
}

class TheaterLights {
    void dim(int level) { System.out.println("Theater lights dimmed to " + level + "%"); }
    void on() { System.out.println("Theater lights on"); }
}

class Screen {
    void down() { System.out.println("Screen going down"); }
    void up()   { System.out.println("Screen going up"); }
}


class HomeTheaterFacade {
    Amplifier amp;
    DvdPlayer dvd;
    Projector projector;
    TheaterLights lights;
    Screen screen;

    HomeTheaterFacade(Amplifier amp, DvdPlayer dvd, Projector projector,
                      TheaterLights lights, Screen screen) {
        this.amp = amp;
        this.dvd = dvd;
        this.projector = projector;
        this.lights = lights;
        this.screen = screen;
    }

    void watchMovie(String movie) {
        System.out.println("Get ready to watch a movie...");
        lights.dim(10);
        screen.down();
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setVolume(5);
        dvd.on();
        dvd.play(movie);
    }

    void endMovie() {
        System.out.println("\nShutting movie theater down...");
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        dvd.stop();
        dvd.off();
    }
}

public class Main {
    public static void main(String[] args) {
        HomeTheaterFacade homeTheater = new HomeTheaterFacade(
                new Amplifier(), new DvdPlayer(), new Projector(),
                new TheaterLights(), new Screen());

        homeTheater.watchMovie("Raiders of the Lost Ark");
        homeTheater.endMovie();
    }
}
