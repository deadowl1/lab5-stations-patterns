package by.bch.stations;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public class StationDescriber {
    private final Map<StationType, String> descriptions;

    public StationDescriber() {
        Map<StationType, String> map = new EnumMap<>(StationType.class);
        map.put(StationType.PASSENGER, "пассажирская станция, посадка и высадка");
        map.put(StationType.FREIGHT, "грузовая станция, погрузка и выгрузка");
        map.put(StationType.SORTING, "сортировочная станция, формирование составов");
        map.put(StationType.TECHNICAL, "техническая станция, ремонт и осмотр составов");
        this.descriptions = Map.copyOf(map);
    }

    public String describe(StationType type) {
        Objects.requireNonNull(type, "type must not be null");
        String description = descriptions.get(type);
        if (description == null) {
            throw new IllegalArgumentException("Неизвестный тип станции: " + type);
        }
        return description;
    }

    public String describe(Station station) {
        Objects.requireNonNull(station, "station must not be null");
        return station.getName() + ": " + describe(station.getType());
    }
}
