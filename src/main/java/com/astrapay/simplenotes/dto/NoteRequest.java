package com.astrapay.simplenotes.dto;

import javax.validation.constraints.NotBlank;

public class NoteRequest {

    @NotBlank(message = "title is required")
    private String title;

    private String content;

    public NoteRequest() {
    }

    public NoteRequest(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }
}