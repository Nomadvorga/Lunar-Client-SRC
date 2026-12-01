# Native settings: option factories и UI owners

Review: 2026-12-01, только static source analysis. Цепочки ниже связывают
option factory с конкретным native row, render и input methods. Они не
доказывают runtime activation, полноту всех widget types или эквивалентность
локальных Fabric controls. Это дополнение к
[NATIVE-GUI-EVIDENCE.md](../NATIVE-GUI-EVIDENCE.md).

## Exact source prefixes

Пути относительно корня репозитория. Aliases действуют только в этом документе;
в соседних документах с теми же короткими aliases могут использоваться raw sources.

```text
R = decompiled/render-complete/readable/com/moonsworth/lunar/
P = R/client/
M = P/IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH/
C = P/COCIOCRRHIIRIROIHICIROOIIHCHIR/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/
U = C/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
L = U/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/
W = P/COCRHOOHOCCIIRORRHHCRCHOHHCHCI/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/
A = R/CRRRHIIOROHIIOHRHHHRHOHIHCROHC/
```

## Factory → native row → input

Имена в таблице — `.java` files с указанным prefix. `R`/`K` в последнем столбце
означают render method `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(drawContext,float,float,boolean)`
и keyboard method `CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(char,key)`, а не source prefix.
Номера строк относятся к readable files.

| Контрол | Factory source:line | Native row source | Render / input lines |
| --- | --- | --- | --- |
| Slider | `M/CCIHRCIHIIRIRCCRORROORHRRRICCC:141` | `U/IHIHROICRRHCROCIIIOOHIIHICORIH` | R 158; click 79; K 175; drag делегирован child |
| Color picker | `M/OOOIOHCCCRHHIIRHHIORRIOIRORICO:578` | `U/CRIHCRIRROOHHOHCCHOCIICHHIRRHR` | R 294; click 89; drag 375–424; K 465 |
| `MODIFIABLE_LIST`, generic | `L/CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC:91` | `L/ICOIIRIRRICCHHCCHRIHCHIROCOOHO` | R 122; click 149; K 173; scroll 144 |
| `MODIFIABLE_LIST`, `Set<String>` | `L/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC:83` | `L/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO` | R 154; click 188; K 216; scroll 183 |
| List dropdown, cyclic | `M/HRRIHIOIRHRCOCIHRHIRIHRROCOOHI:55` | `U/CORCRIRHROCICICHRHCIRCIHRHCIIO` | R 100; arrows 33/46; dispatch 63 |
| List dropdown, bounded | `M/IHRRIHORRHOCOIOROOCIHROHHCOIRH:57` | `U/IRIRRICCOHORHCCCIIOHOOCOIIROHI` | R 69; arrows 22/30; dispatch 38 |
| Enum dropdown | `M/OHICCRROROHOORIOHHOIHIHHIRCOHC:71` | `U/COCIOCRRHIIRIROIHICIROOIIHCHIR` | R 85; arrows 26/35; dispatch 48; reset 44 |
| Enum button row | `M/RCORHCHCCORHIOICHIHCOOHHHOOHHH:25` | `U/ORROHCOIIRHIHRRRICICIHOOCIOIRO` | R 68; click 34 |
| String dropdown, supplied list | `M/RRHICHRIRRRCORIIIOICHIOIROCCRO:53` | `U/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR` | R 93; arrows 22/41; dispatch 60; list через `Callable` |
| Keybind | `M/COOCOOOHIOOOOCHRIRIRORHOHIOCHR:90` | `U/IHRRIHORRHOCOIOROOCIHROHHCOIRH` | R 91; click 39; K 100 |
| Keybind с modifiers | `M/ROHRORIOICHORHHHCRCIIRRHCCCOIR:114` | `U/CRHICOOOCRHRIIHHOHHCRHICHIHROC` | R 97; click 46; K 108; Ctrl/Alt/Shift capture |
| Auto-hotkey text + binding | `M/OCOCOCCRHCHOHCCHOROCHRHOIIIIRR:49` | `U/ROHRORIOICHORHHHCRCIIRRHCCCOIR` | R 122; click 58; K 166; отдельный text editor |
| `MULTI_NUMBER` | `M/OICHIRCRICRRCCOCCIRIIOCOOHOHCR:90` | `U/HRCICCIHHCRCROOIHHCIIHRHOIHOOI` | R 137; click 54; K 156 |

Все 13 factory return expressions отдельно перечитаны coordinator. В частности,
string dropdown factory передаёт `null` вторым constructor argument; не следует
предполагать одинаковый parent argument у всех rows. `MODIFIABLE_LIST` factories
расположены в подкаталоге UI, поэтому их нельзя искать только среди `M` models.

Slider child — `U/IROOICRHIOHHCHCHOCCRCROCRRCOHR.java`: update 44,
render/drag 74. Color picker имеет свои hue/alpha/SV textures, hex editor,
presets/recent colors. Тип `DROPDOWN` не доказывает раскрывающийся popup:
перечисленные rows используют arrows либо enum buttons. `MULTI_NUMBER` и
modifiable lists имеют самостоятельные factories/owners.

Общая panel `C/OOOIOHCCCRHHIIRHHIORRIOIRORICO.java:31–40` получает options через
`CCHICOCIOIOCROOHOIORRCOOCHRRCI()` и создаёт rows через option factories,
передавая `null` в их parent parameter. Строки 51–86 размещают visible rows,
89–98 рисуют overlays/tooltips. Base row —
`U/HRHHIHCRCCIORIOOIIHROOIIRHIOHH.java:26`. Это отдельный native presentation
слой, а не JSON serialization или Web UI component inventory.

## SETTINGS route: установленная граница

| Участок | Exact source | Подтверждённый контракт |
| --- | --- | --- |
| Пункт меню | `W/OOOIOHCCCRHHIIRHHIORRIOIRORICO/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:54` | `gui.components.btnOptions` / `cog.svg` выбирает `SETTINGS` |
| Route enum | `W/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/RRHICHRIRRRCORIIIOICHIOIROCCRO.java:19,24–29` | Вызывает bridge getter `HIROCRRRRIOROOOCOHRIHICHCIRRIC()` и factory `CRRRHIIOROHIIOHRHHHRHOHIHCROHC(parent)`; `requiresAuthentication=false` |
| Factory declaration | `A/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.java:138` | Возвращает exact screen interface, а не concrete implementation |
| Screen interface | `A/ICOIIRIRRICCHHCCHRIHCHIROCOOHO/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO/HHIICHROIRHHCIRCIIOCOOHICCRIOC.java:9–14` | Extends screen bridge; default marker `Optional.of("Options")` |
| Dispatcher | `W/CIOOHHCHIIHOOIIRRIIHHRCOICOIOC/ICOIIRIRRICCHHCCHRIHCHIROCOOHO.java:86–88` | Queues `bridge$displayScreen(route.getInitScreen().apply(null))` |

Связь **`SETTINGS → общая native settings panel` не установлена**. Нельзя
подменять неизвестную bridge implementation найденной panel только по слову
settings или marker `Options`. Также это не утверждение, что bridge отсутствует
во всех возможных версиях/загрузчиках: установлен только предел проверенных
локальных static artifacts. Declaration bridge setter находится в
`A/OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.java:69`; его logging statement содержит
`[Bridge] Setting Bridge Implementation to …`, но runtime log/implementation
в этом анализе не получены.
