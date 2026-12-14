Requirements:
1. System manages 3 elevators serving 10 floors (0-9)
2. Users can request an elevator from any floor (hall call). System decides which elevator to dispatch.
3. Once inside, users can select one or more destination floors
4. Simulation runs in discrete time steps (e.g., a `step()` or `tick()` call advances time)
5. Elevator stops come in two types:
    - Hall calls: Request from a floor with direction (UP or DOWN)
    - Destination: Request from inside elevator (no direction specified)
6. System handles multiple concurrent pickup requests across floors
7. Invalid requests should be rejected (return false)
    - Non-existent floor numbers
8. Requests for the current floor are treated as a no-op / already served (doors out of scope)

Out of scope:
- Weight capacity and passenger limits
- Door open/close mechanics
- Emergency stop functionality
- Dynamic floor/elevator configuration
- UI/rendering layer


class ElevatorController:
    - elevators: List<Elevators>

    + ElevatorController()
    + requestElevator(floor, direction) -> boolean
    + step() -> void


class Elevator:
    - floor: int
    - direction: Direction
    - requests: Set<Requests>

    + Elevator()
    + addRequests(request) -> boolean
    + step() -> void
    + getFloor() -> int
    + getDirection() -> Direction


enum Direction:
    UP
    DOWN
    IDLE


class Request:
    """
    1. Hall call: (floor + direction)
    2. Destination: floor
    """

    - floor: int
    - type: RequestType

    + Request(floor, type)
    + getFloor() -> int
    + getType() -> RequestType


enum RequestType:
    PICKUP_UP
    PICKUP_DOWN
    DESTINATION