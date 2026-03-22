interface IReport {
    String generate();
}

class SalesReport implements IReport {
    public String generate() {
        return "Sales Report: product A - 10 sales";
    }
}

class UserReport implements IReport {
    public String generate() {
        return "User Report: 5 active users";
    }
}

abstract class ReportDecorator implements IReport {
    protected IReport report;

    public ReportDecorator(IReport report) {
        this.report = report;
    }
}

class DateFilterDecorator extends ReportDecorator {
    public DateFilterDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + " | Filtered by date";
    }
}

class SortingDecorator extends ReportDecorator {
    public SortingDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + " | Sorted by amount";
    }
}

class CsvExportDecorator extends ReportDecorator {
    public CsvExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + " | Exported to CSV";
    }
}

class PdfExportDecorator extends ReportDecorator {
    public PdfExportDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + " | Exported to PDF";
    }
}

class AmountFilterDecorator extends ReportDecorator {
    public AmountFilterDecorator(IReport report) {
        super(report);
    }

    public String generate() {
        return report.generate() + " | Filtered by amount";
    }
}

public class Decoratorprac {
    public static void main(String[] args) {

        IReport report = new SalesReport();

        report = new DateFilterDecorator(report);
        report = new SortingDecorator(report);
        report = new CsvExportDecorator(report);

        System.out.println(report.generate());

        System.out.println();

        IReport report2 = new UserReport();
        report2 = new AmountFilterDecorator(report2);
        report2 = new PdfExportDecorator(report2);

        System.out.println(report2.generate());
    }
}