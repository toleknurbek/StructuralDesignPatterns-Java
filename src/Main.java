public class Main {
    public static void main(String[] args) {
        HotelFacade hotel = new HotelFacade();
        hotel.bookRoomWithServices("Luxe", "Pasta");

        Department itDept = new Department("IT Бөлімі");
        itDept.add(new Employee("Нұрбек", "Lead", 1200000, false));
        itDept.display("");
    }
}