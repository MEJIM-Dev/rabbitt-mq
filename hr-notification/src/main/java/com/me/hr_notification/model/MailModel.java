package com.me.hr_notification.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;


@JsonIgnoreProperties(ignoreUnknown = true)
public class MailModel implements Serializable {
    private String subject;
    private String from;
    private String to[] = new String[0];
    private String bcc[] = new String[0];

    @Override
    public String toString() {
        return "MailModel{" +
                "subject='" + subject + '\'' +
                ", from='" + from + '\'' +
                ", to=" + Arrays.toString(to) +
                ", bcc=" + Arrays.toString(bcc) +
                ", cc=" + Arrays.toString(cc) +
                ", message='" + message + '\'' +
                ", type='" + type + '\'' +
                ", attachedFiles=" + attachedFiles +
                ", locale=" + locale +
                ", templateName='" + templateName + '\'' +
                ", hasAttachment=" + hasAttachment +
                ", useTemplate=" + useTemplate +
                ", hasUrlLocation=" + hasUrlLocation +
                ", messageMap=" + messageMap +
                ", attachmentBytes=" + Arrays.toString(attachmentBytes) +
                ", attachmentContentType='" + attachmentContentType + '\'' +
                ", attachmentFileName='" + attachmentFileName + '\'' +
                ", description='" + description + '\'' +
                ", url='" + url + '\'' +
                '}';
    }

    private String cc[] = new String[0];
    private String message;

    private String type = "html";
    private Map<String, String> attachedFiles;

    private Locale locale = Locale.ENGLISH;
    private String templateName;

    private boolean hasAttachment = false;

    private boolean useTemplate = false;

    private Boolean hasUrlLocation = false;
    private Map<String, Object> messageMap;
    private byte[] attachmentBytes;
    private String attachmentContentType;
    private String attachmentFileName;
    private String description;
    private String url;

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String[] getTo() {
        return to;
    }

    public void setTo(String[] to) {
        this.to = to;
    }

    public String[] getBcc() {
        return bcc;
    }

    public void setBcc(String[] bcc) {
        this.bcc = bcc;
    }

    public String[] getCc() {
        return cc;
    }

    public void setCc(String[] cc) {
        this.cc = cc;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Map<String, String> getAttachedFiles() {
        return attachedFiles;
    }

    public void setAttachedFiles(Map<String, String> attachedFiles) {
        this.attachedFiles = attachedFiles;
    }

    public Locale getLocale() {
        return locale;
    }

    public void setLocale(Locale locale) {
        this.locale = locale;
    }

    public String getTemplateName() {
        return templateName;
    }

    public void setTemplateName(String templateName) {
        this.templateName = templateName;
    }

    public boolean isHasAttachment() {
        return hasAttachment;
    }

    public void setHasAttachment(boolean hasAttachment) {
        this.hasAttachment = hasAttachment;
    }

    public boolean isUseTemplate() {
        return useTemplate;
    }

    public void setUseTemplate(boolean useTemplate) {
        this.useTemplate = useTemplate;
    }

    public Boolean getHasUrlLocation() {
        return hasUrlLocation;
    }

    public void setHasUrlLocation(Boolean hasUrlLocation) {
        this.hasUrlLocation = hasUrlLocation;
    }

    public Map<String, Object> getMessageMap() {
        return messageMap;
    }

    public void setMessageMap(Map<String, Object> messageMap) {
        this.messageMap = messageMap;
    }

    public byte[] getAttachmentBytes() {
        return attachmentBytes;
    }

    public void setAttachmentBytes(byte[] attachmentBytes) {
        this.attachmentBytes = attachmentBytes;
    }

    public String getAttachmentContentType() {
        return attachmentContentType;
    }

    public void setAttachmentContentType(String attachmentContentType) {
        this.attachmentContentType = attachmentContentType;
    }

    public String getAttachmentFileName() {
        return attachmentFileName;
    }

    public void setAttachmentFileName(String attachmentFileName) {
        this.attachmentFileName = attachmentFileName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
