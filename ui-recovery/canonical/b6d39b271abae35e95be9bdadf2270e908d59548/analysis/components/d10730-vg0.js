vg0 = () => {
  Cg0();
  const e = g.useRef(null),
    t = g.useRef(null),
    r = g.useRef(null),
    o = g.useRef(Qw),
    n = g.useRef(1),
    s = g.useRef(60),
    l = g.useRef(!1),
    a = g.useRef(!1),
    [c, d] = g.useState(Qw),
    [u, C] = g.useState(null),
    [h, p] = g.useState(0),
    [m, x] = g.useState(!0),
    [F, y] = g.useState(!1),
    [w, k] = g.useState(1),
    [b, S] = g.useState(0),
    [M, E] = g.useState(!1),
    [j, R] = g.useState({ mode: "entire", inFrame: 0, outFrame: 0 }),
    [A, P] = g.useState(!1),
    [T, H] = g.useState({
      timeline: void 0,
      selectedLayer: "",
      additionalSelectedLayers: [],
      links: [],
    }),
    [B, z] = g.useState(!1),
    [G, U] = g.useState({ options: [] }),
    [K, Y] = g.useState(void 0),
    [q, N] = g.useState(void 0),
    [X, i1] = g.useState(!1),
    [o1, n1] = g.useState(!1),
    [C1, v1] = g.useState({ showContextMenu: !1, nametag: !1, skin: !1 }),
    d1 = g.useRef(),
    J = g.useRef(),
    r1 = (N1) => {
      (O.rewind.showSettings(N1), E(N1));
    },
    t1 = g.useCallback((N1) => {
      const i2 = ty(N1);
      ((o.current = i2), d(i2), O.rewind.setZoom(lu(i2, s.current)));
    }, []),
    c1 = g.useRef(!1),
    j1 = g.useRef(null),
    D1 = g.useCallback(() => {
      ((c1.current = !1),
        j1.current !== null && (window.clearTimeout(j1.current), (j1.current = null)));
    }, []),
    B1 = g.useCallback((N1, i2) => {
      ((c1.current = !0),
        j1.current !== null && window.clearTimeout(j1.current),
        (j1.current = window.setTimeout(() => {
          c1.current = !1;
        }, 500)),
        R({ mode: "region", inFrame: N1, outFrame: i2 }));
    }, []),
    O1 = g.useCallback(
      (N1, i2) => {
        (D1(), O.rewind.export.setRenderRegion(Math.round(N1), Math.round(i2)));
      },
      [D1],
    ),
    t2 = g.useMemo(
      () => (A && j.mode === "region" ? { inFrame: j.inFrame, outFrame: j.outFrame } : null),
      [A, j],
    ),
    s2 = g.useCallback(
      ch((N1, i2) => {
        O.rewind.updatePreviewWindow(N1, i2);
      }, 32),
      [],
    ),
    e2 = g.useCallback(
      ch((N1, i2) => {
        O.rewind.updateEditorLayout(N1, i2);
      }, 100),
      [],
    ),
    S1 = g.useCallback(() => {
      (e.current
        ? s2(e.current.clientWidth, e.current.clientHeight)
        : s2(window.innerWidth, window.innerHeight),
        d1.current !== void 0 && J.current !== void 0 && e2(d1.current, J.current));
    }, [e2, s2]),
    T1 = g.useCallback(() => {
      var D2;
      const N1 = Math.max(n.current, 1),
        i2 =
          ((D2 = r.current) == null ? void 0 : D2.viewportWidth) ??
          Math.max(window.innerWidth - (d1.current ?? 600) - 120, 320),
        w2 = ty(Math.max((i2 - 48) / N1, lg));
      (t1(w2),
        window.requestAnimationFrame(() => {
          var R2;
          (R2 = t.current) == null || R2.scrollToFrame(0, { align: "start" });
        }));
    }, [t1]),
    $1 = g.useCallback(() => {
      z((N1) => !N1);
    }, []),
    H1 = g.useCallback(
      (N1) => {
        const i2 = JSON.parse(N1.detail),
          w2 = lu(o.current, s.current);
        let D2;
        (i2
          ? w2 <= 1
            ? (D2 = Math.max(0.5, w2 - 0.25))
            : (D2 = Math.max(1, Math.round(w2 - Math.max(1, (w2 / 50) * 4))))
          : w2 < 1
            ? (D2 = Math.min(1, w2 + 0.25))
            : (D2 = Math.min(1e3, Math.round(w2 + Math.max(1, (w2 / 50) * 4)))),
          t1(fg0(D2, s.current)));
      },
      [t1],
    ),
    Y1 = g.useCallback(() => {
      (O.rewind.timeline.unselectLayer(), O.rewind.timeline.unselectKeyframe(), T1());
    }, [T1]),
    p2 = g.useCallback((N1) => {
      var i2;
      if (N1.button === 2) {
        const w2 = new MouseEvent("contextmenu", {
          ...N1,
          view: window,
          bubbles: !0,
          cancelable: !0,
          screenX: N1.pageX,
          screenY: N1.pageY,
          clientX: N1.pageX,
          clientY: N1.pageY,
        });
        ((i2 = N1.target) == null || i2.dispatchEvent(w2), N1.stopPropagation());
      }
    }, []);
  (S2(O.rewind, (N1) => {
    (S(N1.playhead),
      x(N1.quickView),
      y(N1.rendering),
      d1.current || (d1.current = N1.panelX),
      J.current || (J.current = N1.panelY),
      k(N1.progress));
  }),
    S2(O.rewind.createProject, (N1) => {
      U(N1);
    }),
    S2(O.rewind.interaction, (N1) => {
      (v1(N1), N1.showContextMenu || n1(!1));
    }),
    S2(O.rewind.timeline, (N1) => {
      var i2, w2;
      if (
        (H(N1),
        (n.current = ((i2 = N1.timeline) == null ? void 0 : i2.actualDurationFrame) ?? 1),
        (s.current = ((w2 = N1.timeline) == null ? void 0 : w2.framerate) ?? s.current ?? 60),
        !l.current && N1.timeline && (T1(), (l.current = !0)),
        !a.current && N1.timeline)
      ) {
        a.current = !0;
        const D2 = N1.timeline.tracks.find((R2) => R2.type === "gameplay");
        if (D2 && D2.layers.length === 1) {
          const R2 = D2.layers[0].id;
          O.rewind.timeline.selectLayers(R2, [R2]);
        } else (O.rewind.timeline.unselectLayer(), O.rewind.timeline.unselectKeyframe());
      }
    }),
    S2(O.rewind.export, (N1) => {
      c1.current || R(gg0(N1));
    }),
    g.useEffect(() => {
      O.rewind.setZoom(lu(o.current, s.current));
    }, []),
    g.useEffect(
      () => (
        window.addEventListener("resize", S1),
        window.addEventListener("mousedown", p2),
        S1(),
        O.subscribe("rewind-toggle-fullscreen", $1),
        O.subscribe("rewind-scroll", H1),
        O.subscribe("rewind-render", Y1),
        () => {
          (window.removeEventListener("resize", S1),
            window.removeEventListener("mousedown", p2),
            O.unsubscribe("rewind-toggle-fullscreen", $1),
            O.unsubscribe("rewind-scroll", H1),
            O.unsubscribe("rewind-render", Y1));
        }
      ),
      [S1, $1, Y1, H1],
    ),
    g.useEffect(() => {
      S1();
    }, [B, S1, m]));
  const n2 = g.useCallback((N1) => {
      (N1.button === 0 || N1.button === 1 || N1.button === 2) && O.rewind.clickPreview(N1.button);
    }, []),
    a2 = g.useCallback(() => {
      C1.showContextMenu ? n1((N1) => !N1) : n1(!1);
    }, [C1.showContextMenu]),
    G1 = g.useCallback((N1) => {
      (N1(), n1(!1));
    }, []),
    v2 = g.useMemo(
      () => [
        {
          name: "Set as Camera target",
          icon: $(V.PI_CAMERA_DEFAULT_SOLID, { style: { width: "16px", height: "16px" } }),
          onClick: () => G1(() => O.rewind.interaction.setAsCameraTarget()),
        },
        {
          name: "Hide",
          icon: $(V.PI_EYE_OFF_SOLID, { style: { width: "16px", height: "16px" } }),
          onClick: () => G1(() => O.rewind.interaction.hide()),
        },
        {
          name: "Edit Skin",
          icon: $(V.PI_PEOPLE_MALE_SOLID, { style: { width: "16px", height: "16px" } }),
          hidden: !C1.skin,
          onClick: () => G1(() => O.rewind.interaction.skin()),
        },
        {
          name: "Edit Name",
          icon: $(V.PI_ALPHABET_ABC_UPPERCASE_STROKE, { style: { width: "16px", height: "16px" } }),
          hidden: !C1.nametag,
          onClick: () => G1(() => O.rewind.interaction.nametag()),
        },
      ],
      [C1.nametag, C1.skin, G1],
    ),
    m1 = i.jsx("div", {
      style: {
        position: "absolute",
        width: "100%",
        height: "100%",
        display: "flex",
        flexDirection: "column",
        justifyContent: "center",
        alignItems: "center",
      },
      onMouseDown: n2,
      onMouseUp: a2,
      children:
        w < 1 &&
        i.jsx("div", {
          style: {
            width: "200px",
            backgroundColor: "var(--colors-neutrals-mightnight-alpha-1)",
            padding: "20px 5px",
            borderRadius: "10px",
          },
          children: i.jsx(Ek, { progress: w * 100, text: "Loading...", centered: !0 }),
        }),
    }),
    F1 = i.jsx(hg0, {
      timelineData: T,
      fullscreenMode: B,
      setFullscreenMode: z,
      selectedLayerId: T.selectedLayer,
      additionalSelectedLayers: T.additionalSelectedLayers,
      links: T.links,
      fitZoom: T1,
      rendering: F,
    }),
    g1 = g.useMemo(
      () =>
        i.jsxs(i.Fragment, {
          children: [
            h == 1 && i.jsx(X31, {}),
            h == 2 &&
              i.jsx(_k, {
                style: {
                  pointerEvents: "none",
                  position: "absolute",
                  top: 0,
                  left: 0,
                  width: "100%",
                  height: "99%",
                },
              }),
            h == 3 && i.jsx(r41, {}),
          ],
        }),
      [h],
    ),
    l1 = lu(c, s.current),
    s1 = g.useMemo(() => {
      var i2;
      const N1 = (((i2 = T.timeline) == null ? void 0 : i2.tracks) ?? []).map((w2) => [
        w2.id,
        pg0(w2.type),
      ]);
      return new Map(N1);
    }, [T.timeline]),
    b1 = g.useCallback((N1, i2) => (N1.media ? s1.get(i2) === mg0(N1.media.type) : !1), [s1]),
    a1 = g.useCallback((N1, i2, w2) => {
      N1.media && O.rewind.media.addLayer({ id: String(N1.media.id), trackId: i2, frame: w2 });
    }, []),
    M1 = g.useCallback((N1, i2) => {
      const w2 = N1.endsWith("_media") ? N1.slice(0, -6) : N1;
      O.rewind.media.moveMedia(w2, i2 ?? null);
    }, []),
    V1 = g.useCallback((N1) => {
      r.current = N1;
    }, []),
    _2 = g.useCallback(
      (N1) => {
        ((J.current = N1), S1());
      },
      [S1],
    ),
    c2 = g.useCallback(() => {
      O.rewind.exit();
    }, []);
  return B || m
    ? i.jsxs(nR, {
        ref: e,
        children: [
          i.jsxs(oR, { children: [m1, F1] }),
          i.jsx("div", {
            style: {
              position: "absolute",
              right: "0",
              padding: "20px",
              display: "block",
              height: "100%",
            },
            children: i.jsx(Nf, { size: "lg", onClick: c2 }),
          }),
        ],
      })
    : i.jsxs(ug0, {
        timelineRef: t,
        canDropFileOnTrack: b1,
        onDropFile: a1,
        onDropPreviewChange: C,
        onFileMove: M1,
        children: [
          i.jsxs(nR, {
            children: [
              i.jsxs(oR, {
                children: [
                  i.jsx(Gf, {
                    options: v2,
                    isVisible: o1,
                    children: i.jsxs(wP2, { ref: e, children: [m1, F1] }),
                  }),
                  i.jsx(og0, {
                    selectedLayerId: T.selectedLayer,
                    panelX: d1,
                    onResize: S1,
                    timeline: T.timeline,
                    overlayIndex: h,
                    setOverlayIndex: p,
                    zoom: l1,
                    setCreateTimeline: i1,
                    setRemove: Y,
                    setRenaming: N,
                    rendering: F,
                    setShowSettings: r1,
                    onExportTabActiveChange: P,
                  }),
                ],
              }),
              i.jsx(AP2, {
                y: J.current,
                onSizeUpdated: _2,
                children: i.jsx("div", {
                  style: {
                    width: "100%",
                    height: "100%",
                    minHeight: 0,
                    opacity: F ? 0.5 : 1,
                    pointerEvents: F ? "none" : "auto",
                  },
                  children: i.jsx(cg0, {
                    timelineData: T,
                    playheadFrame: b,
                    zoomPxPerFrame: c,
                    onZoomPxPerFrameChange: t1,
                    onViewportChange: V1,
                    timelineRef: t,
                    dropPreview: u,
                    renderRegion: t2,
                    onRenderRegionChange: B1,
                    onRenderRegionCommit: O1,
                  }),
                }),
              }),
            ],
          }),
          X &&
            i.jsx(N41, {
              title: "Create Timeline",
              options: G.options,
              onClose: () => i1(!1),
              onCreate: () => {
                (O.rewind.timelinesList.newTimeline(), i1(!1));
              },
              createProject: !0,
            }),
          q &&
            i.jsx(bf0, {
              name: q.name,
              isFolder: q.type === "folder",
              onClose: () => N(void 0),
              onRename: (N1) => {
                (O.rewind.media.rename(q.id, N1), N(void 0));
              },
            }),
          K &&
            i.jsx(Jw, {
              title: `Delete "${K.name}"?`,
              message:
                K.message ??
                "Are you sure you want to delete this " +
                  Dk(K.type.toLowerCase()) +
                  `?
This action cannot be undone.`,
              closeText: "Cancel",
              confirmText: "Delete",
              onClose: () => Y(void 0),
              onConfirm: () => {
                (K.callback(), Y(void 0));
              },
            }),
          M &&
            i.jsx(G5, {
              width: "900px",
              height: "600px",
              onClose: () => r1(!1),
              children: i.jsx(Ta, { scopes: [{ scope: U0.REWIND }], onClose: () => r1(!1) }),
            }),
          g1,
        ],
      });
}