// old interface that client expectes
interface USB {
    public void connectWithUSBPort();
}

// some new interface that we have
interface TypeC {
    public void connectWithTypeCPort();
}

// implementation of new interface
class TypeCPhone implements TypeC {
    @Override
    public void connectWithTypeCPort() {
        System.out.println("Connected with Type-C port");
    }
}

// adapter class that implements the old interface and uses the new interface
class TypeCToUSBAdapter implements USB {
    private TypeC typeCDevice;

    public TypeCToUSBAdapter(TypeC typeCDevice) {
        this.typeCDevice = typeCDevice;
    }

    @Override
    public void connectWithUSBPort() {
        typeCDevice.connectWithTypeCPort(); // delegation
    }
}

class Laptop {
    public void connectDevice(USB usb) {
        usb.connectWithUSBPort();
    }
}

public class AdapterExample {
    public static void main(String[] args) {
        // example usb usage
        // can use functional interface feature of java 8
        Laptop laptop = new Laptop();
        USB usbDevice = new USB() {
            @Override
            public void connectWithUSBPort() {
                System.out.println("Connected with USB port");
            }
        };
        laptop.connectDevice(usbDevice);

        TypeCPhone typeCPhone = new TypeCPhone();
        // laptop.connectDevice(typeCPhone); // error
        USB adapter = new TypeCToUSBAdapter(typeCPhone);
        laptop.connectDevice(adapter);
    }
}