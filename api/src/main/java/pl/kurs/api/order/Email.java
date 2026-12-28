package pl.kurs.api.order;

import java.util.List;

public class Email {
    private final String from;
    private final String to;
    private final String subject;
    private final String body;
    private final boolean html;
    private final List<String> attachments;



    public static class Builder {
        private String from;
        private String to;
        private String subject;
        private String body;
        private boolean html = false;
        private List<String> attachments;

        public Builder from(String from) {
            this.from = from;
            return this;
        }

        public Builder to(String to) {
            this.to = to;
            return this;
        }

        public Builder subject(String subject) {
            this.subject = subject;
            return this;
        }

        public Builder body(String body) {
            this.body = body;
            return this;
        }

        public Builder html(boolean html) {
            this.html = html;
            return this;
        }

    }

}
