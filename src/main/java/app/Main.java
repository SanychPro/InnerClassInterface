package app;

public class Main {
    public static void main(String[] args) {
        PrinterImpl.Message message1 = new PrinterImpl.Message("Чубака","");
        PrinterImpl.Message message2 = new PrinterImpl.Message("Чубака","Йода");
        PrinterImpl.Message message3 = new PrinterImpl.Message("",null);

        Printer printer = new PrinterImpl();
        printer.print(message1);
        printer.print(message2);
        printer.print(message3);
    }

}
