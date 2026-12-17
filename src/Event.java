public class Event {
    private String title;
    private String date;      // for example "2026-12-20"
    private String time;      // for example "18:00"
    private int maxParticipants;
    private Organizer organizer;
    private Participant[] participants;
    private int participantCount = 0;

    public Event(String title, String date, String time, int maxParticipants, Organizer organizer) {
        this.title = title;
        this.date = date;
        this.time = time;
        this.maxParticipants = maxParticipants;
        this.organizer = organizer;
        this.participants = new Participant[maxParticipants];
    }

    // ---------- getters ----------
    public String getTitle() { return title; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public int getMaxParticipants() { return maxParticipants; }
    public Organizer getOrganizer() { return organizer; }
    public int getParticipantCount() { return participantCount; }

    // ---------- setters ----------
    public void setTitle(String title) { this.title = title; }
    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setOrganizer(Organizer organizer) { this.organizer = organizer; }

    // ---------- methods ----------
    // returns true if the participant was added, false if the event is full
    public boolean addParticipant(Participant p) {
        if (participantCount >= maxParticipants) {
            return false;
        }
        participants[participantCount] = p;
        participantCount++;
        return true;
    }

    public boolean isFull() {
        return participantCount >= maxParticipants;
    }

    // true if two events are at the same date and time
    public boolean sameTimeAs(Event other) {
        return date.equals(other.date) && time.equals(other.time);
    }

    public void printParticipants() {
        System.out.println("Participants of \"" + title + "\":");
        for (int i = 0; i < participantCount; i++) {
            System.out.println("  " + (i + 1) + ". " + participants[i]);
        }
    }

    @Override
    public String toString() {
        return "Event: " + title + ", " + date + " " + time
                + ", organizer: " + organizer.getName()
                + ", participants: " + participantCount + "/" + maxParticipants;
    }
}