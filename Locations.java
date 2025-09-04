package com.book.Book;

@Entity
@Table(name = "locations")
public class Locations {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private double availableQty;

    // No-args constructor for JPA
    public Locations() {}

    public Locations(Long id, String name, double availableQty) {
        this.id = id;
        this.name = name;
        this.availableQty = availableQty;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getAvailableQty() {
        return availableQty;
    }
}
