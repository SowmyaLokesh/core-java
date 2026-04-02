class Twitter {
    String postTitle;
    String userName;
    int likes;

    Twitter(String postTitle, String userName, int likes) {
        this.postTitle = postTitle;
        this.userName = userName;
        this.likes = likes;
    }

    void display() {
        System.out.println("Post: " + postTitle);
        System.out.println("User: " + userName);
        System.out.println("Likes: " + likes);
        System.out.println("---------------------------");
    }
}


