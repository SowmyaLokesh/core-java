class Camera {

    static boolean isCameraOn = false;
    static int battery = 60;

    static void checkCamera() {
        if(isCameraOn == false) {
            System.out.println("Camera is OFF");
        } else {
            System.out.println("Camera is ON");
        }
    }

    static void turnOnCamera() {
        System.out.println("Turning ON Camera");
        isCameraOn = true;
    }

    static int getBattery() {
        return battery;
    }
}


