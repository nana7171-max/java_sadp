package slip14;
interface Command {
    void execute();
}
class Light {
    void on()  { System.out.println("Light is ON"); }
    void off() { System.out.println("Light is OFF"); }
}
class GarageDoor {
    void up()   { System.out.println("Garage Door is UP (Open)"); }
    void down() { System.out.println("Garage Door is DOWN (Closed)"); }
}
class Stereo {
    void on()           { System.out.println("Stereo is ON"); }
    void off()          { System.out.println("Stereo is OFF"); }
    void setCD()        { System.out.println("Stereo is set for CD input"); }
    void setVolume(int v) { System.out.println("Stereo volume set to " + v); }
}


class LightOnCommand implements Command {
    Light light;
    LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
}

class LightOffCommand implements Command {
    Light light;
    LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
}

class GarageDoorUpCommand implements Command {
    GarageDoor door;
    GarageDoorUpCommand(GarageDoor door) { this.door = door; }
    public void execute() { door.up(); }
}

class StereoOnWithCDCommand implements Command {
    Stereo stereo;
    StereoOnWithCDCommand(Stereo stereo) { this.stereo = stereo; }
    public void execute() {
        stereo.on();
        stereo.setCD();
        stereo.setVolume(11);
    }
}

class SimpleRemoteControl {
    Command slot;

    void setCommand(Command command) { slot = command; }

    void buttonWasPressed() { slot.execute(); }
}


public class Main {
    public static void main(String[] args) {
        SimpleRemoteControl remote = new SimpleRemoteControl();

        Light light = new Light();
        GarageDoor door = new GarageDoor();
        Stereo stereo = new Stereo();

        remote.setCommand(new LightOnCommand(light));
        remote.buttonWasPressed();

        remote.setCommand(new LightOffCommand(light));
        remote.buttonWasPressed();

        remote.setCommand(new GarageDoorUpCommand(door));
        remote.buttonWasPressed();

        remote.setCommand(new StereoOnWithCDCommand(stereo));
        remote.buttonWasPressed();
    }
}