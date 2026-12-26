Import java.time.LocalTime;
Import java.util.*;

Public class Main {
    Static class Slot {
        LocalTime start, end;
        Slot(LocalTime s, LocalTime e) { start = s; end = e; }
    }

    Static class Driver {
        String id, name;
        Boolean onDuty;
        List<Slot> slots = new ArrayList<>();
        Driver(String id, String name, boolean onDuty) {
            This.id = id; this.name = name; this.onDuty = onDuty;
        }

        Boolean isFree(LocalTime s, LocalTime e) {
            If (!onDuty) return false;
            For (Slot x : slots) {
                If (s.isBefore(x.end) && e.isAfter(x.start)) return false;
            }
            Return true;
        }
    }

    Public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Driver> drivers = new ArrayList<>(Arrays.asList(
            New Driver(“D1”, “Ramesh”, true),
            New Driver(“D2”, “Suresh”, true)
        ));

        While (true) {
            System.out.println(“\n1. Add Driver  2. Book Ride  3. View Drivers  4. Exit”);
            System.out.print(“Choice: “);
            Int ch = sc.nextInt();

            If (ch == 1) {
                System.out.print(“Driver ID, Name, OnDuty(true/false): “);
                Drivers.add(new Driver(sc.next(), sc.next(), sc.nextBoolean()));
                System.out.println(“Driver availability saved!”);

            } else if (ch == 2) {
                System.out.print(“Distance (km): “);
                Double dist = sc.nextDouble();

                System.out.print(“Pickup Time (HH:mm): “);
                LocalTime start = LocalTime.parse(sc.next());
                LocalTime end = start.plusMinutes((long) (dist * 2) + 15);

                System.out.print(“Weather (Clear/Rain): “);
                String weather = sc.next();

                System.out.print(“Flight Delayed? (true/false): “);
                Boolean delay = sc.nextBoolean();

                System.out.print(“Active Ride Requests: “);
                Int activeReq = sc.nextInt();

                Int freeDrivers = 0;
                For (Driver d : drivers) {
                    If (d.isFree(start, end)) freeDrivers++;
                }

                // Dynamic Surge Pricing + Clear Reason Tracking
                Double surge = 1.0;
                List<String> reasons = new ArrayList<>();
                Int hr = start.getHour();

                If (dist > 25) { surge += 0.2; reasons.add(“Long Distance >25km (+0.2x)”); }
                If ((hr >= 8 && hr <= 10) || (hr >= 17 && hr <= 20)) { surge += 0.3; reasons.add(“Peak Hours (+0.3x)”); }
                If (weather.equalsIgnoreCase(“Rain”)) { surge += 0.3; reasons.add(“Rainy Weather (+0.3x)”); }
                If (delay) { surge += 0.3; reasons.add(“Flight Delay (+0.3x)”); }
                If (freeDrivers <= activeReq) {
                    Surge += 0.4;
                    Reasons.add(“Low Driver Ratio “ + freeDrivers + “:” + activeReq + “ (+0.4x)”);
                }

                Double maxCap = 2.5;
                Boolean capped = surge > maxCap;
                If (capped) surge = maxCap;

                Double baseFare = 100 + (dist * 15);
                Double finalFare = Math.round(baseFare * surge * 100.0) / 100.0;

                // Transparent Fare Breakdown
                System.out.println(“\n--- FARE & SURGE EXPLANATION ---“);
                System.out.println(“Trip Slot     : “ + start + “ to “ + end);
                System.out.println(“Base Fare     : Rs. “ + baseFare);
                System.out.println(“Surge Factors : “ + (reasons.isEmpty() ? “None (1.00x)” : String.join(“, “, reasons)));
                System.out.println(“Final Surge   : “ + String.format(“%.2fx”, surge) + (capped ? “ [Max Cap 2.50x Applied]” : “”));
                System.out.println(“Final Price   : Rs. “ + finalFare);

                // Automatic Conflict-Free Driver Allocation
                Driver assigned = null;
                For (Driver d : drivers) {
                    If (d.isFree(start, end)) {
                        d.slots.add(new Slot(start, end));
                        assigned = d;
                        break;
                    }
                }

                If (assigned != null) {
                    System.out.println(“Driver Booked : “ + assigned.name + “ (“ + assigned.id + “)”);
                } else {
                    System.out.println(“Allocation Failed: No on-duty driver free in this slot!”);
                }

            } else if (ch == 3) {
                For (Driver d : drivers) {
                    System.out.print(d.id + “ (“ + d.name + “ | OnDuty:” + d.onDuty + “) -> “);
                    If (d.slots.isEmpty()) System.out.println(“Free”);
                    Else {
                        For (Slot s : d.slots) System.out.print(“[“ + s.start + “-“ + s.end + “] “);
                        System.out.println();
                    }
                }
            } else {
                Break;
            }
        }
        Sc.close();
   














