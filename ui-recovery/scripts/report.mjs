import { readFile, writeFile, mkdir } from "node:fs/promises";
import path from "node:path";
import { fileURLToPath } from "node:url";
import { createHash } from "node:crypto";

const root = fileURLToPath(new URL("../", import.meta.url));
const ids = ["d2f97c959d3708b00306de66833674d608744c97", "b6d39b271abae35e95be9bdadf2270e908d59548"];
const lines = [
  "# Карта восстановленного веб-интерфейса", "",
  "Генерация: `npm run report`. Все позиции относятся к `readable/static/index.js` соответствующего canonical-пакета.", "",
  "Имена из минификатора сохранены. Названия экранов — навигационные метки, не восстановленные авторские имена.",
  "Срезы компонентов и shared-фрагменты **не standalone-модули**: зависимости и инициализация остаются в полном бандле.", "",
];
for (const id of ids) {
  const bundle = path.join(root, "canonical", id);
  const analysis = JSON.parse(await readFile(path.join(bundle, "analysis/index.json"), "utf8"));
  const manifest = JSON.parse(await readFile(path.join(bundle, "manifest.json"), "utf8"));
  const provenance = JSON.parse(await readFile(path.join(bundle, "provenance.json"), "utf8"));
  const source = await readFile(path.join(bundle, "readable/static/index.js"), "utf8");
  const reference = analysis.sources.find(item => item.path === "readable/static/index.js");
  if (createHash("sha256").update(source).digest("hex") !== reference.sha256) throw new Error("Analysis source hash mismatch");
  lines.push(`## ${id}`, "", `${manifest.files.length} файлов; ${analysis.topLevelDeclarations.length} top-level bindings; ${analysis.routes.length} маршрутов.`, "",
    "| Маршрут | Символ компонента | Строка объявления | Точный срез относительно пакета |",
    "| --- | --- | --- | --- |");
  for (const route of analysis.routes) {
    const symbol = route.component?.symbol;
    const declaration = analysis.topLevelDeclarations.find(item => item.symbol === symbol);
    const extract = analysis.extracts.find(item => item.symbol === symbol);
    lines.push(`| \`${route.path}\` | \`${symbol || "unresolved"}\` | ${declaration?.readable?.declaration.start.line ?? "—"} | ${extract ? `\`${extract.path}\`` : "нет отдельного объявления"} |`);
  }
  lines.push("", `Полный индекс: \`canonical/${id}/analysis/index.json\`.`,
    `Проверка ZIP/индекса: \`canonical/${id}/provenance.json\`.`, "");
  if (id === ids[0]) {
    const labels = {
      OC: "Общая оболочка меню: используется Home и Language, содержит верхнюю/нижнюю панели",
      JJ1: "Кнопка главного меню: текст, icon, badge, styling, onMouseDown",
      qn0: "Контексты UI, окна, z-index и общий контейнер",
      Yn0: "Диспетчер overlay: friends/accountSettings/themeSelector и другие",
      l0: "Базовый JS provider: имя/аргумент, data-event, native invoke + JSON.parse",
      B4: "Маркер provider для Redux-подписки",
      J70: "Объект JS-bridge с providers, subscriptions и запросами payload",
    };
    const directory = path.join(bundle, "analysis/shared");
    await mkdir(directory, { recursive: true });
    lines.push("### Общие GUI-фрагменты (аналитические подписи)", "", "| Символ | Строки | Назначение по коду |", "| --- | --- | --- |");
    for (const [symbol, label] of Object.entries(labels)) {
      const declaration = analysis.topLevelDeclarations.find(item => item.symbol === symbol);
      if (!declaration) throw new Error(`Missing shared symbol ${symbol}`);
      const range = declaration.readable.declaration;
      const slice = source.slice(range.start.offset, range.end.offset);
      await writeFile(path.join(directory, `${symbol}.js.txt`), slice, "utf8");
      lines.push(`| \`${symbol}\` | ${range.start.line}–${range.end.line} | ${label}; \`analysis/shared/${symbol}.js.txt\` |`);
    }
    lines.push("");
  }
  // Keep provenance available without copying its potentially lengthy excerpts into this map.
  if (!provenance) throw new Error("Missing provenance");
}
lines.push("## Java ↔ JS", "", "См. `evidence/java-bridge.md` и `evidence/java-bridge.json`: 56 providers, 14 методов основного bridge, 17 Java-маршрутов и 8 overlay ID из исходного JAR 2.22.6.", "",
  "`window.lunarInternalInvoke(provider, method, ...args)` возвращает Promise; providers могут декодировать JSON.",
  "`requestPayload(name, argument)` возвращает JSON-строку. Обновления идут в `data:name[-argument]` через CustomEvent.detail.",
  "Навигация использует hash-router, события `route` и `overlay`. Позиции и z-index окон зависят от runtime `uiState`.", "",
  "Оригинальный source map не найден; полное восстановление исходных имён/TS/JSX не доказано.", "");
await mkdir(path.join(root, "docs"), { recursive: true });
await writeFile(path.join(root, "docs/COMPONENTS.md"), lines.join("\n"), "utf8");
console.log("Wrote docs/COMPONENTS.md and seven exact shared GUI fragments.");
