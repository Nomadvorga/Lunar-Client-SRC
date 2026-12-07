# Render HUD + восстановленное меню — Fabric 1.21.4

Текущая версия **0.2.4** восстанавливает встроенный WebOSR-интерфейс: оригинальные страницы главного меню и языка, окно выбора фона, анимацию шторы и переключение панорам. Правый Shift и значок Lunar открывают прежнее полупрозрачное окно **LUNAR CLIENT / MODS** с карточками и его страницами настроек. Owners, defaults, валидация, сохранение и вложенные Inventory/Pack editors сохранены.

Готовый мод: `build/libs/render-hud-0.2.4.jar`. Нужны **Windows x86-64, Minecraft 1.21.4, Java 21, Fabric Loader 0.19.5 и Fabric API 0.119.3+1.21.4**. Поместите основной JAR в `mods`, заменив предыдущий render-hud; sources JAR устанавливать не нужно. Главное меню открывается автоматически, значок Lunar и **правый Shift** ведут в настройки, **F9** открывает HUD editor, **F10** возвращает vanilla-меню на текущий запуск.

Оригинальные HTML/JS/CSS, изображения и шрифты остаются отдельными сохранёнными файлами. Исходный список модов Lunar был native; адаптер универсального веб-окна настроек сохранён для явной QA-проверки и не используется обычным открытием MODS. Проверки конкретного JAR, скриншоты и границы восстановления описаны в [гайде веб-рендера](docs/deobfuscated-modules/guide/WEB-RESTORATION-RU.md). Устройство главного меню и шторы сверено с [исходными компонентами](docs/deobfuscated-modules/guide/WEB-HOME-SOURCE.md). Попиксельное и полное runtime-соответствие оригиналу не установлены; внешние Lunar services требуют собственных providers.

## История интеграции 0.2.3

Следующее описание native-экранов и старые команды/результаты сохранены как история предыдущей версии. Установочный JAR и текущие маршруты 0.2.4 указаны выше.

Версия **0.2.3**: оригинальный HTML/CSS/JS Lunar исполняется внутри Minecraft
через оригинальный **WebOSR / Ultralight**, а не во внешнем браузере. Java-окно
списка модов перенесено по восстановленным размерам, цветам, шрифтам и иконкам.
FPS-настройки находятся внутри этого же окна: заголовок/назад, описание, поиск,
секции GENERAL/COLORS, вложенные Background/Border, ON/OFF и синие ползунки.
Скругления уменьшены по исходной семантике Lunar; добавлены source-derived дуги,
обводки, геометрия палитры и 12 цветовых пресетов.
В native browser подключены карточки FPS, Coordinates, Clock, Memory, Day Counter,
Armor Status, Playtime, F3 Display, Direction HUD и Time Changer: все имеют реальные локальные
toggle/persistence flows; Coordinates, scalar HUDs, Armor Status, F3 Display и
Direction HUD и Time Changer открывают native settings pages. Остальные модули не объявляются установленными до
готовности их полного flow. В игровом
runtime подключены source-derived Coordinates, F3 Display, Direction HUD, Armor Status,
Clock, Memory, Day Counter и Playtime; их state и config lifecycle сохраняются отдельно. Это **не весь Lunar Client** и не официальный
релиз. Полное соответствие 1:1 не подтверждено.

Ресурсы и runtime взяты из предоставленной локальной установки для разрешённого
локального анализа. Они включены в проект и JAR; это не разрешение на публикацию
или распространение чужих ресурсов/библиотек. Приватные аккаунты/токены не копировались.

## Установка готового мода

1. Использовать **Windows x86-64**, **Minecraft 1.21.4**, **Fabric Loader 0.16.10 или новее** и Java 21.
2. Установить **Fabric API 0.119.3+1.21.4** (либо совместимую версию для 1.21.4).
3. Удалить старую версию этого же мода из `mods/`, затем скопировать
   `build/libs/render-hud-0.2.3.jar` в `mods/` нужного экземпляра игры.
   Не использовать `-sources.jar` и JAR из `build/devlibs/`.
4. Запустить игру. Главное меню заменяется автоматически: видны Singleplayer,
   Multiplayer, Store, нижняя навигация и оригинальная панорама. Первые две кнопки
   открывают настоящие игровые экраны, Options — настройки Minecraft.
