package slip13;


class Volt {
    private int volts;

    Volt(int volts) { this.volts = volts; }

    int getVolts() { return volts; }
    void setVolts(int volts) { this.volts = volts; }
}

class Socket {
    Volt getVolt() {
        return new Volt(120);   
    }
}


interface SocketAdapter {
    Volt get120Volt();
    Volt get12Volt();
    Volt get3Volt();
}


class SocketClassAdapter extends Socket implements SocketAdapter {

    public Volt get120Volt() {
        return getVolt();              
    }

    public Volt get12Volt() {
        Volt v = getVolt();
        return convertVolt(v, 10);        
    }

    public Volt get3Volt() {
        Volt v = getVolt();
        return convertVolt(v, 40);      
    }

    private Volt convertVolt(Volt v, int divisor) {
        return new Volt(v.getVolts() / divisor);
    }
}

public class Main {
    public static void main(String[] args) {
        SocketAdapter adapter = new SocketClassAdapter();

        Volt v3   = adapter.get3Volt();
        Volt v12  = adapter.get12Volt();
        Volt v120 = adapter.get120Volt();

        System.out.println("3V   output: " + v3.getVolts());
        System.out.println("12V  output: " + v12.getVolts());
        System.out.println("120V output: " + v120.getVolts());
    }
}