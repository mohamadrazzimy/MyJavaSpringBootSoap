package com.example.demo.hello;

import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "helloResponse", namespace = "http://example.com/demo/hello")
@XmlType(name = "", propOrder = { "message" })
public class HelloResponse {

    @XmlElement(name = "message", namespace = "http://example.com/demo/hello", required = true)
    private String message;

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
