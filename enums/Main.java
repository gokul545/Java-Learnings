package enums;

enum TrafficSignal {
    RED, YELLOW, GREEN
}

public class Main {

    public static void main(String[] args) {

        TrafficSignal signal = TrafficSignal.RED; //RED,YELLOW,GREEN

        switch(signal) {

            case RED:
                System.out.println("Stop");
                break;

            case YELLOW:
                System.out.println("Get Ready");
                break;

            case GREEN:
                System.out.println("Go");
                break;
        }
    }
}