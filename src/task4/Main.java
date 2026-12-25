package task4;

public class Main {
    public static void main(String[] args) {
        BasicPrinter printer=new BasicPrinter();
        printer.print();

        ScanProcess process=new ScanProcess();
        process.scan();

        PrintProcess process1=new PrintProcess();
        process1.print();
    }
}