5. Нижний значок Lunar открывает список модов; FPS → OPTIONS открывает FPS settings,
    Coordinates/Clock/Memory/Day Counter/Armor Status/Playtime/F3 Display/Direction HUD/Time Changer → OPTIONS открывают соответствующие native settings.
   Store и сетевые сервисы Lunar показывают недоступность, а не имитируют покупки/авторизацию.

Дополнительный браузер, Node и отдельная установка Lunar для запуска JAR не нужны.
**Prism:** версия 0.2.0 имела ошибку production-mixin (`setScreen`, `No refMap loaded`).
В 0.2.1 включён сгенерированный refmap; production-запуск на Loader **0.19.5**
проверен отдельно от dev-клиента. Заменить старый JAR, не оставлять две версии.
При первом запуске встроенный runtime распаковывается в `renderhud-cache/<SHA-256>/`
внутри экземпляра игры. Изменённые файлы кэша обнаруживаются; для восстановления
можно при закрытой игре удалить только этот кэш. На Linux/macOS мод сохраняет
vanilla-меню и FPS HUD: подходящих WebOSR natives в предоставленных файлах нет.

## Управление

| Действие | Управление |
| --- | --- |
| Открыть список модов в мире | **Правый Shift** |
| Вернуться к vanilla-меню на текущий запуск | **F10** в веб-экране |
| Включить/выключить HUD | **F8** в мире |
| Открыть редактор | **F9** в мире |
| Открыть native Coordinates settings | **F7** в мире |
| Переместить | Перетащить HUD левой кнопкой в редакторе |
| Масштаб | Колесо мыши над HUD в редакторе; диапазон 0.25–5 |
| Фон, тень, скобки, порядок текста | Кнопки редактора |
| Оформление FPS | FPS → **OPTIONS** в списке модов |
| Оформление Coordinates | Coordinates → **OPTIONS** в списке модов или **F7** |
| Оформление Clock/Memory/Day Counter | Карточка модуля → **OPTIONS** |
| Оформление Armor Status | Armor Status → **OPTIONS** |
| Оформление Playtime | Playtime → **OPTIONS** |
| Оформление F3 Display | F3 Display → **OPTIONS** |
| Оформление Direction HUD | Direction HUD → **OPTIONS** |
| Оформление Time Changer | Time Changer → **OPTIONS** |
| Вложенные настройки фона/обводки | Стрелка у **Background** / **Border** |
| Точное число или цвет | Нажать значение; **Enter** сохранить, **Esc** отменить |
| Палитра цвета/прозрачность | Нажать строку цвета; при необходимости прокрутить |
| Назад к списку модов | Стрелка в заголовке FPS или **Esc** |
| Сохранить и закрыть редактор | **Esc** или кнопка сохранения |

Клавиши переназначаются в стандартном меню Minecraft «Управление».
HUD скрывается через F1, вне мира и при открытии других экранов. В редакторе
он показывается как предпросмотр даже при выключенной настройке `enabled`.
F9-редактор теперь использует recovered drag-time edge corrections, strict center
snap, release-time anchor/reanchor и быстрый right-release reset в native FPS path;
полный 1:1 редактор Lunar (keyboard/undo/resize/group runtime) ещё не заявляется.
Главное меню и окна языка используют оригинальный веб-код; список модов и все
локальные module settings pages используют один и тот же recovered Lunar-native
settings shell с общими header/search/scroll/toggle/slider/choice/color controls.
Все 18 FPS-полей, значения по умолчанию и формат конфига сохранены; Zoom не
добавлен. Включение FPS находится в карточке/F8, позиция и масштаб — в
редакторе/F9, а не среди строк оформления. Сброс числа/цвета виден, если значение
отличается от default. Chroma отключена и обозначена как недоступная; анимация,
история и избранные цвета не имитируются как работающие функции.

Coordinates работает как source-derived локальный HUD runtime: X/Z берутся из
позиции игрока, Y — из `boundingBox.minY`, направление — из yaw, а biome
публикуется только если registry key доступен. C/waypoint/teammate providers
остаются отсутствующими и не заменяются фиктивными значениями. Настройки и
aggregate/child mover state хранятся в `config/renderhud-coordinates*.json`; F7
открывает native settings page. Coordinates card подключена в native browser, но
отдельный web-editor Coordinates ещё не включён: неполный web-flow не выдаётся за готовый.

Clock, Memory, Day Counter, Armor Status, Playtime, F3 Display, Direction HUD и Time Changer также подключены как native-only cards. Их локальные
settings pages сохраняют enabled, scale, text/background/border options и
module-specific options. Playtime явно scoped как elapsed time от запуска текущего
client instance; это не заявление о persisted/world-wide original semantics.

