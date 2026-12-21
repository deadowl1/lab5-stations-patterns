# Диаграмма классов (Вариант 2: Singleton и Observer)
```mermaid
classDiagram
    class Config {
        <<Singleton>>
        -static Config instance
        -Config()
        +static getInstance() Config
    }

    class StationRegistry {
        <<Издатель>>
        -List~StationListener~ listeners
        +subscribe(StationListener)
        +add(Station)
    }

    class StationListener {
        <<Подписчик>>
        +stationAdded(Station)
    }

    StationRegistry --> StationListener : уведомляет
    StationRegistry ..> Config : настройки
```
