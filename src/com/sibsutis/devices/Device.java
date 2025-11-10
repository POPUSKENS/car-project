package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    protected int id;
    protected int price;
    protected String ip;

    public Device(int id, int price, String ip) {
        this.id = id;
        this.price = price;
        this.ip = ip;
    }

    // Геттеры
    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public String getIp() {
        return ip;
    }

    // Абстрактный метод
    public abstract String getDeviceType();

    // Реализация метода из интерфейса Printable
    @Override
    public String print() {
        return "Device{" +
                "id=" + id +
                ", price=" + price +
                ", ip='" + (ip != null ? ip : "null") + '\'' +
                ", type='" + getDeviceType() + '\'' +
                '}';
    }

    // Реализация equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        
        Device device = (Device) o;
        return id == device.id && 
               price == device.price && 
               java.util.Objects.equals(ip, device.ip);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(id, price, ip);
    }
}