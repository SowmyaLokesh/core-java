class Youtube {
    String videoTitle;
    String channelName;
    int views;

    Youtube(String videoTitle, String channelName, int views) {
        this.videoTitle = videoTitle;
        this.channelName = channelName;
        this.views = views;
    }

    void display() {
        System.out.println("Video: " + videoTitle);
        System.out.println("Channel: " + channelName);
        System.out.println("Views: " + views);
        System.out.println("---------------------------");
    }
}


