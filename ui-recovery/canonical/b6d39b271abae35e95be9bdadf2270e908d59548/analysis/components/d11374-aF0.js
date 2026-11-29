aF0 = () => {
    var o;
    const e = J1(tl0) ?? Z4.MAP,
      [t, r] = g.useState();
    return (
      S2(O.spiritLeap, (n) => {
        r(n);
      }),
      g.useEffect(
        () => (
          O.spiritLeap.showMap(e == Z4.MAP),
          () => {
            O.spiritLeap.showMap(!1);
          }
        ),
        [],
      ),
      i.jsx($20, {
        players:
          ((o = t == null ? void 0 : t.players) == null
            ? void 0
            : o
                .sort((n, s) => n.name.localeCompare(s.name))
                .sort((n, s) => n.class.localeCompare(s.class))
                .sort((n, s) => Number(lz(n)) - Number(lz(s)))
                .map((n) => ({
                  name: n.name,
                  uuid: n.uuid,
                  class: n.class,
                  level: n.level,
                  dead: n.dead,
                  onClick: () => {
                    O.spiritLeap.sendButtonPress(n.name);
                  },
                }))) ?? [],
        dungeonName: (t == null ? void 0 : t.floor) ?? "",
        dungeonIcon: cF0((t == null ? void 0 : t.floor) ?? ""),
        renderMap: () =>
          i.jsx(Zx0, {
            setRegion: ch(
              (n) => O.spiritLeap.setMap({ x: n.x, y: n.y, width: n.width, height: n.height }),
              16,
            ),
            onClick: () => {
              O.spiritLeap.sendMapPress();
            },
            onCloseMap: () => {},
            children: i.jsx(ng, { id: "spirit-leap-map" }),
          }),
        renderPlayer: (n, s) => {
          const l = Ck(n),
            a = !!n.dead;
          return s == Z4.MAP
            ? i.jsx("img", {
                src: `https://skins.mcstats.com/bust/${n.uuid}?disableCosmeticType=all`,
                alt: n.name,
                style: { filter: a ? "grayscale(100%)" : "none", opacity: a ? 0.5 : 1 },
              })
            : i.jsxs(i.Fragment, {
                children: [
                  i.jsx(r00, { children: l.icon }),
                  i.jsx("img", {
                    src: `https://skins.mcstats.com/body/front/${n.uuid}?disableCosmeticType=all`,
                    alt: n.name,
                    style: {
                      width: "100%",
                      height: "100%",
                      objectFit: "contain",
                      opacity: a ? 0.5 : 0.85,
                      filter: a ? "grayscale(100%)" : "none",
                    },
                  }),
                ],
              });
        },
        onTypeChange: (n) => {
          (O.spiritLeap.setDefault(n), O.spiritLeap.showMap(n == Z4.MAP));
        },
        onSettingsClick: () => {
          O.spiritLeap.settings();
        },
        onCloseClick: () => {
          O.spiritLeap.close();
        },
        defaultType: e,
        onFullscreen: (n) => {
          console.log(`Fullscreen: ${n}`);
        },
      })
    );
  }