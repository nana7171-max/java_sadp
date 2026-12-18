package slip6;

interface Command {
    void execute();
    void undo();
}

class Light {
    void on()  { System.out.println("Light is ON"); }
    void off() { System.out.println("Light is OFF"); }
}

class Fan {
    void on()  { System.out.println("Fan is ON"); }
    void off() { System.out.println("Fan is OFF"); }
}


class LightOnCommand implements Command {
    Light light;
    LightOnCommand(Light light) { this.light = light; }
    public void execute() { light.on(); }
    public void undo()    { light.off(); }
}

class LightOffCommand implements Command {
    Light light;
    LightOffCommand(Light light) { this.light = light; }
    public void execute() { light.off(); }
    public void undo()    { light.on(); }
}

class FanOnCommand implements Command {
    Fan fan;
    FanOnCommand(Fan fan) { this.fan = fan; }
    public void execute() { fan.on(); }
    public void undo()    { fan.off(); }
}

class FanOffCommand implements Command {
    Fan fan;
    FanOffCommand(Fan fan) { this.fan = fan; }
    public void execute() { fan.off(); }
    public void undo()    { fan.on(); }
}

class NoCommand implements Command {
    public void execute() { }
    public void undo()    { }
}


class RemoteControl {
    Command[] onCommands  = new Command[2];
    Command[] offCommands = new Command[2];
    Command lastCommand;

    RemoteControl() {
        Command none = new NoCommand();
        for (int i = 0; i < 2; i++) {
            onCommands[i]  = none;
            offCommands[i] = none;
        }
        lastCommand = none;
    }

    void setCommand(int slot, Command on, Command off) {
        onCommands[slot]  = on;
        offCommands[slot] = off;
    }

    void onButtonPressed(int slot) {
        onCommands[slot].execute();
        lastCommand = onCommands[slot];
    }

    void offButtonPressed(int slot) {
        offCommands[slot].execute();
        lastCommand = offCommands[slot];
    }

    void undoButtonPressed() {
        System.out.print("UNDO: ");
        lastCommand.undo();
    }
}


public class Main {
    public static void main(String[] args) {
        RemoteControl remote = new RemoteControl();

        Light light = new Light();
        Fan fan = new Fan();

        remote.setCommand(0, new LightOnCommand(light), new LightOffCommand(light));
        remote.setCommand(1, new FanOnCommand(fan), new FanOffCommand(fan));

        remote.onButtonPressed(0);
        remote.offButtonPressed(0);
        remote.undoButtonPressed();

        remote.onButtonPressed(1);
        remote.offButtonPressed(1);
        remote.undoButtonPressed();
    }
}