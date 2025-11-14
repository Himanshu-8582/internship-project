package util;

import java.io.FileWriter;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class CSVExporter {
    public static void exportResultSet(ResultSet rs, String filepath) throws IOException {
        try (FileWriter fw = new FileWriter(filepath)) {
            ResultSetMetaData md = rs.getMetaData();
            int cols = md.getColumnCount();
            // header
            for (int i = 1; i <= cols; i++) {
                fw.append(md.getColumnLabel(i));
                if (i < cols) fw.append(',');
            }
            fw.append('\n');
            while (rs.next()) {
                for (int i = 1; i <= cols; i++) {
                    String v = rs.getString(i);
                    if (v != null) fw.append(v.replaceAll(",", " "));
                    if (i < cols) fw.append(',');
                }
                fw.append('\n');
            }
        } catch (Exception ex) {
            throw new IOException(ex);
        }
    }
}
