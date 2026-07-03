package com.unitech.model;

import java.time.LocalDate;

public class Product {
    private String name;
    private LocalDate openedDate;
    private int shelfLifeMonths;

    public Product(String name,LocalDate openedDate,int shelfLifeMonths){
        this.name=name;
        this.openedDate=openedDate;
        this.shelfLifeMonths=shelfLifeMonths;

    }

    public boolean isExpired() {
        if(openedDate==null)  return false;
        return LocalDate.now().isAfter(openedDate.plusMonths(shelfLifeMonths));


    }

}
