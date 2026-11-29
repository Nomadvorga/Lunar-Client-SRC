ew0 = () => {
    const e = R6(),
      [t, r] = g.useState(void 0);
    (S2(O.player, r),
      S2(O.waypoint.importExport, () => {}),
      S2(O.waypoint.groupImportExport, () => {}));
    const o = J1((M1) => sr(M1, "ingameUiTransparency")),
      n = J1((M1) => Fk(M1, "WAYPOINTS", "confirmDelete")),
      s = g.useRef(n);
    g.useEffect(() => {
      s.current = n;
    }, [n]);
    const [l, a] = g.useState(!1),
      [c, d] = g.useState(!1),
      [u, C] = g.useState(!1),
      [h, p] = g.useState(!1),
      [m, x] = g.useState(!1),
      [F, y] = g.useState(!1),
      [w, k] = g.useState(null),
      [b, S] = g.useState(!1),
      [M, E] = g.useState(null),
      [j, R] = g.useState(!1),
      [A, P] = g.useState(!1),
      [T, H] = g.useState(void 0),
      [B, z] = g.useState(!1),
      [G, U] = g.useState(null),
      K = J1((M1) => M1.waypoint.server),
      Y = J1((M1) => M1.waypoint.groups),
      q = J1((M1) => M1.waypoint.waypoints),
      [N, X] = g.useState(() => [K]),
      [i1, o1] = g.useState([]),
      n1 = g.useMemo(
        () =>
          Y.filter((M1) => M1.visible && M1.server && N.includes(M1.server)).sort((M1, V1) =>
            M1.name.localeCompare(V1.name),
          ),
        [Y, N],
      ),
      C1 = g.useMemo(
        () =>
          Y.filter((M1) => M1.server && M1.server == K).sort((M1, V1) =>
            M1.name.localeCompare(V1.name),
          ),
        [Y, K],
      ),
      v1 = g.useMemo(
        () =>
          N.flatMap((M1) => {
            const V1 = q[M1] ?? {};
            return Object.entries(V1).flatMap(([_2, c2]) =>
              Object.values(c2).map((N1) => ({ waypoint: N1, worldKey: _2 })),
            );
          }),
        [q, N],
      ),
      d1 = g.useMemo(() => {
        let M1 = v1;
        return (
          i1.length > 0 &&
            (M1 = M1.filter(({ waypoint: V1 }) => {
              const _2 = (function () {
                switch (V1.type) {
                  case e9.MANUAL:
                    return V4.Manual;
                  case e9.DEATH:
                    return V4.Death;
                  case e9.SERVER:
                    return V4.Server;
                  case e9.QUICK:
                    return V4.Quick;
                }
              })();
              return !_2 || i1.includes(_2);
            })),
          M1
        );
      }, [v1, i1]),
      J = g.useCallback(
        (M1) =>
          d1.filter(({ waypoint: V1, worldKey: _2 }) => {
            let c2;
            return (
              V1.dimension == 0
                ? (c2 = U4)
                : V1.dimension == -1
                  ? (c2 = I9)
                  : V1.dimension == 1
                    ? (c2 = T9)
                    : (c2 = Ka[_2]),
              (c2 == null ? void 0 : c2.id) === M1
            );
          }).length,
        [d1, v1, K, N, i1],
      ),
      [r1, t1] = g.useState({ overworld: 0, nether: 0, end: 0, total: 0, groups: [] });
    g.useEffect(() => {
      t1({
        overworld: J(U4.id),
        nether: J(I9.id),
        end: J(T9.id),
        total: d1.length,
        groups: n1.map((M1) => ({
          id: M1.id,
          count: d1.filter(({ waypoint: V1 }) => V1.groupId === M1.id).length,
        })),
      });
    }, [J, d1, n1]);
    const c1 = (M1) => {
        X((V1) => (V1.includes(M1) ? V1.filter((_2) => _2 !== M1) : [...V1, M1]));
      },
      j1 = (M1) => {
        o1((V1) => (V1.includes(M1) ? V1.filter((_2) => _2 !== M1) : [...V1, M1]));
      },
      D1 = () => {
        (a(!1), O.playClickSound());
      },
      B1 = () => {
        (d(!1), O.playClickSound());
      },
      O1 = () => {
        (C(!1), O.playClickSound());
      },
      t2 = () => {
        (p(!1), O.playClickSound());
      },
      s2 = () => {
        (x(!1), O.playClickSound());
      },
      e2 = g.useCallback(() => {
        (R(!0), O.playClickSound());
      }, []),
      S1 = g.useCallback((M1) => {
        (E(M1), S(!0));
      }, []),
      T1 = g.useCallback((M1) => {
        (O.playClickSound(), O.waypoint.groupImportExport.copyWaypointGroups([{ id: M1.id }], !0));
      }, []),
      $1 = g.useCallback((M1) => {
        (O.playClickSound(), k(M1), y(!0));
      }, []),
      H1 = g.useCallback((M1) => {
        (O.playClickSound(), P(!1), H(void 0));
        const V1 = s.current;
        V1 == null || V1 ? (z(!0), U(M1)) : O.waypoint.deleteWaypoint(M1.id);
      }, []),
      Y1 = () => {
        (O.playClickSound(), R(!1), S(!1), E(null), k(null));
      },
      p2 = () => {
        (O.playClickSound(), y(!1), k(null));
      },
      n2 = () => {
        (O.playClickSound(), z(!1), U(null));
      },
      a2 = () => {
        (O.playClickSound(), P(!1), H(void 0));
      },
      G1 = g.useMemo(
        () =>
          kF0({
            groups: n1,
            entryCounts: r1.groups,
            onAdd: e2,
            onEdit: S1,
            onCopy: T1,
            onDelete: $1,
          }),
        [n1, r1, e2, S1, T1, $1],
      ),
      v2 = g.useMemo(
        () =>
          Y.map((M1) =>
            i.jsx(TO, {
              entry: M1.id,
              element: i.jsx(cz, {
                server: K,
                player: t,
                activeServers: N,
                onToggleServer: c1,
                activeTypes: i1,
                onToggleType: j1,
                onDeleteWaypoint: H1,
                onEditWaypoint: (V1) => {
                  (H(V1), P(!0), O.playClickSound());
                },
                onAddWaypoint: () => {
                  (P(!0), O.playClickSound());
                },
                groups: Y,
                selectedGroupId: M1.id,
              }),
            }),
          ),
        [K, t, N, c1, i1, j1, H1, P, H, Y],
      ),
      m1 = g.useMemo(
        () =>
          i.jsx(TO, {
            entry: [Sy.id, U4.id, I9.id, T9.id],
            element: i.jsx(cz, {
              server: K,
              player: t,
              activeServers: N,
              onToggleServer: c1,
              activeTypes: i1,
              onToggleType: j1,
              onDeleteWaypoint: H1,
              onEditWaypoint: (M1) => {
                (P(!0), H(M1), O.playClickSound());
              },
              onAddWaypoint: () => {
                (P(!0), O.playClickSound());
              },
              groups: Y,
            }),
          }),
        [K, t, N, c1, i1, j1, H1, P, H, Y],
      ),
      [F1, g1] = g.useState(!1);
    g.useEffect(() => {
      O.waypoint.map
        .showMap()
        .then((M1) => {
          g1(!!M1);
        })
        .catch(() => {
          g1(!1);
        });
    }, []);
    const l1 = g.useMemo(
        () =>
          F1
            ? i.jsxs(i.Fragment, {
                children: [
                  i.jsxs(jO, {
                    children: [
                      i.jsx(x_2, { children: i.jsx(Mx, {}) }),
                      i.jsxs(HO, { children: [m1, v2] }),
                    ],
                  }),
                  i.jsx(ob, {
                    children: i.jsxs(C_2, { children: [i.jsx(Mx, {}), i.jsx(ZF0, {})] }),
                  }),
                ],
              })
            : i.jsxs(jO, { children: [i.jsx(Mx, {}), i.jsxs(HO, { children: [m1, v2] })] }),
        [m1, v2],
      ),
      [s1, b1] = g.useState(e.enabled && (e.locked == null || e.locked)),
      a1 = e.locked == null || e.locked;
    return i.jsxs(i.Fragment, {
      children: [
        i.jsxs(o6, {
          canDrag: !0,
          windowId: "navigator",
          isInGame: !e.isMainMenu && (o ?? !0),
          resizeOptions: dF0,
          onClose: () => O.setScreen(U3.NULL),
          sidebarEntries: [
            {
              ...Sy,
              count: r1.total,
              entries: [
                { ...U4, count: r1.overworld },
                { ...I9, count: r1.nether },
                { ...T9, count: r1.end },
              ],
            },
            G1,
          ],
          sidebarHeader: i.jsx(U_2, {
            title: "Navigator",
            options: [
              {
                title: "Export waypoints",
                icon: $(V.PI_UPLOAD_UP_STROKE),
                onClick: () => {
                  (O.playClickSound(), d(!0));
                },
              },
              {
                title: "Import waypoints",
                icon: $(V.PI_DOWNLOAD_DOWN_STROKE),
                onClick: () => {
                  (O.playClickSound(), C(!0));
                },
              },
              {
                title: "Export waypoint groups",
                icon: $(V.PI_UPLOAD_UP_STROKE),
                onClick: () => {
                  (O.playClickSound(), p(!0));
                },
              },
              {
                title: "Import waypoint groups",
                icon: $(V.PI_DOWNLOAD_DOWN_STROKE),
                onClick: () => {
                  (O.playClickSound(), x(!0));
                },
              },
            ],
            onSettingsClick: () => {
              (O.playClickSound(), a(!0));
            },
          }),
          sidebarFooter:
            e.isMainMenu || !a1
              ? i.jsx(i.Fragment, {})
              : i.jsx(GF0, {
                  onAddWaypoint: () => {
                    (O.playClickSound(), P(!0));
                  },
                }),
          banner: i.jsx(i.Fragment, {
            children:
              !s1 &&
              i.jsx(h30, {
                children: i.jsxs(f30, {
                  children: [
                    i.jsx(g30, {
                      onMouseDown: () => {
                        (b1(!0), O.playClickSound());
                      },
                      children: $(V.PI_MULTIPLE_CROSS_CANCEL_DEFAULT_STROKE, {
                        width: "16px",
                        height: "16px",
                      }),
                    }),
                    $(V.PI_EYE_OFF_SOLID, { width: "16px", height: "16px" }),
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
                          children: a1
                            ? "Waypoints are currently disabled"
                            : "Waypoints are currently disabled by the server",
                        }),
                        a1 &&
                          i.jsx(p30, {
                            onMouseDown: () => {
                              (b1(!0), O.playClickSound(), O.waypoint.setEnabled());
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
            i.jsx(JQ, { maxWidth: 825, children: l1 }),
            i.jsx(Z91, {
              shown: A,
              waypoint: T,
              server: K,
              onClose: a2,
              handleDelete: H1,
              player: t,
              groups: C1,
              onCreateGroup: () => {
                (O.playClickSound(), R(!0), H(void 0), P(!1));
              },
              showBackground: !0,
            }),
          ],
        }),
        i.jsx(UF0, { shown: l, onClose: D1 }),
        i.jsx(WF0, { shown: c, onClose: B1 }),
        i.jsx(HF0, { shown: u, onClose: O1 }),
        i.jsx(jF0, { shown: h, onClose: t2 }),
        i.jsx(RF0, { shown: m, onClose: s2 }),
        i.jsx(N91, { shown: j || b, onClose: Y1, group: M, handleDeleteGroup: $1 }),
        i.jsx(SF0, { shown: F, onClose: p2, group: w }),
        i.jsx(KF0, { shown: B, onClose: n2, waypoint: G }),
      ],
    });
  }