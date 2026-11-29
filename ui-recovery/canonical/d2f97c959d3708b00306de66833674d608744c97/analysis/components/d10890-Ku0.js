Ku0 = () => {
    const [e, t] = m.useState(void 0);
    v2(H.player, t);
    const r = L9(),
      o = n2((x) => x.waypoint.server),
      n = n2((x) => x.waypoint.groups),
      s = n2((x) => x.waypoint.waypoints),
      l = m.useMemo(
        () =>
          n.filter((x) => x.server && x.server == o).sort((x, F) => x.name.localeCompare(F.name)),
        [n, o],
      ),
      a = () => {
        (H.setScreen(c6.NULL), H.playClickSound());
      },
      [c, u] = m.useState(!1),
      [d, C] = m.useState(!0),
      [h, g] = m.useState(void 0),
      v = () => {
        (H.playClickSound(), u(!1), C(!0));
      };
    return (
      m.useEffect(() => {
        if (r.waypoint && r.waypoint.server in s) {
          const x = s[r.waypoint.server];
          if (r.waypoint.world in x) {
            const F = x[r.waypoint.world];
            r.waypoint.name in F && g(F[r.waypoint.name]);
          }
        }
      }, [r, s]),
      i.jsxs(i.Fragment, {
        children: [
          d &&
            i.jsx(Be1, {
              shown: !0,
              waypoint: h,
              server: o,
              onClose: a,
              handleDelete: a,
              player: e,
              groups: l,
              showBackground: !1,
              onCreateGroup: () => {
                (H.playClickSound(), u(!0), g(void 0), C(!1));
              },
            }),
          c && i.jsx(Ie1, { shown: c, onClose: v, group: null, handleDeleteGroup: () => {} }),
        ],
      })
    );
  }