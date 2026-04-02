class CameraRunner {

    public static void main(String[] args) {

        Camera.checkCameraIsOnOrOff();

        Camera.turnOnCamera();

        Camera.checkCameraIsOnOrOff();

        int zoom = Camera.getCurrentZoom();
        System.out.println("Current Zoom Level is : " + zoom);

        System.out.println("INCREASE ZOOM");
        System.out.println("increase: " + Camera.incZoom());
        System.out.println ("increase: "+ Camera.incZoom());
        System.out.println("increase: "+ Camera.incZoom());
        System.out.println ("increase: "+ Camera.incZoom());

        System.out.println("DECREASE ZOOM");
        System.out.println("decrease: "+ Camera.decZoom());
        System.out.println("decrease: "+ Camera.decZoom());
        System.out.println("decrease: "+ Camera.decZoom());
        System.out.println("decrease: "+ Camera.decZoom());
        System.out.println("decrease: "+ Camera.decZoom());
		
        
		
    }
}