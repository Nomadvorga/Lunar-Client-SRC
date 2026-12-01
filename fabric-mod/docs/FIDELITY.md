# Основания тестового FPS HUD

Источник анализа: предоставленный `lunar-original.jar`, метаданные
`lunarVersion=2.22.6-2622`. FPS-логика написана отдельно. В версии 0.2.0 добавлены
оригинальные локальные web assets/логотипы/шрифты и 37 классов WebOSR с natives;
остальные классы Lunar и сетевые сервисы в мод не включаются. Приватные данные
не копируются. Использование этих сторонних ресурсов ограничено разрешённой локальной работой.

## Подтверждённые значения

`com.lunarclient.apollo.mods.impl.ModFps` задаёт:

| Параметр | Исходное значение / диапазон |
| --- | --- |
| scale | 1.0 / 0.25–5.0 |
| reverseOrder | false |
| textShadow | true |
| brackets | true |
| background | true |
| staticBackgroundWidth/Height | true |
| backgroundWidth | 56 / 50–62 |
| backgroundHeight | 18 / 10–22 |
| textColor/bracketColor | ARGB 0xFFFFFFFF |
| backgroundColor | ARGB 0x6F000000 |
| border | false |
| borderThickness | 0.5 / 0.5–3.0 |
| borderColor | ARGB 0x9F000000 |

FPS-мод в пакете
`com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.OCOIRIOIHHHOOIRICRIOCRORIIOROI`
содержит позицию `(70,46)`, `TOP_LEFT`, размеры `(10,18,22,50,56,62)`
и получает `bridge$getDebugFPS()`.

Typed HUD renderer в пакете
`com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO`
содержит общие настройки, padding 8, центрирование по X, формулу Y
`height / 1.88f - fontHeight / 2.0f + 0.5f`. У него скобки подавляются фоном.
Некоторые методы восстановлены CFR неполностью, поэтому это основание для
переноса известных правил, **не доказательство эквивалентности всего рендера**.

Для anchor `TOP_LEFT` восстановлена отдельная формула позиционирования:
`2 + configuredPosition / scale` до применения собственной scale-матрицы. В
runtime layout позиция не clamp-ится к viewport; JSON-нормализация также не
прижимает `x/y` к нулю. Это исправляет ранее найденное расхождение с исходным
anchor calculator.

Восстановлены все **10** common anchors, в том числе `BOTTOM_CENTER_L/R` с
разными формулами ±30. Общая модель `HudPlacement` сохраняет float boundaries
оригинального Code. Исправлен порядок canvas: **scale → translate** с unscaled
anchor coordinates; при scale 2.5 **до grid-rounding** default FPS screen origin
равен `(75,51)`, при scale 1 — `(72,48)`. F9 использует aligned screen bounds,
а drag прибавляет screen delta к grab-time offsets, не инвертирует rounded origin.
18 FPS/11 Coordinates полей не менялись. Real canvas применяет pre-scale rounding
по resolved position grid из persisted AUTO/high-DPI settings и отдельного
`OriginalScaledResolutionCache` Fabric adapter. Production callers передают
`compensateGlobalScale=false`, поэтому original global transform не применяется;
parity native cache/callback lifecycle остаётся неподтверждённой.
Формулы и границы: [HUD-PLACEMENT.md](deobfuscation/HUD-PLACEMENT.md),
[HUD-SCALE.md](deobfuscation/HUD-SCALE.md). Original editor route и offsets
F3/Direction/Armor отдельно описаны в [HUD-EDITOR.md](deobfuscation/HUD-EDITOR.md)
и [HUD-MODULE-OFFSETS.md](deobfuscation/HUD-MODULE-OFFSETS.md); runtime не добавлен.

## Осознанные отличия / непроверенные места

- Тестовый HUD включён по умолчанию, хотя исходный мод мог быть выключен.
- F8, F9, редактор и JSON-файл — новая Fabric-обвязка.
- Используется стандартный шрифт Minecraft и Fabric HUD callback.
- Шейдеры/batching/хрома FPS HUD не перенесены. WebOSR runtime теперь подключён
  для меню; Roboto оригинала применяется в native-списке модов, но не в FPS HUD.
- Обводка опциональна; её растеризация не сравнивалась с оригинальным клиентом.
- Положение хранится как исходное значение и может оказаться за пределами
  viewport, как в оригинальном anchor calculator; editor UX и reference-frame
  parity ещё требуют отдельной проверки.
