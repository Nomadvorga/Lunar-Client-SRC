tC0 = () => {
    const e = R6(),
      [t, r] = g.useState({ feather: [], badlion: [], dawn: [], maxImports: 0 }),
      [o, n] = g.useState(!1),
      [s, l] = g.useState(null),
      [a, c] = g.useState([]),
      [d, u] = g.useState(!1);
    S2(O.profileImport, r);
    const C = () => {
        O.profileImport.close();
      },
      h = (k) => {
        if (t[k].length > 0) return !0;
        const b = `${k}Detected`;
        return (e == null ? void 0 : e[b]) === !0;
      },
      p = (k) => {
        if (!h(k)) return "No profiles were found";
        const b = t[k].length;
        return b === 1 ? "1 profile found" : `${b} profiles found`;
      },
      m = (k) => {
        h(k) && (O.playClickSound(), c([]), l(k));
      },
      x = (k, b) => {
        (O.playClickSound(),
          c((S) =>
            b
              ? S.includes(k) || S.length >= t.maxImports
                ? S
                : [...S, k]
              : S.filter((M) => M !== k),
          ));
      },
      F = () => {
        s == null ||
          a.length === 0 ||
          d ||
          (O.playClickSound(), u(!0), O.profileImport.importProfiles(s, a).then(() => C()));
      };
    if (e != null && e.migration && !o)
      return i.jsx(ee, {
        onClose: C,
        width: "560px",
        title: "Import Your Settings",
        children: i.jsx(Ut, {
          style: { flexDirection: "column", flexWrap: "nowrap", height: "100%" },
          children: i.jsxs(W9, {
            style: { flex: 1, minHeight: 0 },
            children: [
              i.jsxs("div", {
                children: [
                  i.jsx(Z, {
                    color: "var(--colors-neutrals-space-11)",
                    fontSize: "14px",
                    fontStyling: "normal",
                    fontFamily: "modern",
                    fontWeight: "450",
                    lineHeight: "20px",
                    children: "We found profiles from another client.",
                  }),
                  i.jsx(Z, {
                    color: "var(--colors-neutrals-space-11)",
                    fontSize: "14px",
                    fontStyling: "normal",
                    fontFamily: "modern",
                    fontWeight: "450",
                    lineHeight: "20px",
                    children: "Would you like to import them as Lunar Client profiles?",
                  }),
                ],
              }),
              i.jsxs(r9, {
                children: [
                  i.jsx(i4, {}),
                  i.jsxs(i4, {
                    children: [
                      i.jsx(g2, { stretch: !1, type: "primary", text: "Not Now", onClick: C }),
                      i.jsx(g2, {
                        stretch: !1,
                        type: "success",
                        text: "Import",
                        icon: $(V.PI_DOWNLOAD_DOWN_SOLID, { width: "16px", height: "16px" }),
                        onClick: () => {
                          (O.playClickSound(), n(!0));
                        },
                      }),
                    ],
                  }),
                ],
              }),
            ],
          }),
        }),
      });
    if (s == null)
      return i.jsx(ee, {
        onClose: C,
        width: "660px",
        title: "Import Client Settings",
        children: i.jsx(Ut, {
          style: { flexDirection: "column", flexWrap: "nowrap", height: "100%" },
          children: i.jsxs(W9, {
            style: { flex: 1, minHeight: 0 },
            children: [
              i.jsx(Z, {
                color: "var(--colors-neutrals-space-11)",
                fontSize: "14px",
                fontStyling: "normal",
                fontFamily: "modern",
                fontWeight: "450",
                lineHeight: "20px",
                textAlign: "center",
                children: "Select the client you want to import from.",
              }),
              i.jsx(Ih, {
                children: Qu0.filter((k) => h(k)).map((k) =>
                  i.jsx(
                    Wt,
                    {
                      icon: eC0(k),
                      title: `Import from ${Yw[k]}`,
                      description: p(k),
                      onAction: () => m(k),
                    },
                    k,
                  ),
                ),
              }),
            ],
          }),
        }),
      });
    const y = t[s],
      w = t.maxImports < y.length && a.length >= t.maxImports;
    return i.jsx(G5, {
      onClose: C,
      children: i.jsx(o6, {
        resizeOptions: {
          minWidth: 480,
          minHeight: 380,
          maxWidth: 480,
          maxHeight: 380,
          initialWidth: 480,
          initialHeight: 380,
        },
        children: i.jsxs(Ut, {
          style: { flexDirection: "column", flexWrap: "nowrap", height: "100%" },
          children: [
            i.jsx($o, { onClick: C, title: `Import from ${Yw[s]}` }),
            i.jsxs(W9, {
              style: { flex: 1, minHeight: 0 },
              children: [
                i.jsx(Z, {
                  color: "var(--colors-neutrals-space-11)",
                  fontSize: "14px",
                  fontStyling: "normal",
                  fontFamily: "modern",
                  fontWeight: "450",
                  lineHeight: "15px",
                  textAlign: "left",
                  children:
                    t.maxImports === 0
                      ? "You have reached the maximum number of profiles. Delete a profile to import more."
                      : "Select the profiles you want to import.",
                }),
                i.jsxs("div", {
                  style: {
                    flex: 1,
                    minHeight: 0,
                    overflowY: "auto",
                    display: "flex",
                    flexDirection: "column",
                    alignItems: "flex-start",
                    gap: "var(--spacings-radii-2)",
                    width: "100%",
                  },
                  children: [
                    y.length === 0 &&
                      i.jsx(Z, {
                        color: "var(--colors-neutrals-space-11)",
                        fontSize: "14px",
                        fontStyling: "normal",
                        fontFamily: "modern",
                        fontWeight: "450",
                        lineHeight: "15px",
                        textAlign: "center",
                        children: "No profiles found",
                      }),
                    y.map((k) =>
                      i.jsx(
                        Re,
                        {
                          checked: a.includes(k.file),
                          onChange: (b) => x(k.file, b),
                          title: k.name,
                        },
                        k.file,
                      ),
                    ),
                  ],
                }),
                i.jsxs(r9, {
                  children: [
                    w &&
                      i.jsx(Z, {
                        color: "var(--colors-accents-redstone-red-alpha-11)",
                        fontSize: "14px",
                        fontStyling: "normal",
                        fontFamily: "modern",
                        fontWeight: "450",
                        lineHeight: "15px",
                        textAlign: "left",
                        children: "Profile limit reached",
                      }),
                    i.jsx(i4, {}),
                    i.jsxs(i4, {
                      children: [
                        i.jsx(g2, {
                          stretch: !1,
                          type: "primary",
                          text: "Back",
                          icon: $(V.PI_ARROW_LEFT_SQUARE_SOLID, { width: "16px", height: "16px" }),
                          onClick: () => {
                            (O.playClickSound(), l(null), c([]));
                          },
                        }),
                        i.jsx(g2, {
                          stretch: !1,
                          type: "success",
                          text: d
                            ? "Importing..."
                            : a.length > 0
                              ? `Import (${a.length})`
                              : "Import",
                          icon: $(V.PI_DOWNLOAD_DOWN_SOLID, { width: "16px", height: "16px" }),
                          onClick: F,
                        }),
                      ],
                    }),
                  ],
                }),
              ],
            }),
          ],
        }),
      }),
    });
  }