Настройки сохраняются в `config/renderhud.json` внутри экземпляра игры.
Положение веб-окон сохраняется отдельно в `config/renderhud-ui.json`.
Локальные Clock/Memory/Day Counter/Playtime сохраняют настройки и положение в
`config/renderhud-clock.json`, `config/renderhud-memory.json`,
`config/renderhud-day-counter.json` и `config/renderhud-playtime.json`.
F3 Display, Direction HUD и Armor Status используют соответственно
`config/renderhud-f3-display.json`, `config/renderhud-direction-hud.json` и
`config/renderhud-armor-status.json`.
Time Changer использует `config/renderhud-time-changer.json`; его override
ограничен одним WorldRenderer render scope и не меняет сохранённое world time.
Можно редактировать JSON при закрытой игре; образец — `config/renderhud.example.json`.
Цвета — целые ARGB (например, белый `-1`, фон `1862270976` = `0x6F000000`).
Повреждённый файл сохраняется в `.invalid-<uuid>.json`, затем восстанавливаются
значения по умолчанию. Об ошибке записи сообщается в лог и чат.

## Что сохранено из восстановленного рендера

- FPS из счётчика Minecraft; обычный и обратный порядок текста.
- Стартовая позиция `(70, 46)` и исходный `TOP_LEFT` anchor: `2 + position / scale`
   перед применением собственной scale-матрицы.
- Общая модель всех 10 anchors; scale-first transform FPS/Coordinates и округление
  pre-scale позиции по cached original scaled-resolution policy. AUTO/high-DPI settings
  хранятся в `config/renderhud-scale.json`, cache обновляется на tick/resize, а общий
  render transform и compensation/grid hooks проходят через `MinecraftHudCanvas`.
  F9 сохраняет aligned bounds, reanchor, center snap и release-time state.
- Фон `56×18`, ARGB `0x6F000000`, белый текст с тенью.
- Скобки только при отключённом фоне, с отдельным цветом.
- Диапазоны размеров/масштаба, статическая/динамическая ширина и высота.
- Центрирование по X и исходная формула Y: `height / 1.88 - fontHeight / 2 + 0.5`;
  runtime position не clamp-ится к viewport.

Подробные основания и реальные ограничения: `docs/FIDELITY.md`.
Совпадение пиксель-в-пиксель с оригиналом пока **не доказано**. Используется
`DrawContext`; native GUI использует исходные Roboto TTF, а FPS HUD — шрифт
Minecraft 1.21.4. Ресурспаки и настройки шрифта влияют на вид.
Косметика, профили/друзья/магазин Lunar и полный native web UI для HUD-модулей не
реализованы; runtime F3/Direction/Armor использует только локальные подтверждённые
providers и не имитирует сетевые сервисы.
Список модов показывает только локально завершённые FPS, Coordinates, Clock, Memory,
Day Counter, Armor Status и Playtime; остальные модули не выдаются за работающие.

## Сборка из исходников

Нужен JDK **21.0.11** (зафиксирован в `.java-version`); установите `JAVA_HOME`
на свой JDK 21. Gradle 8.14 загружается Wrapper-ом с проверкой SHA-256.
Все загрузки по умолчанию хранятся локально в `.gradle-user/`, без глобальной установки.
Версии зависимостей зафиксированы в `gradle.properties`, `build.gradle` и `gradle.lockfile`.
`tools/web-runtime/runtime/` содержит все необходимые статические входы сборки;
сборка не читает установку Lunar за пределами проекта. Повторное извлечение при
необходимости описано в `tools/web-runtime/README.md`.

Первый запуск требует сети (Minecraft, mappings, Fabric и Gradle):

```powershell
java -version
.\gradlew.bat --no-daemon build
```

Linux/macOS:

```sh
java -version
sh ./gradlew --no-daemon build
```

Единая команда тестов **после первого успешного setup**:

```sh
make test
```

Эквивалент в PowerShell:

```powershell
.\gradlew.bat --offline --no-daemon clean check build verifyDistribution
```

JUnit проверяет HUD, геометрию GUI/hitboxes, сохранение, bridge-команды, упаковку,
целостность кэша и преобразование пикселей. `check` также проверяет software
texture contract, GLFW/VK, offline fixtures inventory-парсера и production-launcher
(включая timeout), а также bytecode/source/link tools деобфускации. Эти проверки
работают офлайн после setup, без original JAR и декомпиляции.
Отчёт: `build/reports/tests/test/index.html`.

