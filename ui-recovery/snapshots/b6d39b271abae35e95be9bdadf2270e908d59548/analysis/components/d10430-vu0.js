vu0 = () => {
    const e = R6(),
      t = J1(c4),
      r = J1(Ia),
      o = J1((P) => P.assetsclient),
      n = J1((P) => sr(P, "ingameUiTransparency")),
      s = J1((P) => sr(P, "showNewBubbles")),
      [l, a] = g.useState(void 0),
      [c, d] = g.useState(!1),
      [u, C] = g.useState(void 0),
      [h, p] = g.useState(void 0),
      [m, x] = g.useState(void 0),
      [F, y] = g.useState((e == null ? void 0 : e.type) ?? i0.COSMETICS),
      [w, k] = g.useState(!1),
      b = (P, T) => {
        (O.playClickSound(), p(void 0), x(T), y(P));
      },
      S = () => {
        if (h != null) return h;
        switch (F) {
          case i0.COSMETICS:
            return i.jsx(Bd0, { type: m, selectFirstItem: w, showNewBubbles: s ?? !0 });
          case i0.EMOTES:
          case i0.JAMS:
            return i.jsx(Kd0, { activeTab: F });
          case i0.LUNARPLUS:
            return i.jsx(Yd0, {});
          case i0.SPRAYS:
            return i.jsx(mu0, {});
          case i0.SKIN_CHANGER:
            return i.jsx(gu0, { selectFirstItem: w });
          case i0.BADGES:
            return i.jsx(Cd0, {});
          case i0.OUTFITS:
            return i.jsx(eu0, {});
          default:
            return i.jsx(i.Fragment, {});
        }
      },
      M = (P) => {
        p(P);
      },
      E = (P) => {
        x(P);
      },
      j = () =>
        F == i0.EMOTES
          ? "Shop Emotes"
          : F == i0.SPRAYS
            ? "Shop Sprays"
            : F == i0.LUNARPLUS
              ? "Purchase Lunar+"
              : F == i0.COSMETICS && m != null
                ? `Shop ${m.name}`
                : "Shop Cosmetics",
      R = () =>
        F == i0.EMOTES
          ? "category/emotes"
          : F == i0.SPRAYS
            ? "category/sprays"
            : F == i0.LUNARPLUS
              ? "category/plus"
              : F == i0.COSMETICS && m != null
                ? `category/${m.storeLinkName}`
                : "";
    return (
      g.useEffect(
        () => () => {
          (O.model.forceHighlightCosmetic(0),
            O.model.selectCosmetic(0),
            O.model.setToggleButtonHoveredState(!1));
        },
        [],
      ),
      (
        r.production
          ? o.state == M3.DISCONNECTED || o.cosmeticState == M3.DISCONNECTED || t == null
          : !1
      )
        ? i.jsx(dh, { minimal: !0, center: !0, children: i.jsx(rb, { text: "Connecting" }) })
        : i.jsxs(dh, {
            minimal: !0,
            center: !0,
            children: [
              i.jsxs($3.Provider, {
                value: {
                  setSubType: E,
                  setTabOverride: M,
                  setTabType: b,
                  setSelectFirstItem: k,
                  setActiveTour: a,
                  selectedCosmeticId: u,
                  selectCosmeticId: (P) => {
                    C(P);
                  },
                },
                children: [
                  i.jsxs(rb2, {
                    isMainMenu: e.isMainMenu || !(n ?? !0),
                    onClose: () => {
                      O.setScreen(U3.NULL);
                    },
                    children: [
                      !(e != null && e.hideSidebar) &&
                        i.jsxs(rd0, {
                          shopLink: `https://store.lunarclient.com/${R()}`,
                          shopText: j(),
                          onSettings: () => {
                            d(!c);
                          },
                          children: [
                            i.jsx($c0, {
                              tab: F,
                              subType: m,
                              setActiveTab: b,
                              showNewBubbles: s ?? !0,
                            }),
                            i.jsx(Yc0, { tab: F, setActiveTab: b }),
                            i.jsx(id0, { tab: F, setActiveTab: b }),
                            i.jsx(ld0, { tab: F, setActiveTab: b }),
                            i.jsx(sd0, { tab: F, setActiveTab: b }),
                            i.jsx(nd0, { tab: F, setActiveTab: b }),
                            i.jsx(Gc0, { tab: F, setActiveTab: b }),
                          ],
                        }),
                      S(),
                    ],
                  }),
                  l && l,
                ],
              }),
              c && i.jsx(n41, { onClose: () => d(!1) }),
            ],
          })
    );
  }