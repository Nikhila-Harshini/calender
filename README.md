# Calendar Java Project

Simple Maven-based Java calendar CLI.

Build and run (Windows cmd.exe):

1. Build and run tests:

   mvn -q -DskipTests=false package

2. Run the CLI app (prints current month when no args):

   java -jar target\calendar-1.0.0.jar

3. Run as a webapp (recommended for interactive use)

   mvn spring-boot:run

Then open http://localhost:8080 in your browser. Use the Month/Year form to view any month.

Notes:
- Requires Java 17 and Maven installed and on PATH. Spring Boot will run on port 8080 by default.
- The project provides both a CLI (`CalendarApp`) and a web UI (Spring Boot + Thymeleaf).
