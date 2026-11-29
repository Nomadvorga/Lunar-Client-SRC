Ou0 = () => {
    var o;
    const [e, t] = m.useState(),
      r = n2(Ot0) ?? me.MAP;
    return (
      v2(H.spiritLeap, (n) => {
        t(n);
      }),
      m.useEffect(
        () => (
          H.spiritLeap.showMap(r == me.MAP),
          () => {
            H.spiritLeap.showMap(!1);
          }
        ),
        [],
      ),
      i.jsx(WX2, {
        players:
          ((o = e == null ? void 0 : e.players) == null
            ? void 0
            : o
                .sort((n, s) => n.name.localeCompare(s.name))
                .sort((n, s) => n.class.localeCompare(s.class))
                .map((n) => ({
                  name: n.name,
                  uuid: n.uuid,
                  class: n.class,
                  level: n.level,
                  onClick: () => {
                    H.spiritLeap.sendButtonPress(n.name);
                  },
                }))) ?? [],
        dungeonName: (e == null ? void 0 : e.floor) ?? "",
        dungeonIcon: Pu0((e == null ? void 0 : e.floor) ?? ""),
        renderMap: () =>
          i.jsx(pu0, {
            setRegion: ms(
              (n) => H.spiritLeap.setMap({ x: n.x, y: n.y, width: n.width, height: n.height }),
              16,
            ),
            onClick: () => {
              H.spiritLeap.sendMapPress();
            },
            onCloseMap: () => {},
            children: i.jsx(Hy, { id: "spirit-leap-map" }),
          }),
        renderPlayer: (n, s) => {
          const l = Sy(n);
          return (
            console.log(l.name),
            s == me.MAP
              ? i.jsx("img", {
                  src: `https://skins.mcstats.com/bust/${n.uuid}?disableCosmeticType=all`,
                  alt: n.name,
                  style: {
                    filter: l.name.toString() == "Dead" ? "grayscale(100%)" : "none",
                    opacity: l.name == "Dead" ? 0.5 : 1,
                  },
                })
              : i.jsxs(i.Fragment, {
                  children: [
                    i.jsx(LX2, { children: l.icon }),
                    i.jsx("img", {
                      src: `https://skins.mcstats.com/body/front/${n.uuid}?disableCosmeticType=all`,
                      alt: n.name,
                      style: {
                        width: "100%",
                        height: "100%",
                        objectFit: "contain",
                        opacity: l.name == "Dead" ? 0.5 : 0.85,
                        filter: l.name == "Dead" ? "grayscale(100%)" : "none",
                      },
                    }),
                  ],
                })
          );
        },
        onTypeChange: (n) => {
          (H.spiritLeap.setDefault(n), H.spiritLeap.showMap(n == me.MAP));
        },
        onSettingsClick: () => {
          H.spiritLeap.settings();
        },
        onCloseClick: () => {
          H.spiritLeap.close();
        },
        defaultType: r,
        onFullscreen: (n) => {
          console.log(`Fullscreen: ${n}`);
        },
      })
    );
  }