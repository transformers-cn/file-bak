package jp.co.gesc.second.api.model;

import java.util.List;


public class ProductCatalog {
    private String CatalogCode;
    private String CatalogName;
    private  List<Product> products;

    public String getCatalogCode() {
        return CatalogCode;
    }
    public void setCatalogCode(String catalogCode) {
        CatalogCode = catalogCode;
    }
    public String getCatalogName() {
        return CatalogName;
    }
    public void setCatalogName(String catalogName) {
        CatalogName = catalogName;
    }
    public List<Product> getProducts() {
        return products;
    }
    public void setProducts(List<Product> products) {
        this.products = products;
    }

}
