package com.example.demo.hello;

import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "helloRequest", namespace = "http://example.com/demo/hello")
@XmlType(name = "", propOrder = { "name" })
public class HelloRequest {

    @XmlElement(name = "name", namespace = "http://example.com/demo/hello", required = true)
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
