Sx0 = () => {
    const [e, t] = g.useState(void 0),
      r = g.useRef(void 0),
      [o, n] = g.useState(0),
      [s, l] = g.useState(void 0);
    g.useLayoutEffect(() => {
      e && ((r.current = e), n((N) => N + 1));
    }, [e]);
    const a = [
        {
          name: "Rename",
          icon: $(V.PI_PENCIL_EDIT_SOLID, { width: "16px", height: "16px" }),
          onClick: () => l(r.current),
        },
        {
          name: "Quick View",
          icon: $(V.PI_PLAY_BIG_SOLID, { width: "16px", height: "16px" }),
          onClick: () => O.rewind.list.open(r.current.file, !0),
          hidden: !r.current || r.current.type === E4.PROJECT,
        },
        {
          name: "Open File Location",
          icon: $(V.PI_FOLDER_DEFAULT_SOLID, { width: "16px", height: "16px" }),
          onClick: () => {
            O.rewind.list.openLocation(r.current.file);
          },
        },
        {
          name: "Delete",
          icon: $(V.PI_DELETE_DUSTBIN02_SOLID, { width: "16px", height: "16px" }),
          onClick: () => y(r.current),
        },
      ],
      [c, d] = g.useState(""),
      [u, C] = g.useState(!1),
      [h, p] = g.useState(!1),
      [m, x] = g.useState(),
      [F, y] = g.useState(),
      [w, k] = g.useState(""),
      [b, S] = g.useState(void 0),
      [M, E] = g.useState(!1),
      j = g.useRef(null),
      R = (N, X, i1) => {
        const o1 = () => {
          N == E4.PROJECT ? O.rewind.list.open(X, !1) : (d(X), C(!1));
        };
        O.rewind.list.getMissingMods(i1).then((n1) => {
          if (n1.size > 0) {
            (B31({
              anchor: T31.TOP_LEFT,
              durationMs: 5e3,
              title: "Missing Mods",
              message: `The following mods are missing: ${Array.from(n1).join(", ")}`,
              type: I31.ERROR,
            }),
              x({
                title: "Missing Mods",
                message: "You are using different mods than the Rewind was recorded with.",
                missingMods: n1,
                onClick: () => {
                  (x(void 0), o1());
                },
              }));
            return;
          }
          o1();
        });
      },
      [A, P] = g.useState({ entries: [] }),
      [T, H] = g.useState({ options: [] });
    (S2(O.rewind.list, (N) => {
      P(N);
    }),
      S2(O.rewind.createProject, (N) => {
        H(N);
      }));
    const B = (N) => {
        if (N.name.toLowerCase().includes(w.toLowerCase())) return !0;
        for (const X of N.locations)
          if (
            X.id.toLowerCase().includes(w.toLowerCase()) ||
            X.name.toLowerCase().includes(w.toLowerCase())
          )
            return !0;
        return !1;
      },
      z = (N) =>
        b
          ? (b === "all" ||
              (b === "project" && N.type === E4.PROJECT) ||
              (b === "rewind" && N.type !== E4.PROJECT)) &&
            (N.compatible || M)
          : N.compatible,
      G = () => (b === "all" ? "All" : b === "project" ? "Projects" : "Rewinds"),
      U = A.entries
        .filter((N) => z(N) && B(N))
        .slice(0, b ? Number.MAX_VALUE : 20)
        .map((N) =>
          i.jsx(Sx, {
            entry: N,
            onClick: () => R(N.type, N.file, N.mods),
            setActionsVisible: t,
            wrap: b !== void 0,
          }),
        ),
      K = A.entries
        .filter((N) => N.type == E4.PROJECT && N.compatible && B(N))
        .slice(0, 20)
        .map((N) =>
          i.jsx(Sx, { entry: N, onClick: () => R(N.type, N.file, N.mods), setActionsVisible: t }),
        ),
      Y = A.entries
        .filter((N) => N.type != E4.PROJECT && N.compatible && B(N))
        .slice(0, 20)
        .map((N) =>
          i.jsx(Sx, { entry: N, onClick: () => R(N.type, N.file, N.mods), setActionsVisible: t }),
        ),
      q = () => {
        (O.playClickSound(), p(!1));
      };
    return i.jsx(Gf, {
      renderKey: "key-" + o,
      options: a,
      isVisible: e !== void 0,
      CSS: { width: "100%", height: "100%" },
      children: i.jsxs("div", {
        style: {
          background: "var(--colors-neutrals-space-1)",
          width: "100%",
          height: "100%",
          position: "absolute",
          overflowX: "hidden",
          padding: "20px",
          display: "flex",
          flexDirection: "column",
          gap: "10px",
        },
        children: [
          i.jsxs("div", {
            style: {
              display: "flex",
              justifyContent: "space-between",
              alignItems: "center",
              width: "100%",
              position: "relative",
            },
            children: [
              i.jsxs("div", {
                style: { display: "flex", alignItems: "center", gap: "8px" },
                children: [
                  i.jsx("img", { src: Z41, alt: "Rewind", style: { height: "30px" } }),
                  i.jsx(Z, {
                    color: "var(--colors-neutrals-space-12)",
                    textAlign: "center",
                    fontFamily: "modern",
                    fontSize: "24px",
                    fontStyling: "normal",
                    fontWeight: "700",
                    lineHeight: "normal",
                    children: "Rewind",
                  }),
                ],
              }),
              i.jsx(kx0, {
                children: i.jsx(j0, {
                  onChange: (N) => (k(N), N),
                  placeholder: "Search...",
                  icon: $(V.PI_SEARCH_DEFAULT_STROKE, { width: "16px", height: "16px" }),
                  stretch: !0,
                }),
              }),
              i.jsxs("div", {
                style: { display: "flex", gap: "10px" },
                children: [
                  i.jsx(Q0, {
                    icon: $(V.PI_SETTINGS02_SOLID),
                    onClick: () => {
                      (O.playClickSound(), p(!0));
                    },
                  }),
                  i.jsx(Q0, {
                    text: "Create Project",
                    icon: $(V.PI_PLUS_SQUARE_SOLID),
                    onClick: () => {
                      (O.playClickSound(), d("New Project"), C(!0));
                    },
                  }),
                  i.jsx(Nf, {
                    size: "lg",
                    onClick: () => {
                      (O.playClickSound(), O.setScreen(U3.NULL));
                    },
                  }),
                ],
              }),
            ],
          }),
          i.jsxs("div", {
            ref: j,
            style: {
              display: "flex",
              flexDirection: "column",
              gap: "10px",
              overflowY: "auto",
              height: "100%",
            },
            children: [
              b &&
                i.jsxs(i.Fragment, {
                  children: [
                    i.jsxs("div", {
                      style: {
                        position: "sticky",
                        top: "0",
                        display: "flex",
                        flexDirection: "row",
                        gap: "10px",
                        alignItems: "center",
                        justifyContent: "space-between",
                        background: "var(--colors-neutrals-space-1)",
                        zIndex: 1,
                        padding: "10px",
                      },
                      children: [
                        i.jsxs(A91, {
                          onClick: () => S(void 0),
                          children: [
                            i.jsx(J0, {
                              children: $(V.PI_CHEVRON_LEFT_STROKE, {
                                style: { marginRight: "-5px" },
                              }),
                            }),
                            i.jsx(Z, {
                              color: "var(--colors-neutrals-space-11)",
                              fontSize: "18px",
                              fontFamily: "modern",
                              children: "Back",
                            }),
                          ],
                        }),
                        i.jsxs("div", {
                          style: {
                            position: "absolute",
                            left: "50%",
                            transform: "translateX(-50%)",
                            display: "flex",
                            flexDirection: "row",
                            gap: "10px",
                            alignItems: "center",
                          },
                          children: [
                            i.jsx(Z, {
                              color: "var(--colors-neutrals-space-12)",
                              fontSize: "18px",
                              fontWeight: "600",
                              fontFamily: "modern",
                              children: G(),
                            }),
                            i.jsxs(Z, {
                              color: "var(--colors-neutrals-space-11)",
                              fontSize: "16px",
                              fontWeight: "450",
                              fontFamily: "modern",
                              children: ["(", U.length, ")"],
                            }),
                          ],
                        }),
                        i.jsx(Re, {
                          title: "Show Incompatible",
                          checked: M,
                          onChange: () => E(!M),
                        }),
                      ],
                    }),
                    i.jsx(yu, {
                      title: G(),
                      entries: U,
                      nothingTitle: "Nothing here",
                      nothingSubtitle: "",
                      onViewAllClick: () => S(void 0),
                      wrap: !0,
                      parentRef: j,
                    }),
                  ],
                }),
              !b &&
                i.jsxs(i.Fragment, {
                  children: [
                    U.length > 0 &&
                      i.jsx(yu, {
                        title: "Recent",
                        entries: U,
                        nothingTitle: "",
                        nothingSubtitle: "",
                        onViewAllClick: () => S("all"),
                        parentRef: j,
                      }),
                    i.jsx(yu, {
                      title: "Projects",
                      entries: K,
                      nothingTitle: "No Compatible Projects",
                      nothingSubtitle:
                        "Create a new Project from a Rewind or from scratch to get started",
                      onViewAllClick: () => S("project"),
                      parentRef: j,
                    }),
                    i.jsx(yu, {
                      title: "Rewinds",
                      entries: Y,
                      nothingTitle: "No Compatible Rewinds",
                      nothingSubtitle: "Start by recording a Rewind",
                      onViewAllClick: () => S("rewind"),
                      parentRef: j,
                    }),
                  ],
                }),
            ],
          }),
          c &&
            i.jsx(N41, {
              title: "Create Project",
              name: c,
              options: T.options,
              onClose: () => {
                (d(""), C(!1));
              },
              onQuickView: () => O.rewind.list.open(c, !0),
              onCreate: () => O.rewind.list.create(c),
              createProject: u,
            }),
          s &&
            i.jsx(wx0, {
              name: s.name,
              type: s.type,
              onClose: () => {
                l(void 0);
              },
              onRename: (N) => {
                (O.rewind.createProject.rename(s == null ? void 0 : s.file, N), l(void 0));
              },
            }),
          m &&
            i.jsx(Jw, {
              title: m.title,
              message: m.message,
              closeText: "Cancel",
              confirmText: "Open Anyway",
              onClose: () => x(void 0),
              onConfirm: m.onClick,
              children: i.jsxs("div", {
                style: { display: "flex", flexDirection: "column", gap: "10px", width: "100%" },
                children: [
                  i.jsx(Z, {
                    fontFamily: "modern",
                    fontSize: "16px",
                    color: "var(--colors-neutrals-space-11)",
                    children: "Missing mods:",
                  }),
                  i.jsx("div", {
                    style: { padding: "0 10px" },
                    children: Array.from(m.missingMods).map((N) =>
                      i.jsxs("div", {
                        style: { padding: "5px 0" },
                        children: [
                          i.jsx(
                            Z,
                            {
                              color: "var(--colors-neutrals-space-12)",
                              fontFamily: "modern",
                              fontSize: "16px",
                              children: N[0],
                            },
                            N[0],
                          ),
                          i.jsxs(
                            Z,
                            {
                              color: "var(--colors-neutrals-space-12)",
                              fontFamily: "modern",
                              fontSize: "14px",
                              children: [
                                i.jsx("span", {
                                  style: { color: "var(--colors-neutrals-space-11)" },
                                  children: "Version:",
                                }),
                                " ",
                                N[1],
                              ],
                            },
                            N[0] + "version",
                          ),
                        ],
                      }),
                    ),
                  }),
                ],
              }),
            }),
          h &&
            i.jsx(G5, {
              width: "900px",
              height: "600px",
              onClose: q,
              children: i.jsx(Ta, { scopes: [{ scope: U0.FEATURE, id: "REWIND" }], onClose: q }),
            }),
          F &&
            i.jsx(Jw, {
              title: `Delete "${F.name}"?`,
              message:
                "Are you sure you want to delete this " +
                Dk(F.type.toLowerCase()) +
                `?
This action cannot be undone.`,
              closeText: "Cancel",
              confirmText: "Delete",
              onClose: () => y(void 0),
              onConfirm: () => {
                (O.rewind.list.delete(F.file), y(void 0));
              },
            }),
        ],
      }),
    });
  }