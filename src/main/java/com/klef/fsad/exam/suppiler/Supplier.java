package com.klef.fsad.exam.suppiler;

import jakarta.persistence.*;

@Entity
@Table(name = "supplier_table")
public class Supplier 
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String status;
    private String date;


    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

	@Override
	public String toString() {
		return "Supplier [id=" + id + ", name=" + name + ", status=" + status + ", date=" + date + "]";
	}

 
}