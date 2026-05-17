package app;


public class PrinterImpl implements Printer {
    @Override
    public void print(PrinterImpl.Message message) {
        String text = message.getText();
        String sender = message.getSender();

        if ((sender == null || sender.isEmpty()) && (text != null && !text.isEmpty())) {
            System.out.println("Анонімний користувач відправив повідомлення: " + text);
        }
        if ((sender != null && !sender.isEmpty()) && (text != null && !text.isEmpty())) {
            System.out.println("Користувач " + sender + " відправив повідомлення: " + text);
        }
        if ((sender == null || sender.isEmpty()) && (text == null || text.isEmpty())) {
            Printer exeptionPrinter = new Printer() {
                @Override
                public void print(Message message) {
                    System.out.println("Опрацьовується пусте повідомлення від анонімного користувача...");
                }
            };
            exeptionPrinter.print(message);
        }
    }


    public static class Message {
        private String text;
        private String sender;

        public Message(String text, String sender) {
            this.text = text;
            this.sender = sender;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public String getSender() {
            return sender;
        }

        public void setSender(String sender) {
            this.sender = sender;
        }
    }
}
