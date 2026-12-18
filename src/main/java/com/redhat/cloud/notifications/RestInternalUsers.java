package com.redhat.cloud.notifications;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;

public class RestInternalUsers {

    private static final String EMAIL_VALIDATION_REGEX = "^\\S+@\\S+\\.\\S+$";

    @JsonProperty("emails")
    public List<@NotNull @Pattern(regexp = EMAIL_VALIDATION_REGEX) String> emails;

    @JsonProperty("usernames")
    public List<String> usernames;

    public List<String> getEmails() {
        return emails;
    }

    public void setEmails(List<String> emails) {
        this.emails = emails;
    }

    public List<String> getUsernames() {
        return usernames;
    }

    public void setUsernames(List<String> usernames) {
        this.usernames = usernames;
    }
}
