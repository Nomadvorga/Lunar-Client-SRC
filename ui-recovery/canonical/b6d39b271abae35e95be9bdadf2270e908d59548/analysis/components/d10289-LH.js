LH = ({ wrapped: e }) => {
    const t = g.useRef(!1),
      r = J1(s6),
      o = J1(c4),
      n = J1((y) => y.assetsclient),
      [s, l] = g.useState([]),
      [a, c] = g.useState({ themes: [], theme: "", additions: [], year: 0, balloonHighscore: 0 }),
      [d, u] = g.useState([]),
      [C, h] = g.useState([]),
      [p, m] = g.useState(!1);
    S2(O.home, (y) => {
      l(y.buttons);
    });
    const [x, F] = g.useState([]);
    return (
      S2(O.promotion, (y) => {
        y.promotions && F(y.promotions);
      }),
      S2(O.home.theme, (y) => {
        c(y);
        const w = y.themes.filter((k) => k.name == y.theme)[0] ?? y.themes[0];
        u([...y.additions, ...((w == null ? void 0 : w.additions) ?? [])]);
      }),
      S2(O.home.social, (y) => {
        ((t.current = y.connected), h(y.socials ?? []));
      }),
      g.useEffect(
        () => () => {
          O.home.radio.close();
        },
        [],
      ),
      g.useEffect(() => {
        if (!(d != null && d.includes("discordCta"))) {
          m(!1);
          return;
        }
        if (n.state != M3.READY || !t.current) {
          m(!1);
          return;
        }
        const y = C.find((w) => w.platform == "USER_SOCIAL_PLATFORM_DISCORD");
        y && y.linkedSocial ? (y.linkedSocial.community.leftAt ? m("join") : m(!1)) : m("link");
      }, [n.state, d, C]),
      i.jsx(dh, {
        minimal: e,
        children:
          !e &&
          i.jsxs(pP2, {
            children: [
              " ",
              s &&
                s.length > 0 &&
                i.jsx(i.Fragment, {
                  children: i.jsxs(CP2, {
                    style: { gap: "8px", position: "relative", pointerEvents: "all" },
                    children: [
                      i.jsx("div", {
                        style: {
                          display: "flex",
                          width: "100%",
                          alignItems: "center",
                          justifyContent: "center",
                          position: "absolute",
                          top: "-18px",
                          transform: "translateY(-100%)",
                        },
                        children: i.jsx(nP2, {
                          halloween: a.theme == "halloween",
                          santaHat: d == null ? void 0 : d.includes("santaHat"),
                        }),
                      }),
                      i.jsxs("div", {
                        style: {
                          display: "flex",
                          flexDirection: "row",
                          flexWrap: "wrap",
                          alignItems: "center",
                          gap: "18px",
                        },
                        children: [
                          i.jsx("div", {
                            style: {
                              display: "flex",
                              flexDirection: "row",
                              flexWrap: "wrap",
                              alignItems: "center",
                              gap: "8px",
                            },
                            children: s.map((y, w) =>
                              i.jsx(
                                Z02,
                                {
                                  halfWidth: w > 1 && s.length > 3,
                                  badge: y.badge,
                                  icon: y.icon,
                                  text: r(y.id),
                                  styling: y.style,
                                  onMouseDown: () => {
                                    O.onClick(y.id);
                                  },
                                },
                                y.id,
                              ),
                            ),
                          }),
                          (d == null ? void 0 : d.includes("wrapped")) &&
                            i.jsx(yl, {
                              title: a.year + " Wrapped",
                              description: "View your year on Lunar Client!",
                              uuid: (o == null ? void 0 : o.uuid) ?? void 0,
                              onClick: () => O.home.theme.openWrapped(),
                            }),
                          x.includes(Gt.PROMOTION_TYPE_VIDEO)
                            ? i.jsx(Bc0, { uuid: o == null ? void 0 : o.uuid })
                            : i.jsx(qa0, { showDiscordCta: p, uuid: o == null ? void 0 : o.uuid }),
                        ],
                      }),
                    ],
                  }),
                }),
            ],
          }),
      })
    );
  }