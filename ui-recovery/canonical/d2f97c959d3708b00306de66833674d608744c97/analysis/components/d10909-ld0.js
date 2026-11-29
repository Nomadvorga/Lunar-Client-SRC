ld0 = () => {
    const e = L9(),
      [t, r] = m.useState(void 0);
    (v2(H.player, r), v2(H.waypoint.importExport, () => {}));
    const o = n2((s1) => b7(s1, "ingameUiTransparency")),
      n = n2((s1) => Ry(s1, "WAYPOINTS", "confirmDelete")),
      s = m.useRef(n);
    m.useEffect(() => {
      s.current = n;
    }, [n]);
    const [l, a] = m.useState(!1),
      [c, u] = m.useState(!1),
      [d, C] = m.useState(!1),
      [h, g] = m.useState(!1),
      [v, x] = m.useState(null),
      [F, L] = m.useState(!1),
      [w, y] = m.useState(null),
      [b, k] = m.useState(!1),
      [M, E] = m.useState(!1),
      [j, O] = m.useState(void 0),
      [A, P] = m.useState(!1),
      [I, T] = m.useState(null),
      B = n2((s1) => s1.waypoint.server),
      z = n2((s1) => s1.waypoint.groups),
      Y = n2((s1) => s1.waypoint.waypoints),
      [W, U] = m.useState(() => [B]),
      [q, G] = m.useState([]),
      N = m.useMemo(
        () =>
          z
            .filter((s1) => s1.server && W.includes(s1.server))
            .sort((s1, h1) => s1.name.localeCompare(h1.name)),
        [z, W],
      ),
      $ = m.useMemo(
        () =>
          z
            .filter((s1) => s1.server && s1.server == B)
            .sort((s1, h1) => s1.name.localeCompare(h1.name)),
        [z, B],
      ),
      o1 = m.useMemo(
        () =>
          W.flatMap((s1) => {
            const h1 = Y[s1] ?? {};
            return Object.entries(h1).flatMap(([c1, k1]) =>
              Object.values(k1).map((p1) => ({ waypoint: p1, worldKey: c1 })),
            );
          }),
        [Y, W],
      ),
      n1 = m.useMemo(() => {
        let s1 = o1;
        return (
          q.length > 0 &&
            (s1 = s1.filter(({ waypoint: h1 }) =>
              q.includes(kC.Death) ? h1.isDeathWaypoint : !1,
            )),
          s1
        );
      }, [o1, q]),
      i1 = m.useCallback(
        (s1) =>
          n1.filter(({ waypoint: h1, worldKey: c1 }) => {
            let k1;
            return (
              h1.dimension == 0
                ? (k1 = ve)
                : h1.dimension == -1
                  ? (k1 = c9)
                  : h1.dimension == 1
                    ? (k1 = u9)
                    : (k1 = xa[c1]),
              (k1 == null ? void 0 : k1.id) === s1
            );
          }).length,
        [n1, o1, B, W, q],
      ),
      [l1, m1] = m.useState({ overworld: 0, nether: 0, end: 0, total: 0, groups: [] });
    m.useEffect(() => {
      m1({
        overworld: i1(ve.id),
        nether: i1(c9.id),
        end: i1(u9.id),
        total: n1.length,
        groups: N.map((s1) => ({
          id: s1.id,
          count: n1.filter(({ waypoint: h1 }) => h1.groupId === s1.id).length,
        })),
      });
    }, [i1, n1, N]);
    const u1 = (s1) => {
        U((h1) => (h1.includes(s1) ? h1.filter((c1) => c1 !== s1) : [...h1, s1]));
      },
      e1 = (s1) => {
        G((h1) => (h1.includes(s1) ? h1.filter((c1) => c1 !== s1) : [...h1, s1]));
      },
      r1 = () => {
        (a(!1), H.playClickSound());
      },
      t1 = () => {
        (u(!1), H.playClickSound());
      },
      a1 = () => {
        (C(!1), H.playClickSound());
      },
      D1 = m.useCallback(() => {
        (k(!0), H.playClickSound());
      }, []),
      y1 = m.useCallback((s1) => {
        (y(s1), L(!0));
      }, []),
      z1 = m.useCallback((s1) => {
        (H.playClickSound(), x(s1), g(!0));
      }, []),
      V1 = m.useCallback((s1) => {
        (H.playClickSound(), E(!1), O(void 0));
        const h1 = s.current;
        h1 == null || h1
          ? (P(!0), T(s1))
          : H.waypoint.deleteWaypoint(s1.server, s1.location.world.name, s1.name);
      }, []),
      Q1 = () => {
        (H.playClickSound(), k(!1), L(!1), y(null), x(null));
      },
      O1 = () => {
        (H.playClickSound(), g(!1), x(null));
      },
      S1 = () => {
        (H.playClickSound(), P(!1), T(null));
      },
      B1 = () => {
        (H.playClickSound(), E(!1), O(void 0));
      },
      W1 = m.useMemo(() => Xu0(N, l1.groups, D1, y1, z1), [N, l1, D1, y1, z1]),
      M1 = m.useMemo(
        () =>
          z.map((s1) =>
            i.jsx(tO, {
              entry: s1.id,
              element: i.jsx(VH, {
                server: B,
                player: t,
                activeServers: W,
                onToggleServer: u1,
                activeTypes: q,
                onToggleType: e1,
                onDeleteWaypoint: V1,
                onEditWaypoint: (h1) => {
                  (O(h1), E(!0), H.playClickSound());
                },
                onAddWaypoint: () => {
                  (E(!0), H.playClickSound());
                },
                groups: z,
                selectedGroupId: s1.id,
              }),
            }),
          ),
        [B, t, W, u1, q, e1, V1, E, O, z],
      ),
      Y1 = m.useMemo(
        () =>
          i.jsx(tO, {
            entry: [Nw.id, ve.id, c9.id, u9.id],
            element: i.jsx(VH, {
              server: B,
              player: t,
              activeServers: W,
              onToggleServer: u1,
              activeTypes: q,
              onToggleType: e1,
              onDeleteWaypoint: V1,
              onEditWaypoint: (s1) => {
                (E(!0), O(s1), H.playClickSound());
              },
              onAddWaypoint: () => {
                (E(!0), H.playClickSound());
              },
              groups: z,
            }),
          }),
        [B, t, W, u1, q, e1, V1, E, O, z],
      ),
      [l2, f2] = m.useState(!1);
    m.useEffect(() => {
      H.waypoint.map
        .showMap()
        .then((s1) => {
          f2(!!s1);
        })
        .catch(() => {
          f2(!1);
        });
    }, []);
    const i2 = m.useMemo(
        () =>
          l2
            ? i.jsxs(i.Fragment, {
                children: [
                  i.jsxs(JA, {
                    children: [
                      i.jsx(Mb2, { children: i.jsx(Zv, {}) }),
                      i.jsxs(eO, { children: [Y1, M1] }),
                    ],
                  }),
                  i.jsx(Mb, {
                    children: i.jsxs(Cb2, { children: [i.jsx(Zv, {}), i.jsx($u0, {})] }),
                  }),
                ],
              })
            : i.jsxs(JA, { children: [i.jsx(Zv, {}), i.jsxs(eO, { children: [Y1, M1] })] }),
        [Y1, M1],
      ),
      [s2, e2] = m.useState(e.enabled && (e.locked == null || e.locked)),
      P1 = e.locked == null || e.locked;
    return i.jsxs(i.Fragment, {
      children: [
        i.jsxs(H6, {
          canDrag: !0,
          windowId: "navigator",
          isInGame: !e.isMainMenu && (o ?? !0),
          resizeOptions: Ru0,
          onClose: () => H.setScreen(c6.NULL),
          sidebarEntries: [
            {
              ...Nw,
              count: l1.total,
              entries: [
                { ...ve, count: l1.overworld },
                { ...c9, count: l1.nether },
                { ...u9, count: l1.end },
              ],
            },
            W1,
          ],
          sidebarHeader: i.jsx(cb2, {
            title: "Navigator",
            options: [
              {
                title: "Export waypoints",
                icon: Q(K.PI_UPLOAD_UP_STROKE),
                onClick: () => {
                  (H.playClickSound(), u(!0));
                },
              },
              {
                title: "Import waypoints",
                icon: Q(K.PI_DOWNLOAD_DOWN_STROKE),
                onClick: () => {
                  (H.playClickSound(), C(!0));
                },
              },
            ],
            onSettingsClick: () => {
              (H.playClickSound(), a(!0));
            },
          }),
          sidebarFooter:
            e.isMainMenu || !P1
              ? i.jsx(i.Fragment, {})
              : i.jsx(od0, {
                  onAddWaypoint: () => {
                    (H.playClickSound(), E(!0));
                  },
                }),
          banner: i.jsx(i.Fragment, {
            children:
              !s2 &&
              i.jsx(iQ2, {
                children: i.jsxs(sQ2, {
                  children: [
                    i.jsx(lQ2, {
                      onMouseDown: () => {
                        (e2(!0), H.playClickSound());
                      },
                      children: Q(K.PI_MULTIPLE_CROSS_CANCEL_DEFAULT_STROKE, {
                        width: "16px",
                        height: "16px",
                      }),
                    }),
                    Q(K.PI_EYE_OFF_SOLID, { width: "16px", height: "16px" }),
                    i.jsxs("div", {
                      style: {
                        display: "flex",
                        gap: "var(--spacings-radii-3)",
                        justifyContent: "center",
                        alignItems: "center",
                      },
                      children: [
                        i.jsx(Z, {
                          fontFamily: "modern",
                          color: "var(--colors-accents-redstone-red-9)",
                          fontSize: "16px",
                          fontWeight: "500",
                          lineHeight: "24px",
                          children: P1
                            ? "Waypoints are currently disabled"
                            : "Waypoints are currently disabled by the server",
                        }),
                        P1 &&
                          i.jsx(aQ2, {
                            onMouseDown: () => {
                              (e2(!0), H.playClickSound(), H.waypoint.setEnabled());
                            },
                            children: i.jsx(Z, {
                              fontFamily: "modern",
                              color: "var(--colors-accents-redstone-red-9)",
                              fontSize: "14px",
                              fontWeight: "450",
                              lineHeight: "20px",
                              children: "Click to Enable",
                            }),
                          }),
                      ],
                    }),
                  ],
                }),
              }),
          }),
          children: [
            i.jsx($X, { maxWidth: 825, children: i2 }),
            i.jsx(Be1, {
              shown: M,
              waypoint: j,
              server: B,
              onClose: B1,
              handleDelete: V1,
              player: t,
              groups: $,
              onCreateGroup: () => {
                (H.playClickSound(), k(!0), O(void 0), E(!1));
              },
              showBackground: !0,
            }),
          ],
        }),
        i.jsx(Yu0, { shown: l, onClose: r1 }),
        i.jsx(Gu0, { shown: c, onClose: t1 }),
        i.jsx(td0, { shown: d, onClose: a1 }),
        i.jsx(Ie1, { shown: b || F, onClose: Q1, group: w, handleDeleteGroup: z1 }),
        i.jsx(qu0, { shown: h, onClose: O1, group: v }),
        i.jsx(rd0, { shown: A, onClose: S1, waypoint: I }),
      ],
    });
  }