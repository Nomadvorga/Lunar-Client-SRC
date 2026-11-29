Kc0 = () => {
  const e = g.useRef(""),
    t = g.useRef(""),
    r = J1(s6),
    o = J1((x) => x.lang.available),
    n = J1((x) => x.lang.active),
    s = J1((x) => x.lang.default),
    l = J1((x) => x.lang.forceUnicode),
    a = J1((x) => x.lang.japaneseGlyphVariants),
    c = J1(Ia),
    d = J1((x) => rg(x.settings.general, "vanillaLanguageMenu")),
    [u, C] = g.useState(""),
    h = (x) => {
      ((e.current = x), C(x));
    };
  (g.useEffect(() => {
    ((t.current = n), h(n));
  }, [n]),
    g.useEffect(
      () => () => {
        e.current != "" &&
          t.current != e.current &&
          ((t.current = e.current), O.language.selectLanguage(e.current));
      },
      [],
    ));
  const p = {
      value: l,
      name: r("settings.forceUnicode"),
      description: r("settings.forceUnicodeDescription"),
      type: y0.TOGGLE,
      id: "",
      isDefault: !0,
      default: l,
      isHidden: !1,
      children: [],
    },
    m = {
      value: a,
      name: r("settings.japaneseGlyphVariants"),
      description: r("settings.japaneseGlyphVariantsDescription"),
      type: y0.TOGGLE,
      id: "",
      isDefault: !0,
      default: a,
      isHidden: !1,
      children: [],
    };
  return i.jsx(dh, {
    minimal: !0,
    children: i.jsx(GO2, {
      title: r("gui.components.languageSelectorTitle"),
      languagesLabel: r("gui.components.languages"),
      selectedLabel: r("gui.components.selected"),
      resetLabel: r("gui.components.resetToDefault"),
      searchLabel: r("gui.components.search"),
      exitTooltip: "Close",
      languages: o.map((x) => ({
        language: `${x.name} (${x.region})`,
        countryCode: x.code.split("_")[1],
        lunar: x.lunarSupported,
        selected: u.toLowerCase() == x.code.toLowerCase(),
        onMouseDown: () => {
          (O.playClickSound(), h(x.code));
        },
      })),
      onResetClick: () => {
        o.forEach((x) => {
          if (x.code.toLowerCase() === s.toLowerCase()) {
            (h(x.code), O.playClickSound());
            return;
          }
        });
      },
      onExitClick: () => {
        (O.playClickSound(), O.setScreen(U3.NULL));
      },
      forceUnicode: l,
      onForceUnicodeToggled: () => {
        (O.playClickSound(), O.language.setForceUnicode(!l));
      },
      options: i.jsxs(i.Fragment, {
        children: [
          i.jsx(
            $t,
            {
              scope: U0.GENERAL,
              option: p,
              onUpdate: () => {
                (O.playClickSound(), O.language.setForceUnicode(!l));
              },
              canHalf: !1,
            },
            "forceUnicode",
          ),
          c.minecraftVersion >= w7.v1_20_5 &&
            i.jsx(
              $t,
              {
                scope: U0.GENERAL,
                option: m,
                onUpdate: () => {
                  (O.playClickSound(), O.language.setJapaneseGlyphVariants(!a));
                },
                canHalf: !1,
              },
              "japaneseGlyphVariants",
            ),
          d &&
            i.jsx(
              $t,
              { scope: U0.GENERAL, option: { ...d, type: y0.TOGGLE }, canHalf: !1 },
              "vanillaLanguageMenu",
            ),
        ],
      }),
    }),
  });
}