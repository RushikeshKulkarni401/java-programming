abstract class Handler {
    protected Handler next;
    abstract void handleRequest(String request);
}

class ConcreteHandlerA extends Handler {
    @Override
    void handleRequest(String request) {
        if (request.equals("A")) {
            System.out.println("Handler A handled the request.");
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}

class ConcreteCommandB extends Handler {
    @Override
    public void handleRequest(String request) {
        if (request.equals("B")) {
            System.out.println("Handler B handled the request.");
        } else if (next != null) {
            next.handleRequest(request);
        }
    }
}

public class ChainOfResponsilityExample {
    public static void main(String[] args) {
        Handler handlerA = new ConcreteHandlerA();
        Handler handlerB = new ConcreteCommandB();
        handlerA.next = handlerB;

        handlerA.handleRequest("A"); // Handled by A
        handlerA.handleRequest("B"); // Handled by B
        handlerA.handleRequest("C"); // Not handled
    }    
}
