package com.api.example.dto;

import java.util.Date;

public class ErrorDto {

    private String message;
    private Date date;       // FIXED → correct date type
    private String url;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Date getDate() {   // FIXED
        return date;
    }

    public void setDate(Date date) {   // FIXED
        this.date = date;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
