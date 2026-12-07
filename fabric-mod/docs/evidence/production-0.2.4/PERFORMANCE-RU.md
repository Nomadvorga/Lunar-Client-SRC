# Снег и межкадровые паузы: фактические измерения

Финальный JAR: `33d4fd87d06991e17634cfb6c5c3027badcdbbc296c44f32eefc0ad6f0caf9aa`, 71 650 612 bytes. Снег, frozen JS/CSS и исходные Ultralight animation/scroll timers сохранены. Прогоны выполнялись последовательно, без второго Minecraft или CPU benchmark. Сцена: Christmas home, 1920×1001, 4 секунды прогрева, 8 секунд browser callbacks; native profile захватывает около 8,7 секунды с небольшим хвостом раннера. Ввод программный; кадры — настоящий Minecraft framebuffer.

| Отдельный unprofiled прогон | Browser callbacks | Mean / p95 / max, мс | Пауз >50 мс |
| --- | ---: | ---: | ---: |
| [До исправлений](attempts/snow-cadence-before-20261207-01/result.json), `ff88cff1…` | 272 | 29,463 / 72 / 147 | 24 |
| [Только CPU upload](attempts/snow-cadence-after-20261207-01/result.json), `5ff41ed5…` | 279 | 28,620 / 72 / 93 | 25 |
| [Финальный](attempts/snow-cadence-final-20261207-01/result.json), `33d4fd87…` | 1892 | 4,227 / 8 / 20 | 0 |

Высокая частота callbacks браузера **не равна FPS на экране**. После увеличения native rendering cap браузер может сделать несколько шагов между игровыми кадрами. Поэтому отдельно сохраняются время между стартами Minecraft menu render и количество новых texture uploads:

| Profile | Rendered / uploaded | Межкадровый mean / p95 / max, мс | >33,33 мс | Refresh p95 / max, мс |
| --- | ---: | ---: | ---: | ---: |
| [CPU upload без остальных исправлений](attempts/snow-profile-after-20261207-01/result.json), `5ff41ed5…` | 365 / 305 | 23,884 / 90,582 / 180,000 | 28 | 101,140 / 152,433 |
| [Отложен скрытый settings refresh](attempts/snow-profile-active-refresh-20261207-01/result.json), `d14f2dbd…` | 518 / 470 | 16,757 / 17,589 / 22,658 | 0 | 6,400 / 7,927 |
| [Финальный, Java 21 / Loader 0.19.5](attempts/snow-profile-final-20261207-01/result.json), `33d4fd87…` | 523 / 523 | 16,741 / 17,555 / 22,833 | 0 | 6,031 / 6,818 |
| [Финальный, Java 25 / Loader 0.20.1 / ZGC](attempts/snow-profile-prism-final-20261207-01/result.json), `33d4fd87…` | 522 / 521 | 16,755 / 17,721 / 23,780 | 0 | 7,473 / 7,703 |

Одна CPU-оптимизация не устранила рывки. Профиль обнаружил экспорт тысяч скрытых settings каждые 100 мс; `refreshActive()` откладывает `mods/settings` вне активного окна, а вход в него и прямые mutations публикуют полные актуальные данные. Это устранило длинные паузы, но оставило чередование browser steps 17/33 мс при native cap 60. `WebEngine.setFPS(120)` обеспечил свежую web-текстуру на каждом кадре Java-21 capture и на 521 из 522 кадров Java-25 capture. Интерполяция готовых web-кадров не добавлялась.

До этого CPU-микробенчмарк translucent conversion/copy показал median 14,933 → 8,742 мс и allocation 7 687 976 → 432 bytes/frame. Он проверяет точную alpha-конверсию, row stride, ownership и настоящие `NativeImage` pixels, но не является измерением всей анимации; именно поэтому после него выполнялись игровые captures выше.

Все source hashes, планы, process receipts и полные интервалы сохранены рядом с результатами; [cadence-summary.json](checks/cadence-summary.json) содержит сокращённое машинное сравнение. Native stages измеряют CPU/driver wall time, без GPU execution. Короткие captures при 60 Hz не устанавливают плавность при 120/144/240 Hz, отсутствие любых будущих пауз или original runtime/pixel equivalence.
