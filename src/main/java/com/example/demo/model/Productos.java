package com.example.demo.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;
import org.springframework.data.mongodb.core.mapping.FieldType;
import java.util.Map;

@Document(collection = "productos")
public class Productos {
    
    @Id
	@Field(targetType = FieldType.OBJECT_ID)
    private String id;
    private String name;
    private String supplier;
    private int price;
    // Aquí guardas cualquier atributo extra que no esté definido arriba
    private Map<String, Object> extras;

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAuthor() {
        return supplier;
    }
    public void setAuthor(String author) {
        this.supplier = author;
    }
    public int getUrl() {
        return price;
    }
    public void setUrl(int url) {
        this.price = url;
    }
    public Map<String, Object> getExtras() { 
        return extras; }
    public void setExtras(Map<String, Object> extras) { 
        this.extras = extras; }

    
    @Override
    public String toString() {
        return "LearningResource [id=" + id + ", name=" + name + ", empresa=" + supplier + ", precio=" + price  + "]";
    }
}
