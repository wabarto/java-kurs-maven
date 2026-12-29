package pl.kurs.api.order;

import lombok.Builder;

import java.util.List;

@Builder
public class LombokEmail {
    private final String from;
    private final String to;
    private final String subject;
    private final String body;
    private final boolean html;
    private final List<String> attachments;
}
