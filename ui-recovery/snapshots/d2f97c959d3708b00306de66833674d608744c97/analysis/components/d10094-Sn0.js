Sn0 = () => {
    const e = n2(le),
      t = n2(kf),
      r = n2((P) => P.assetsclient),
      [o, n] = m.useState(void 0),
      [s, l] = m.useState(!1),
      [a, c] = m.useState(void 0),
      u = L9(),
      d = n2((P) => b7(P, "ingameUiTransparency")),
      [C, h] = m.useState(void 0),
      [g, v] = m.useState(void 0),
      [x, F] = m.useState((u == null ? void 0 : u.type) ?? $2.COSMETICS),
      [L, w] = m.useState(!1),
      y = n2((P) => b7(P, "showNewBubbles")),
      b = (P, I) => {
        (H.playClickSound(), h(void 0), v(I), F(P));
      },
      k = () => {
        if (C != null) return C;
        switch (x) {
          case $2.COSMETICS:
            return i.jsx(Go0, { type: g, selectFirstItem: L, showNewBubbles: y ?? !0 });
          case $2.EMOTES:
          case $2.JAMS:
            return i.jsx(en0, { activeTab: x });
          case $2.LUNARPLUS:
            return i.jsx(rn0, {});
          case $2.SPRAYS:
            return i.jsx(Mn0, {});
          case $2.SKIN_CHANGER:
            return i.jsx(xn0, { selectFirstItem: L });
          case $2.BADGES:
            return i.jsx(Fo0, {});
          case $2.OUTFITS:
            return i.jsx(un0, {});
          default:
            return i.jsx(i.Fragment, {});
        }
      },
      M = (P) => {
        h(P);
      },
      E = (P) => {
        v(P);
      },
      j = () =>
        x == $2.EMOTES
          ? "Shop Emotes"
          : x == $2.SPRAYS
            ? "Shop Sprays"
            : x == $2.LUNARPLUS
              ? "Purchase Lunar+"
              : x == $2.COSMETICS && g != null
                ? `Shop ${g.name}`
                : "Shop Cosmetics",
      O = () =>
        x == $2.EMOTES
          ? "category/emotes"
          : x == $2.SPRAYS
            ? "category/sprays"
            : x == $2.LUNARPLUS
              ? "category/plus"
              : x == $2.COSMETICS && g != null
                ? `category/${g.storeLinkName}`
                : "";
    return (
      m.useEffect(
        () => () => {
          (H.model.forceHighlightCosmetic(0),
            H.model.selectCosmetic(0),
            H.model.setToggleButtonHoveredState(!1));
        },
        [],
      ),
      (
        t.production
          ? r.state == e6.DISCONNECTED || r.cosmeticState == e6.DISCONNECTED || e == null
          : !1
      )
        ? i.jsx(OC, { minimal: !0, center: !0, children: i.jsx(pb, { text: "Connecting" }) })
        : i.jsxs(OC, {
            minimal: !0,
            center: !0,
            children: [
              i.jsxs(b4.Provider, {
                value: {
                  setSubType: E,
                  setTabOverride: M,
                  setTabType: b,
                  setSelectFirstItem: w,
                  setActiveTour: n,
                  selectedCosmeticId: a,
                  selectCosmeticId: (P) => {
                    c(P);
                  },
                },
                children: [
                  i.jsxs(x_2, {
                    isMainMenu: u.isMainMenu || !(d ?? !0),
                    onClose: () => {
                      H.setScreen(c6.NULL);
                    },
                    children: [
                      !(u != null && u.hideSidebar) &&
                        i.jsxs(Co0, {
                          shopLink: `https://store.lunarclient.com/${O()}`,
                          shopText: j(),
                          onSettings: () => {
                            l(!s);
                          },
                          children: [
                            i.jsx(no0, {
                              tab: x,
                              subType: g,
                              setActiveTab: b,
                              showNewBubbles: y ?? !0,
                            }),
                            i.jsx(io0, { tab: x, setActiveTab: b }),
                            i.jsx(go0, { tab: x, setActiveTab: b }),
                            i.jsx(mo0, { tab: x, setActiveTab: b }),
                            i.jsx(po0, { tab: x, setActiveTab: b }),
                            i.jsx(ho0, { tab: x, setActiveTab: b }),
                            i.jsx(oo0, { tab: x, setActiveTab: b }),
                          ],
                        }),
                      k(),
                    ],
                  }),
                  o && o,
                ],
              }),
              s && i.jsx(i31, { onClose: () => l(!1) }),
            ],
          })
    );
  }