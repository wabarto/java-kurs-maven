package pl.kurs.api.order;

import java.util.ArrayList;
import java.util.List;

public class Email {
    private final String from;
    private final String to;
    private final String subject;
    private final String body;
    private final boolean html;
    private final List<String> attachments;

    private Email(Builder b) {
        this.from = b.from;
        this.to = b.to;
        this.subject = b.subject;
        this.body = b.body;
        this.html = b.html;
        this.attachments = b.attachments != null ? List.copyOf(b.attachments) : List.of();
    }

    @Override
    public String toString() {
        return String.format("Email{from=%s, to=%s, subject=%s, html=%s, attachments=%d}", from, to, subject, html, attachments.size());
    }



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
        public Builder attach(String path) {
            if (attachments == null) {
                attachments = new ArrayList<>();
            }
            attachments.add(path);
            return this;
        }

        public Email build() {
            return new Email(this);
        }

    }

}
