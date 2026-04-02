class YoutubeRunner {
    public static void main(String[] args) {

        Youtube obj1 = new Youtube("Java Full Course", "CodeAcademy", 150000);
        obj1.display();

        Youtube obj2 = new Youtube("Cooking Pasta Recipe", "FoodKitchen", 82000);
        obj2.display();

        Youtube obj3 = new Youtube("Workout for Beginners", "FitnessPro", 67000);
        obj3.display();

        Youtube obj4 = new Youtube("Travel Vlog Goa", "TravelWorld", 54000);
        obj4.display();

        Youtube obj5 = new Youtube("Latest Tech Review", "GadgetHub", 91000);
        obj5.display();

        Youtube obj6 = new Youtube("Comedy Skit", "FunTime", 120000);
        obj6.display();

        Youtube obj7 = new Youtube("Study Tips for Exams", "StudySmart", 43000);
        obj7.display();
    }
}