# Карта восстановленного веб-интерфейса

Генерация: `npm run report`. Все позиции относятся к `readable/static/index.js` соответствующего canonical-пакета.

Имена из минификатора сохранены. Названия экранов — навигационные метки, не восстановленные авторские имена.
Срезы компонентов и shared-фрагменты **не standalone-модули**: зависимости и инициализация остаются в полном бандле.

## d2f97c959d3708b00306de66833674d608744c97

937 файлов; 10922 top-level bindings; 17 маршрутов.

| Маршрут | Символ компонента | Строка объявления | Точный срез относительно пакета |
| --- | --- | --- | --- |
| `/` | `i.Fragment` | — | нет отдельного объявления |
| `/home` | `FT` | 185573 | `analysis/components/d09953-FT.js` |
| `/home_wrapped` | `FT` | 185573 | `analysis/components/d09953-FT.js` |
| `/hud` | `Qr0` | 185787 | `analysis/components/d09957-Qr0.js` |
| `/language` | `ro0` | 186237 | `analysis/components/d09964-ro0.js` |
| `/locker` | `Sn0` | 194058 | `analysis/components/d10094-Sn0.js` |
| `/emote_wheel` | `ur0` | 182379 | `analysis/components/d09878-ur0.js` |
| `/rewind` | `sl0` | 203382 | `analysis/components/d10395-sl0.js` |
| `/rewind_effects` | `tu0` | 216788 | `analysis/components/d10816-tu0.js` |
| `/rewinds_list` | `au0` | 217445 | `analysis/components/d10831-au0.js` |
| `/spirit_leap` | `Ou0` | 218094 | `analysis/components/d10863-Ou0.js` |
| `/marker_wheel` | `Xn0` | 196453 | `analysis/components/d10130-Xn0.js` |
| `/screenshot_upload` | `Qn0` | 196510 | `analysis/components/d10132-Qn0.js` |
| `/spray_wheel` | `do0` | 187409 | `analysis/components/d09990-do0.js` |
| `/navigator` | `ld0` | 221291 | `analysis/components/d10909-ld0.js` |
| `/configure_waypoint` | `Ku0` | 219347 | `analysis/components/d10890-Ku0.js` |
| `/profile_viewer` | `gu0` | 217925 | `analysis/components/d10838-gu0.js` |

Полный индекс: `canonical/d2f97c959d3708b00306de66833674d608744c97/analysis/index.json`.
Проверка ZIP/индекса: `canonical/d2f97c959d3708b00306de66833674d608744c97/provenance.json`.

### Общие GUI-фрагменты (аналитические подписи)

| Символ | Строки | Назначение по коду |
| --- | --- | --- |
| `OC` | 185128–185547 | Общая оболочка меню: используется Home и Language, содержит верхнюю/нижнюю панели; `analysis/shared/OC.js.txt` |
| `JJ1` | 92977–93037 | Кнопка главного меню: текст, icon, badge, styling, onMouseDown; `analysis/shared/JJ1.js.txt` |
| `qn0` | 196314–196452 | Контексты UI, окна, z-index и общий контейнер; `analysis/shared/qn0.js.txt` |
| `Yn0` | 196232–196313 | Диспетчер overlay: friends/accountSettings/themeSelector и другие; `analysis/shared/Yn0.js.txt` |
| `l0` | 178991–179007 | Базовый JS provider: имя/аргумент, data-event, native invoke + JSON.parse; `analysis/shared/l0.js.txt` |
| `B4` | 179008–179012 | Маркер provider для Redux-подписки; `analysis/shared/B4.js.txt` |
| `J70` | 181849–181951 | Объект JS-bridge с providers, subscriptions и запросами payload; `analysis/shared/J70.js.txt` |

## b6d39b271abae35e95be9bdadf2270e908d59548

931 файлов; 11455 top-level bindings; 22 маршрутов.

| Маршрут | Символ компонента | Строка объявления | Точный срез относительно пакета |
| --- | --- | --- | --- |
| `/` | `i.Fragment` | — | нет отдельного объявления |
| `/home` | `LH` | 191424 | `analysis/components/d10289-LH.js` |
| `/home_wrapped` | `LH` | 191424 | `analysis/components/d10289-LH.js` |
| `/server_discovery` | `Px0` | 227041 | `analysis/components/d11338-Px0.js` |
| `/multiplayer_wrapped` | `Gu0` | 202659 | `analysis/components/d10473-Gu0.js` |
| `/hud` | `Vc0` | 191654 | `analysis/components/d10293-Vc0.js` |
| `/language` | `Kc0` | 192134 | `analysis/components/d10300-Kc0.js` |
| `/locker` | `vu0` | 200048 | `analysis/components/d10430-vu0.js` |
| `/emote_wheel` | `Ya0` | 188201 | `analysis/components/d10207-Ya0.js` |
| `/rewind` | `vg0` | 209803 | `analysis/components/d10730-vg0.js` |
| `/rewind_effects` | `Fx0` | 225718 | `analysis/components/d11311-Fx0.js` |
| `/rewinds_list` | `Sx0` | 226375 | `analysis/components/d11326-Sx0.js` |
| `/spirit_leap` | `aF0` | 227541 | `analysis/components/d11374-aF0.js` |
| `/marker_wheel` | `Zu0` | 202552 | `analysis/components/d10469-Zu0.js` |
| `/shader_cloak_editor` | `Ix0` | 227163 | `analysis/components/d11340-Ix0.js` |
| `/screenshot_upload` | `qu0` | 202877 | `analysis/components/d10477-qu0.js` |
| `/spray_wheel` | `td0` | 193427 | `analysis/components/d10327-td0.js` |
| `/navigator` | `ew0` | 231066 | `analysis/components/d11442-ew0.js` |
| `/configure_waypoint` | `_F0` | 228855 | `analysis/components/d11404-_F0.js` |
| `/store_preview_escape_menu` | `Ba0` | 187666 | `analysis/components/d10181-Ba0.js` |
| `/profile_viewer` | `Wx0` | 227370 | `analysis/components/d11347-Wx0.js` |
| `/profile_import` | `tC0` | 202925 | `analysis/components/d10483-tC0.js` |

Полный индекс: `canonical/b6d39b271abae35e95be9bdadf2270e908d59548/analysis/index.json`.
Проверка ZIP/индекса: `canonical/b6d39b271abae35e95be9bdadf2270e908d59548/provenance.json`.

## Java ↔ JS

См. `evidence/java-bridge.md` и `evidence/java-bridge.json`: 56 providers, 14 методов основного bridge, 17 Java-маршрутов и 8 overlay ID из исходного JAR 2.22.6.

`window.lunarInternalInvoke(provider, method, ...args)` возвращает Promise; providers могут декодировать JSON.
`requestPayload(name, argument)` возвращает JSON-строку. Обновления идут в `data:name[-argument]` через CustomEvent.detail.
Навигация использует hash-router, события `route` и `overlay`. Позиции и z-index окон зависят от runtime `uiState`.

Оригинальный source map не найден; полное восстановление исходных имён/TS/JSX не доказано.
