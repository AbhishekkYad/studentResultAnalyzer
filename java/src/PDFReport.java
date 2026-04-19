import java.sql.*;
import com.itextpdf.kernel.pdf.*;
import com.itextpdf.layout.*;
import com.itextpdf.layout.element.*;

public class PDFReport {

    public static void generateReport() {
        try {
            Connection con = DBConnection.getConnection();

            String query = "SELECT * FROM results";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            new java.io.File("output").mkdirs();  // create folder if not exists
            PdfWriter writer = new PdfWriter("output/StudentReport.pdf");
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            document.add(new Paragraph("Student Result Report\n\n"));

            Table table = new Table(5);

            table.addCell("Name");
            table.addCell("Sem1 %");
            table.addCell("Sem2 %");
            table.addCell("Sem1 Grade");
            table.addCell("Sem2 Grade");

            while (rs.next()) {
                table.addCell(rs.getString("name"));
                table.addCell(String.valueOf(rs.getDouble("sem1_percentage")));
                table.addCell(String.valueOf(rs.getDouble("sem2_percentage")));
                table.addCell(rs.getString("sem1_grade"));
                table.addCell(rs.getString("sem2_grade"));
            }

            document.add(table);
            document.close();
            con.close();

            System.out.println("PDF Generated!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}