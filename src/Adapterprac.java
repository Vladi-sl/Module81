interface IInternalDeliveryService {
    void deliverOrder(String orderId);
    String getDeliveryStatus(String orderId);
}

class InternalDeliveryService implements IInternalDeliveryService {
    public void deliverOrder(String orderId) {
        System.out.println("Internal delivery for order: " + orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return "Internal delivery status: delivered";
    }
}

class ExternalLogisticsServiceA {
    public void shipItem(int itemId) {
        System.out.println("External A shipping item: " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "External A status: in transit";
    }
}

class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA serviceA;

    public LogisticsAdapterA(ExternalLogisticsServiceA serviceA) {
        this.serviceA = serviceA;
    }

    public void deliverOrder(String orderId) {
        serviceA.shipItem(Integer.parseInt(orderId));
    }

    public String getDeliveryStatus(String orderId) {
        return serviceA.trackShipment(Integer.parseInt(orderId));
    }
}

class ExternalLogisticsServiceB {
    public void sendPackage(String packageInfo) {
        System.out.println("External B sending package: " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "External B status: delivered";
    }
}

class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB serviceB;

    public LogisticsAdapterB(ExternalLogisticsServiceB serviceB) {
        this.serviceB = serviceB;
    }

    public void deliverOrder(String orderId) {
        serviceB.sendPackage(orderId);
    }

    public String getDeliveryStatus(String orderId) {
        return serviceB.checkPackageStatus(orderId);
    }
}

class DeliveryServiceFactory {
    public static IInternalDeliveryService getService(String type) {
        if (type.equals("internal")) {
            return new InternalDeliveryService();
        } else if (type.equals("A")) {
            return new LogisticsAdapterA(new ExternalLogisticsServiceA());
        } else {
            return new LogisticsAdapterB(new ExternalLogisticsServiceB());
        }
    }
}

public class Adapterprac {
    public static void main(String[] args) {

        IInternalDeliveryService service1 = DeliveryServiceFactory.getService("internal");
        service1.deliverOrder("101");
        System.out.println(service1.getDeliveryStatus("101"));

        System.out.println();

        IInternalDeliveryService service2 = DeliveryServiceFactory.getService("A");
        service2.deliverOrder("202");
        System.out.println(service2.getDeliveryStatus("202"));

        System.out.println();

        IInternalDeliveryService service3 = DeliveryServiceFactory.getService("B");
        service3.deliverOrder("303");
        System.out.println(service3.getDeliveryStatus("303"));
    }
}