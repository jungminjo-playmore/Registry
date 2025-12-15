package com.kenter7317.domain;

import java.util.List;
import java.util.Map;

public class User {
    private String name;
    private int age;
    private Address address;
    private List<String> tags;
    private List<Address> addresses;
    private Map<String, String> metadata;

    public User() {}

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public Address getAddress() { return address; }
    public void setAddress(Address address) { this.address = address; }

    public List<String> getTags() { return tags; }
    public void setTags(List<String> tags) { this.tags = tags; }

    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }

    public Map<String, String> getMetadata() { return metadata; }
    public void setMetadata(Map<String, String> metadata) { this.metadata = metadata; }

    @Override
    public String toString() {
        return "User{name='" + name + "', age=" + age + ", address=" + address + 
               ", tags=" + tags + ", addresses=" + addresses + ", metadata=" + metadata + "}";
    }
}
