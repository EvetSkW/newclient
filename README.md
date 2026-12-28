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

## Модули

- **Combat:** KillAura — автоатака ближайшей сущности (3 блока); TriggerBot — автоатака сущности под прицелом; Criticals — принудительные криты; AutoTotem — автопереключение тотема в офхенд при низком HP
- **Movement:** Sprint — автоспринт; NoFall — отменяет урон от падения; Spider — лазанье по стенам
- **Render:** Watermark — название клиента в углу; Fullbright — максимальная яркость; Crosshair — кастомный прицел; KillEffect — сообщение в чат при килле
- **Misc:** Example — пример модуля; UnHook — отключает все модули и возвращает ванильное главное меню (при выключении модули восстанавливаются)

ClickGUI открывается клавишей **RightShift** в игре, модули переключаются кнопками, состояние сохраняется в `config/newclient.json`.
