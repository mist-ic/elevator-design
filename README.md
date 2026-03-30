# Elevator System Design

This is a low-level design implementation for a multi-elevator system. It uses standard design patterns to handle external floor requests and internal car requests efficiently.

### Implemented Requirements:
- Models multiple elevators and floors.
- Configurable scheduling via `ElevatorChoosingStrategy`.
- Queues directions independently using `QueueProcessingStrategy`.
- Internal and external panels separated structurally.
- State checks, weight monitoring, and alarms through decorators or dedicated managers.

---

### Original Problem Statement
Design an elevator system for a building. The building can have multiple floors and multiple elevators. Design classes and interfaces to represent the elevator system.
Key features include pressing external buttons to call elevators, internal buttons to choose destinations, door open/close buttons, and managing elevator states. Ensure the system handles requests efficiently based on distance and directions.
