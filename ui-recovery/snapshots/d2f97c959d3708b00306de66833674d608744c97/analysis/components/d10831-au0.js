au0 = () => {
    const [e, t] = m.useState(void 0),
      r = m.useRef(void 0),
      [o, n] = m.useState(0),
      [s, l] = m.useState(void 0);
    m.useLayoutEffect(() => {
      e && ((r.current = e), n((N) => N + 1));
    }, [e]);
    const a = [
        {
          name: "Rename",
          icon: Q(K.PI_PENCIL_EDIT_SOLID, { width: "16px", height: "16px" }),
          onClick: () => l(r.current),
        },
        {
          name: "Quick View",
          icon: Q(K.PI_PLAY_BIG_SOLID, { width: "16px", height: "16px" }),
          onClick: () => H.rewind.list.open(r.current.file, !0),
          hidden: !r.current || r.current.type === ee.PROJECT,
        },
        {
          name: "Open File Location",
          icon: Q(K.PI_FOLDER_DEFAULT_SOLID, { width: "16px", height: "16px" }),
          onClick: () => {
            H.rewind.list.openLocation(r.current.file);
          },
        },
        {
          name: "Delete",
          icon: Q(K.PI_DELETE_DUSTBIN02_SOLID, { width: "16px", height: "16px" }),
          onClick: () => L(r.current),
        },
      ],
      [c, u] = m.useState(""),
      [d, C] = m.useState(!1),
      [h, g] = m.useState(!1),
      [v, x] = m.useState(),
      [F, L] = m.useState(),
      [w, y] = m.useState(""),
      [b, k] = m.useState(void 0),
      [M, E] = m.useState(!1),
      j = m.useRef(null),
      O = (N, $, o1) => {
        const n1 = () => {
          N == ee.PROJECT ? H.rewind.list.open($, !1) : (u($), C(!1));
        };
        H.rewind.list.getMissingMods(o1).then((i1) => {
          if (i1.size > 0) {
            (U01({
              anchor: W01.TOP_LEFT,
              durationMs: 5e3,
              title: "Missing Mods",
              message: `The following mods are missing: ${Array.from(i1).join(", ")}`,
              type: V01.ERROR,
            }),
              x({
                title: "Missing Mods",
                message: "You are using different mods than the Rewind was recorded with.",
                missingMods: i1,
                onClick: () => {
                  (x(void 0), n1());
                },
              }));
            return;
          }
          n1();
        });
      },
      [A, P] = m.useState({ entries: [] }),
      [I, T] = m.useState({ options: [] });
    (v2(H.rewind.list, (N) => {
      P(N);
    }),
      v2(H.rewind.createProject, (N) => {
        T(N);
      }));
    const B = (N) => {
        if (N.name.toLowerCase().includes(w.toLowerCase())) return !0;
        for (const $ of N.locations)
          if (
            $.id.toLowerCase().includes(w.toLowerCase()) ||
            $.name.toLowerCase().includes(w.toLowerCase())
          )
            return !0;
        return !1;
      },
      z = (N) =>
        b
          ? (b === "all" ||
              (b === "project" && N.type === ee.PROJECT) ||
              (b === "rewind" && N.type !== ee.PROJECT)) &&
            (N.compatible || M)
          : N.compatible,
      Y = () => (b === "all" ? "All" : b === "project" ? "Projects" : "Rewinds"),
      W = A.entries
        .filter((N) => z(N) && B(N))
        .slice(0, b ? Number.MAX_VALUE : 20)
        .map((N) =>
          i.jsx(Wv, {
            entry: N,
            onClick: () => O(N.type, N.file, N.mods),
            setActionsVisible: t,
            wrap: b !== void 0,
          }),
        ),
      U = A.entries
        .filter((N) => N.type == ee.PROJECT && N.compatible && B(N))
        .slice(0, 20)
        .map((N) =>
          i.jsx(Wv, { entry: N, onClick: () => O(N.type, N.file, N.mods), setActionsVisible: t }),
        ),
      q = A.entries
        .filter((N) => N.type != ee.PROJECT && N.compatible && B(N))
        .slice(0, 20)
        .map((N) =>
          i.jsx(Wv, { entry: N, onClick: () => O(N.type, N.file, N.mods), setActionsVisible: t }),
        ),
      G = () => {
        (H.playClickSound(), g(!1));
      };
    return i.jsx(ff, {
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
                  i.jsx("img", { src: D31, alt: "Rewind", style: { height: "30px" } }),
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
              i.jsx(lu0, {
                children: i.jsx(k0, {
                  onChange: (N) => (y(N), N),
                  placeholder: "Search...",
                  icon: Q(K.PI_SEARCH_DEFAULT_STROKE, { width: "16px", height: "16px" }),
                  stretch: !0,
                }),
              }),
              i.jsxs("div", {
                style: { display: "flex", gap: "10px" },
                children: [
                  i.jsx(B0, {
                    icon: Q(K.PI_SETTINGS02_SOLID),
                    onClick: () => {
                      (H.playClickSound(), g(!0));
                    },
                  }),
                  i.jsx(B0, {
                    text: "Create Project",
                    icon: Q(K.PI_PLUS_SQUARE_SOLID),
                    onClick: () => {
                      (H.playClickSound(), u("New Project"), C(!0));
                    },
                  }),
                  i.jsx(yy, {
                    size: "lg",
                    onClick: () => {
                      (H.playClickSound(), H.setScreen(c6.NULL));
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
                        i.jsxs(Me1, {
                          onClick: () => k(void 0),
                          children: [
                            i.jsx(J0, {
                              children: Q(K.PI_CHEVRON_LEFT_STROKE, {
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
                              children: Y(),
                            }),
                            i.jsxs(Z, {
                              color: "var(--colors-neutrals-space-11)",
                              fontSize: "16px",
                              fontWeight: "450",
                              fontFamily: "modern",
                              children: ["(", W.length, ")"],
                            }),
                          ],
                        }),
                        i.jsx(te, {
                          title: "Show Incompatible",
                          checked: M,
                          onChange: () => E(!M),
                        }),
                      ],
                    }),
                    i.jsx(Qu, {
                      title: Y(),
                      entries: W,
                      nothingTitle: "Nothing here",
                      nothingSubtitle: "",
                      onViewAllClick: () => k(void 0),
                      wrap: !0,
                      parentRef: j,
                    }),
                  ],
                }),
              !b &&
                i.jsxs(i.Fragment, {
                  children: [
                    W.length > 0 &&
                      i.jsx(Qu, {
                        title: "Recent",
                        entries: W,
                        nothingTitle: "",
                        nothingSubtitle: "",
                        onViewAllClick: () => k("all"),
                        parentRef: j,
                      }),
                    i.jsx(Qu, {
                      title: "Projects",
                      entries: U,
                      nothingTitle: "No Compatible Projects",
                      nothingSubtitle:
                        "Create a new Project from a Rewind or from scratch to get started",
                      onViewAllClick: () => k("project"),
                      parentRef: j,
                    }),
                    i.jsx(Qu, {
                      title: "Rewinds",
                      entries: q,
                      nothingTitle: "No Compatible Rewinds",
                      nothingSubtitle: "Start by recording a Rewind",
                      onViewAllClick: () => k("rewind"),
                      parentRef: j,
                    }),
                  ],
                }),
            ],
          }),
          c &&
            i.jsx(E31, {
              title: "Create Project",
              name: c,
              options: I.options,
              onClose: () => {
                (u(""), C(!1));
              },
              onQuickView: () => H.rewind.list.open(c, !0),
              onCreate: () => H.rewind.list.create(c),
              createProject: d,
            }),
          s &&
            i.jsx(ru0, {
              name: s.name,
              type: s.type,
              onClose: () => {
                l(void 0);
              },
              onRename: (N) => {
                (H.rewind.createProject.rename(s == null ? void 0 : s.file, N), l(void 0));
              },
            }),
          v &&
            i.jsx(lw, {
              title: v.title,
              message: v.message,
              closeText: "Cancel",
              confirmText: "Open Anyway",
              onClose: () => x(void 0),
              onConfirm: v.onClick,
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
                    children: Array.from(v.missingMods).map((N) =>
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
            i.jsx(Z8, {
              width: "900px",
              height: "600px",
              onClose: G,
              children: i.jsx(ca, { scopes: [{ scope: H0.FEATURE, id: "REWIND" }], onClose: G }),
            }),
          F &&
            i.jsx(lw, {
              title: `Delete "${F.name}"?`,
              message:
                "Are you sure you want to delete this " +
                PC(F.type.toLowerCase()) +
                `?
This action cannot be undone.`,
              closeText: "Cancel",
              confirmText: "Delete",
              onClose: () => L(void 0),
              onConfirm: () => {
                (H.rewind.list.delete(F.file), L(void 0));
              },
            }),
        ],
      }),
    });
  }