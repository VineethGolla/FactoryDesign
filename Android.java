package FactoryDesign;

public class Android extends Notification{

    @Override
    public void notify(String message) {
        System.out.println("Android message: "+message);
    }
}
