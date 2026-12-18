package slip7;

class CeilingFan {
    public static final int HIGH = 3;
    public static final int MEDIUM = 2;
    public static final int LOW = 1;
    public static final int OFF = 0;
    private int speed = OFF;

    void high() {
        speed = HIGH;
        System.out.println("Ceiling Fan is on HIGH");
    }

    void medium() {
        speed = MEDIUM;
        System.out.println("Ceiling Fan is on MEDIUM");
    }

    void low() {
        speed = LOW;
        System.out.println("Ceiling Fan is on LOW");
    }

    void off() {
        speed = OFF;
        System.out.println("Ceiling Fan is OFF");
    }

    int getSpeed() {
        return speed;
    }
}


interface Command {
    void execute();

    void undo();
}

class CeilingFanHighCommand implements Command {
    CeilingFan fan;
    int prevSpeed;

    CeilingFanHighCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed(); // आधीचा speed लक्षात ठेव
        fan.high();
    }

    public void undo() {
        if (prevSpeed == CeilingFan.HIGH)
            fan.high();
        else if (prevSpeed == CeilingFan.MEDIUM)
            fan.medium();
        else if (prevSpeed == CeilingFan.LOW)
            fan.low();
        else
            fan.off();
    }
}

class CeilingFanMediumCommand implements Command {
    CeilingFan fan;
    int prevSpeed;

    CeilingFanMediumCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.medium();
    }

    public void undo() {
        if (prevSpeed == CeilingFan.HIGH)
            fan.high();
        else if (prevSpeed == CeilingFan.MEDIUM)
            fan.medium();
        else if (prevSpeed == CeilingFan.LOW)
            fan.low();
        else
            fan.off();
    }
}

class CeilingFanOffCommand implements Command {
    CeilingFan fan;
    int prevSpeed;

    CeilingFanOffCommand(CeilingFan fan) {
        this.fan = fan;
    }

    public void execute() {
        prevSpeed = fan.getSpeed();
        fan.off();
    }

    public void undo() {
        if (prevSpeed == CeilingFan.HIGH)
            fan.high();
        else if (prevSpeed == CeilingFan.MEDIUM)
            fan.medium();
        else if (prevSpeed == CeilingFan.LOW)
            fan.low();
        else
            fan.off();
    }
}

class RemoteControl {
    Command lastCommand;

    void pressButton(Command c) {
        c.execute();
        lastCommand = c;
    }

    void pressUndo() {
        System.out.print("UNDO: ");
        lastCommand.undo();
    }
}

public class Main {
    public static void main(String[] args) {
        CeilingFan fan = new CeilingFan();
        RemoteControl remote = new RemoteControl();

        remote.pressButton(new CeilingFanMediumCommand(fan));
        remote.pressUndo(); 

        remote.pressButton(new CeilingFanMediumCommand(fan));
        remote.pressButton(new CeilingFanHighCommand(fan));
        remote.pressUndo();
    }
}