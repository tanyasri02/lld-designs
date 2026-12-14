# Design Amazon Locker System

Design a locker system like Amazon Locker where delivery drivers can deposit packages and customers can pick them up using a code.

### Questions to clarify in an interview

## 1. Primary Capabilities

- Are there different-sized compartments?
- How does the customer get their code? Do we need to send an SMS or email?

## 2. Error Handling

- Can one customer have multiple packages in the system at once? Are access tokens unique per package?
- How long do the codes last? What happens to a package if it's never picked up?
- What if all compartments of a given size are full when a driver tries to deposit?

## 3. Scope Boundaries

- What's in scope for this system? Are we modeling the whole delivery flow, or just the piece from when the driver arrives at the locker until the customer picks up?


