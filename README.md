# newclient

Клиент-мод для Minecraft на Fabric, написанный с нуля.

## Версии

- Minecraft: **26.3**
- Fabric Loader: **0.20.1**
- Fabric API: **0.170.0+26.3**
- Java: **25**
- Маппинги: официальные Mojang Mappings (с Minecraft 26.1 Yarn больше не публикуется)

## Сборка

```bash
./gradlew build
```

Готовый jar будет в `build/libs/`.

## Структура

- `src/main` — общий код мода
- `src/client` — клиентский код (entrypoint, меню, модули, конфиги, ClickGUI)
