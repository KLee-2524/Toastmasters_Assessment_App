package assessment_app;
import java.io.FileWriter;
import java.io.IOException;

public class ReportWriter {

    public static void saveReport(Report report) {
        try (FileWriter writer = new FileWriter(report.reportFileName, true)) {
            writer.write(report.toString());
            //writer.write("\n----------------------\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
