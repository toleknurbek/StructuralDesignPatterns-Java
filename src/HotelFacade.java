class HotelFacade {
    private RoomBookingSystem rooms = new RoomBookingSystem();
    private RestaurantSystem restaurant = new RestaurantSystem();
    private EventManagementSystem events = new EventManagementSystem();
    private CleaningService cleaning = new CleaningService();

    public void bookRoomWithServices(String type, String food) {
        rooms.bookRoom(type);
        restaurant.orderFood(food);
        cleaning.scheduleCleaning();
    }

    public void organizeEvent() {
        events.bookConferenceHall();
        events.orderEquipment();
        rooms.bookRoom("Standard");
    }

    public void reserveTableWithTaxi() {
        restaurant.reserveTable();
        restaurant.callTaxi();
    }

    public void cancelAll() {
        rooms.cancelRoom();
    }

    public void requestCleaning() {
        cleaning.cleanNow();
    }
}