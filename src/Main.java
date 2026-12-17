public class Main {
    public static void main(String[] args) {
        // 1. Create organizers
        Organizer org1 = new Organizer("Aigerim", "aigerim@mail.com");
        Organizer org2 = new Organizer("Dana", "dana@mail.com");

        // 2. Create participants
        Participant p1 = new Participant("Aruzhan", 19);
        Participant p2 = new Participant("Nurlan", 20);
        Participant p3 = new Participant("Madina", 18);

        // 3. Create events
        Event e1 = new Event("Java Workshop", "2026-12-20", "18:00", 2, org1);
        Event e2 = new Event("Movie Night", "2026-12-20", "18:00", 5, org2);
        Event e3 = new Event("Hackathon", "2026-12-25", "10:00", 3, org1);

        // 4. Output objects to console
        System.out.println(org1);
        System.out.println(p1);
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);
        System.out.println();

        // 5. Add participants
        e1.addParticipant(p1);
        e1.addParticipant(p2);
        boolean added = e1.addParticipant(p3);  // event is full (max 2)
        System.out.println("Madina added to Java Workshop? " + added);
        e2.addParticipant(p3);
        e1.printParticipants();
        System.out.println();

        // 6. Use getters and setters
        System.out.println("Title before: " + e3.getTitle());
        e3.setTitle("Big Hackathon");
        System.out.println("Title after: " + e3.getTitle());
        System.out.println();

        // 7. Compare objects
        System.out.println("e1 and e2 at the same time? " + e1.sameTimeAs(e2));
        System.out.println("e1 and e3 at the same time? " + e1.sameTimeAs(e3));
        System.out.println("e1 is full? " + e1.isFull());
        System.out.println("e2 is full? " + e2.isFull());
        System.out.println("Same organizer (e1, e3)? " + (e1.getOrganizer() == e3.getOrganizer()));
        System.out.println("Same organizer (e1, e2)? " + (e1.getOrganizer() == e2.getOrganizer()));
        System.out.println("e1 has more participants than e2? "
                + (e1.getParticipantCount() > e2.getParticipantCount()));
    }
}