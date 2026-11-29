FT = ({ wrapped: e }) => {
    const t = n2(B6),
      r = n2(le),
      [o, n] = m.useState([]),
      [s, l] = m.useState({ themes: [], theme: "", additions: [], year: 0, balloonHighscore: 0 }),
      [a, c] = m.useState([]),
      u = m.useRef(!1),
      [d, C] = m.useState([]),
      h = n2((L) => L.assetsclient),
      [g, v] = m.useState(!1);
    v2(H.home, (L) => {
      n(L.buttons);
    });
    const [x, F] = m.useState([]);
    return (
      v2(H.promotion, (L) => {
        L.promotions && F(L.promotions);
      }),
      v2(H.home.theme, (L) => {
        l(L);
        const w = L.themes.filter((y) => y.name == L.theme)[0] ?? L.themes[0];
        c([...L.additions, ...((w == null ? void 0 : w.additions) ?? [])]);
      }),
      v2(H.home.social, (L) => {
        ((u.current = L.connected), C(L.socials ?? []));
      }),
      m.useEffect(
        () => () => {
          H.home.radio.close();
        },
        [],
      ),
      m.useEffect(() => {
        if (!(a != null && a.includes("discordCta"))) {
          v(!1);
          return;
        }
        if (h.state != e6.READY || !u.current) {
          v(!1);
          return;
        }
        const L = d.find((w) => w.platform == "USER_SOCIAL_PLATFORM_DISCORD");
        L && L.linkedSocial ? (L.linkedSocial.community.leftAt ? v("join") : v(!1)) : v("link");
      }, [h.state, a, d]),
      i.jsx(OC, {
        minimal: e,
        children:
          !e &&
          i.jsxs(Mj2, {
            children: [
              " ",
              o &&
                o.length > 0 &&
                i.jsx(i.Fragment, {
                  children: i.jsxs(_j2, {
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
                        children: i.jsx(Fj2, {
                          halloween: s.theme == "halloween",
                          santaHat: a == null ? void 0 : a.includes("santaHat"),
                        }),
                      }),
                      o.map((L, w) =>
                        i.jsx(
                          JJ1,
                          {
                            halfWidth: w > 1 && o.length > 3,
                            badge: L.badge,
                            icon: L.icon,
                            text: t(L.id),
                            styling: L.style,
                            onMouseDown: () => {
                              H.onClick(L.id);
                            },
                          },
                          L.id,
                        ),
                      ),
                      i.jsxs(i.Fragment, {
                        children: [
                          (a == null ? void 0 : a.includes("wrapped")) &&
                            i.jsx(Ks, {
                              title: s.year + " Wrapped",
                              description: "View your year on Lunar Client!",
                              uuid: (r == null ? void 0 : r.uuid) ?? void 0,
                              onClick: () => H.home.theme.openWrapped(),
                            }),
                          x.includes(m8.PROMOTION_TYPE_VIDEO)
                            ? i.jsx(Yr0, {})
                            : i.jsx(dr0, { showDiscordCta: g, uuid: r == null ? void 0 : r.uuid }),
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