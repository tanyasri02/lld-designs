package elevatorService;

public class Main {
    public static void main(String[] args){
        ElevatorController controller = new ElevatorController();

        controller.requestElevator(5, RequestType.PICKUP_UP);
        controller.requestElevator(8, RequestType.PICKUP_DOWN);

        for (int i = 1; i <= 15; i++) {
            controller.step();

            System.out.println("Step: " + i);
            for (Elevator elevator : controller.getElevators()) {
                System.out.println(elevator);
            }
        }
    }
}