Точный inventory 92 модулей / 1 270 option declarations: `docs/generated/module-options.csv`
и `docs/generated/module-options.json`. Сохранены исходные default/min/max expressions,
source lines и SHA-256 inputs; 29 отсутствующих default expressions отмечены явно.
Повторная генерация из отдельно предоставленной read-only декомпиляции и standalone
offline test описаны в `tools/module-inventory/README.md`. Сборка мода её не читает.

Полный проход по original class-файлам и JVM Code, native source traces и
проверяемые descriptive aliases: **`docs/deobfuscation/README.md`**.
Прочитаны 17 432 class-файла без ошибок, все 5 226 readable sources attempted
(48 с syntax errors); 89 из 92 модулей связаны с registry constructors, три
остаются unmatched. Это **не полный поведенческий разбор** и не перенос всех
модулей. Общие systems описаны в `docs/deobfuscation/CORE-SYSTEMS.md`;
команды и offline fixtures — в `tools/deobfuscation/README.md`.
Новый event-layer evidence — `docs/deobfuscation/EVENT-RESOURCES.md`: 33 explicit
event/resource links, 19 resource owners, 9 619 static callback handles и ещё
25 проверенных descriptive aliases. Наличие handle не означает его исполнение.
Большие таблицы в `build/deobfuscation/` удаляются через `clean` и при надобности
генерируются заново из отдельно предоставленных read-only inputs.
Scale/grid evidence и ограничения runtime: `docs/deobfuscation/HUD-SCALE.md`.
Original editor drag/snap/reanchor/save описан в `docs/deobfuscation/HUD-EDITOR.md`;
F3/Direction/Armor offsets — в `docs/deobfuscation/HUD-MODULE-OFFSETS.md`.
Это не новые реализованные модули или готовый original HUD editor.

Dev-клиент (первый запуск скачивает игровые assets):

```powershell
.\gradlew.bat --no-daemon runClient
```

Автоматическая графическая проверка (Windows, первая загрузка assets требует сети):

```powershell
.\gradlew.bat --no-daemon runClient -PmenuSmoke
.\gradlew.bat --offline --no-daemon saveMenuEvidence
```

Используется отдельный dev-экземпляр `build/game-smoke/` без реального профиля.
Проверяются видимое меню, клики Singleplayer/Multiplayer, Options, язык,
native-список модов, вложенные настройки FPS, числа/цвета, палитра, поиск,
scroll/back/reopen и сохранение. Клиент сам закрывается.
Результат: `build/game-smoke/menu-smoke/result.json`; сохранённые изображения:
`docs/evidence/menu/`. Это сравнение работоспособности, **не pixel-diff с Lunar**.
Детали проверок и реальные ограничения — `docs/VALIDATION.md`, `docs/NATIVE-GUI-EVIDENCE.md`.

Проверка **устанавливаемого JAR** в production, а не named/dev-клиента:

```powershell
.\gradlew.bat --no-daemon productionArtifactSmoke
.\gradlew.bat --offline --no-daemon productionArtifactSmoke -PproductionSmokeMode=full -PproductionSmokeTimeout=600
.\gradlew.bat --offline --no-daemon saveProductionEvidence
```

Первая команда скачивает недостающие checksum-pinned test inputs локально в
`tools/production-smoke/`; основной Loader проекта не меняется. Transform-проверка
проверяет реальные mixin/refmap до GL; full — весь графический сценарий.
`productionSmokeTimeout` задаётся в секундах; без него launcher сохраняет defaults
120 (transform) / 300 (full). Для медленного старта full рекомендуется 600.
Тестовое окно скрыто, чтобы не перехватывать обычную работу пользователя;
отрисовка и снимки используют настоящий GL framebuffer. Реальные профили Prism
не читаются. Подробности — `tools/production-smoke/README.md`. Evidence 0.2.3:
`docs/evidence/production-0.2.3/`.

## Linux / Docker

```sh
docker build --target builder -t renderhud-build .
docker run --rm --network none renderhud-build
docker build --target artifact --output type=local,dest=dist .
```

Образ `builder` скачивает зависимости, собирает и выполняет офлайн-проверку.
Финальный `artifact` экспортирует `dist/render-hud-0.2.3.jar`; запускать его
нужно внутри Minecraft/Fabric. Docker не содержит графического клиента.
Чистый Linux/Docker и визуальное соответствие требуют отдельной проверки;
они не считаются проверенными только по Windows-сборке.
