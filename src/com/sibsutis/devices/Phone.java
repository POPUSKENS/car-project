package com.sibsutis.devices;

public class Phone extends Device {
    
    public Phone(int id, int price) {
        super(id, price, null);
    }
    
    public Phone(int id, int price, String ip) {
        super(id, price, ip);
    }
    
    @Override
    public String getDeviceType() {
        return "Phone";
    }
    
    // Переопределение equals и hashCode для корректной работы с наследованием
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        return true;
    }
    
    @Override
    public int hashCode() {
        return super.hashCode();
    }
}