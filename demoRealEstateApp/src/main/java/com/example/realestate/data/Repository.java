package com.example.realestate.data;

import com.example.realestate.model.RealEstate;
import java.util.List;

public interface Repository {
    // Повертає всі раніше збережені дані для виведення на екран
    List<RealEstate> getAll();

    // Вносить нові дані (додає оголошення ріелтора)
    boolean add(RealEstate estate);

    // Фільтрація 1: Пошук за кількістю кімнат ТА діапазоном цін (Мін...Макс)
    List<RealEstate> getByRoomsAndPriceRange(int rooms, double minPrice, double maxPrice);

    // Фільтрація 2: Пошук за кількістю кімнат ТА мінімальною площею
    // (Параметр searchByTotalArea визначає, яку площу беремо: true - загальну, false - житлову)
    List<RealEstate> getByRoomsAndArea(int rooms, double minArea, boolean searchByTotalArea);
}