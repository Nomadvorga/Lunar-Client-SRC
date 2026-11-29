ro0 = () => {
  const e = n2(B6),
    t = n2((C) => C.lang.available),
    r = n2((C) => C.lang.active),
    o = n2((C) => C.lang.default),
    n = n2((C) => C.lang.forceUnicode),
    s = m.useRef(""),
    l = m.useRef(""),
    [a, c] = m.useState(""),
    u = (C) => {
      ((s.current = C), c(C));
    };
  (m.useEffect(() => {
    ((l.current = r), u(r));
  }, [r]),
    m.useEffect(
      () => () => {
        s.current != "" &&
          l.current != s.current &&
          ((l.current = s.current), H.language.selectLanguage(s.current));
      },
      [],
    ));
  const d = {
    value: n,
    name: e("settings.forceUnicode"),
    description: e("settings.forceUnicodeDescription"),
    type: f0.TOGGLE,
    id: "",
    isDefault: !1,
    default: !1,
    isHidden: !1,
    children: [],
  };
  return i.jsx(OC, {
    minimal: !0,
    children: i.jsx(cD2, {
      title: e("gui.components.languageSelectorTitle"),
      languagesLabel: e("gui.components.languages"),
      selectedLabel: e("gui.components.selected"),
      resetLabel: e("gui.components.resetToDefault"),
      searchLabel: e("gui.components.search"),
      exitTooltip: "Close",
      languages: t.map((C) => ({
        language: `${C.name} (${C.region})`,
        countryCode: C.code.split("_")[1],
        lunar: C.lunarSupported,
        selected: a.toLowerCase() == C.code.toLowerCase(),
        onMouseDown: () => {
          (H.playClickSound(), u(C.code));
        },
      })),
      onResetClick: () => {
        t.forEach((C) => {
          if (C.code.toLowerCase() === o.toLowerCase()) {
            (u(C.code), H.playClickSound());
            return;
          }
        });
      },
      onExitClick: () => {
        (H.playClickSound(), H.setScreen(c6.NULL));
      },
      forceUnicode: n,
      onForceUnicodeToggled: () => {
        (H.playClickSound(), H.language.setForceUnicode(!n));
      },
      options: i.jsx(
        Fn,
        {
          scope: H0.GENERAL,
          option: d,
          onUpdate: () => {
            (H.playClickSound(), H.language.setForceUnicode(!n));
          },
          canHalf: !1,
        },
        "forceUnicode",
      ),
    }),
  });
}