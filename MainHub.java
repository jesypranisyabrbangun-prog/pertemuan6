public class MainHub {
    public static void main(String[] args) {

        // Upcasting: SmartLamp disimpan sebagai SmartDevice
        SmartDevice device = new SmartLamp("192.168.1.10");

        device.turnOn();

        // Downcasting untuk akses method interface
        // SmartDevice tidak punya connectWifi(), jadi harus dikembalikan dulu
        Connectable wifiDevice = (Connectable) device; // DOWNCASTING
        wifiDevice.connectWifi();
    }
}