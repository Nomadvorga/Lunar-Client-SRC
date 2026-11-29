_F0 = () => {
    const e = R6(),
      t = J1((x) => x.waypoint.server),
      r = J1((x) => x.waypoint.groups),
      o = J1((x) => x.waypoint.waypoints),
      [n, s] = g.useState(void 0);
    S2(O.player, s);
    const l = g.useMemo(
        () =>
          r.filter((x) => x.server && x.server == t).sort((x, F) => x.name.localeCompare(F.name)),
        [r, t],
      ),
      a = () => {
        (O.setScreen(U3.NULL), O.playClickSound());
      },
      [c, d] = g.useState(!1),
      [u, C] = g.useState(!0),
      [h, p] = g.useState(void 0),
      m = () => {
        (O.playClickSound(), d(!1), C(!0));
      };
    return (
      g.useEffect(() => {
        if (e.waypoint && e.waypoint.server in o) {
          const x = o[e.waypoint.server];
          if (e.waypoint.world in x) {
            const F = x[e.waypoint.world];
            e.waypoint.id in F && p(F[e.waypoint.id]);
          }
        }
      }, [e, o]),
      i.jsxs(i.Fragment, {
        children: [
          u &&
            i.jsx(Z91, {
              shown: !0,
              waypoint: h,
              server: t,
              onClose: a,
              handleDelete: a,
              player: n,
              groups: l,
              showBackground: !1,
              onCreateGroup: () => {
                (O.playClickSound(), d(!0), p(void 0), C(!1));
              },
            }),
          c && i.jsx(N91, { shown: c, onClose: m, group: null, handleDeleteGroup: () => {} }),
        ],
      })
    );
  }