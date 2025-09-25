interface Command {
    void execute();
}

class Light {
    public void turnOn() {
        System.out.println("The light is on");
    }

    public void turnOff() {
        System.out.println("The light is off");
    }
}

class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOn();
    }
}

class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.turnOff();
    }
}   

public class CommandExample {
    public static void main(String[] args) {
        Light light = new Light();
        Command turnOn = new LightOnCommand(light);
        Command turnOff = new LightOffCommand(light);
        turnOn.execute();
        turnOff.execute();
    }    
}
