package assessment_app;

import java.io.FileOutputStream;
import java.io.PrintWriter;

public class Report {
    private String speakerName;
    private String date;
    private String timeElapsed;
    private String speechType; //P, T, or E
    private String notes;
    public String reportFileName;
    private FileOutputStream fileOutStream;
    private PrintWriter outFS;

    // Upcoming features
    //private int countUhUmAh;
    //private int countSo;
    //private int countLike;
    //private int countYouKnow;

    public Report(String speakerName, String timeElapsed) {
        this.speakerName = speakerName;
        this.timeElapsed = timeElapsed;
        this.date = java.time.LocalDate.now().toString();

        // Generate report file name
        this.reportFileName = (date + "_" + speakerName + "_Report.txt"); // TO DO ADD SPEECHTYPE

        this.fileOutStream = new FileOutputStream(this.reportFileName);
        this.outFS = new PrintWriter(this.fileOutStream);

        this.outFS.println("TEST");

        this.outFS.close();
    }

    @Override
    public String toString() {
        return "Speaker: " + speakerName + "\n" +
               "Date: " + date + "\n" +
               "Time Elapsed: " + timeElapsed + "\n" +
               "Notes: " + notes + "\n";
    }
}