- Формат `123 FPS`/`FPS 123` — тестовая английская подпись; вся система переводов
  и профилей оригинального клиента не переносилась.
- Никаких замеров оптимизации и заявления о 1:1 pixel match нет.

Для сравнения нужны одинаковая сцена, GUI scale, разрешение, ресурспак, шрифт,
версия Minecraft и профиль, затем скриншоты обоих клиентов и pixel-diff.

## Меню/GUI 0.2.3

- Встроен canonical JS `d2f97c959d3708b00306de66833674d608744c97` без правок.
  SHA-256: `a51f12a90bd8ddee60c484839df41defdace2185a99b36a7b2b283800fef9ac7`.
- Используется настоящий локальный WebOSR/Ultralight 1.4.0. JS-bridge — новая
  Fabric-обвязка, не оригинальный backend клиента. Все действия ограничены
  установленными возможностями; сетевые Lunar-сервисы недоступны.
- Оригинальная панорама `backgrounds/panorama_0..5.png` компонуется Minecraft
  CubeMapRenderer. Скорость/размытие/цвет не сравнивались пиксельно с Lunar.
- Native-браузер модов следует подтверждённой геометрии 492×303 и ресурсам;
  детали и отклонения: `NATIVE-GUI-EVIDENCE.md`. Содержит десять локальных
  browser-модулей: FPS, native-only Coordinates, Clock, Memory, Day Counter,
  Armor Status, Playtime, F3 Display, Direction HUD и Time Changer.
- FPS-настройки находятся внутри native-окна модов: header/back,
  description/search, GENERAL/COLORS, вложенные Background/Border,
  двухколоночные ON/OFF, 14-высокие строки и синие ползунки. Все 18 существующих
  полей используют прежнюю валидацию/конфиг; local module pages не подменяют
  FPS settings model. Source
  shape mesh восстановил разную семантику fill/outline/circle radius и уменьшил
  чрезмерные скругления. Палитра получила исходные offsets, 114×60 SV plane,
  hue/opacity strips и 12 presets. Это не полный перенос native-системы Lunar.
- Production 0.2.3 прошёл клики/drag, числа/ARGB, HSV/opacity, preset, поиск,
  scroll/back/reopen с чтением сохранённого конфига; снимки:
  `evidence/production-0.2.3/menu/04-fps-settings.png` и
  `evidence/production-0.2.3/menu/05-native-color-picker.png`.
- Source maps и доказанная связь cache ID ↔ целевой uiGitHash не найдены.
- Только Windows x86-64 имеет поставленные native-библиотеки; Linux/macOS
  сохраняют FPS HUD и vanilla-меню. Портативна сборка Java, а не эти DLL.
- Native engine хранится до завершения процесса: явное уничтожение при shutdown
  Minecraft вызывало native fail-fast. Готовый мод не уничтожает его между экранами.
- Во время исправления загрузка через raw OpenGL вызывала native access violation.
  Штатный `NativeImageBackedTexture.upload()` прошёл последующий графический smoke.
- Полного 1:1 всего клиента, всех модулей, профилей, HUD-редактора и backend нет.

## Coordinates 0.2.3 — native-only локальный модуль после FPS

По `ModCoordinates.java` и traced renderer восстановлены option defaults/ranges,
source floor/decimal formatting, eight-way direction sectors, X/Y/Z/C/Biome/
Direction row order и vertical/horizontal packing. В Fabric runtime подключены
реальные X/Z игрока, `boundingBox.minY` для Y и player yaw; background/border/text
рисуются через существующий `HudCanvas`. C render-count и Biome остаются optional
providers и намеренно не заполняются фиктивными значениями. Настройки сохраняются
отдельно в `config/renderhud-coordinates.json`. `NativeCoordinatesSettings`
добавляет тестируемые copy/update/reset и static color patches всех 11 полей,
но это не web GUI/editor: browser card ведёт в отдельную native Minecraft settings
page, а каталог declaration order не выдаётся за native layout. Индивидуальное
перемещение детей остаётся отдельным F7 control flow. Production smoke проверяет
запуск клиента и меню/FPS flow; отдельный in-world framebuffer сценарий для
Coordinates всё ещё остаётся обязательным следующим regression gate.
