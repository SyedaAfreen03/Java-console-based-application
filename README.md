Dynamic Surge-Pricing & Slot Allocation Engine:

A Core Java console-based application developed for MindMatrix Internship – Task 3 (Fleet Management / Mobility). This project solves two common operational problems for airport shuttle and intercity cab aggregators: revenue loss during sudden demand spikes and driver scheduling conflicts caused by overlapping ride bookings.

Key Features:

• Interactive Console Menu: Allows operators to register drivers with active availability (OnDuty), book new ride requests, and view live driver schedules.
• Multi-Factor Dynamic Surge Pricing: Automatically calculates surge multipliers based on:
	• Ride Distance: Adds +0.20x for intercity rides greater than 25 km.
	• Peak Hours (Time of Day): Adds +0.30x during morning (08:00–10:59) and evening (17:00–20:59) peak traffic hours.
	• Weather Conditions: Adds +0.30x during rainy weather (Rain).
	• Airport Flight Delays: Adds +0.30x when flight delays are reported.
	• Driver Supply Ratio: Adds +0.40x when available on-duty drivers for the slot are less than or equal to active ride requests.
• Maximum Price Cap (2.50x): Enforces a strict 2.50x upper limit on the surge multiplier to protect passengers from excessive pricing.
• Conflict-Free Slot Allocation: Checks existing driver schedules using interval overlap logic (start < existingEnd && end > existingStart) so no driver is ever assigned overlapping rides.
• Clear Fare Breakdown: Prints the trip slot window, base fare, triggered surge factors, cap status, final fare, and assigned driver.

Technology Used:

• Language: Java (JDK 17+)
• Libraries: java.time.LocalTime, java.util.*
• Interface: Console-Based Application (Main.java)

How to Compile and Run:

1. Clone the repository:bash
git clone https://github.com/SyedaAfreen03/Java-console-based-application.git
cd Java-console-based-application

2. Compile the Java file:bash
javac Main.java

3. Run the program:bash
java Main

Sample Console Input & Output:

1. Add Driver  2. Book Ride  3. View Drivers  4. Exit
Choice: 1
Driver ID, Name, OnDuty(true/false): D3 Ananya true
Driver availability saved!

1. Add Driver  2. Book Ride  3. View Drivers  4. Exit
Choice: 2
Distance (km): 30
Pickup Time (HH:mm): 09:00
Weather (Clear/Rain): Rain
Flight Delayed? (true/false): true
Active Ride Requests: 3

--- FARE & SURGE EXPLANATION ---
Trip Slot     : 09:00 to 10:15
Base Fare     : Rs. 550.0
Surge Factors : Long Distance >25km (+0.2x), Peak Hours (+0.3x), Rainy Weather (+0.3x), Flight Delay (+0.3x), Low Driver Ratio 3:3 (+0.4x)
Final Surge   : 2.50x [Max Cap 2.50x Applied]
Final Price   : Rs. 1375.0
Driver Booked : Ramesh (D1)
