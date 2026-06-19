package com.learningKafka.model;

public class Customer {

    private Long id;
    private String name;
    private String ordertype;
    private String city;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOrdertype() {
        return ordertype;
    }

    public void setOrdertype(String ordertype) {
        this.ordertype = ordertype;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public Customer(Long id, String name, String ordertype, String city) {
        this.id = id;
        this.name = name;
        this.ordertype = ordertype;
        this.city = city;
    }

    public Customer(){

    }

    @Override
    public String toString() {
        return "Customer{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ordertype='" + ordertype + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
