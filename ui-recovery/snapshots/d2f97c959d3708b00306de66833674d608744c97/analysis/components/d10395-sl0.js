sl0 = () => {
    var i2, s2, e2;
    const e = m.useRef(null),
      [t, r] = m.useState(20),
      o = m.useRef(!1),
      [n, s] = m.useState(0),
      l = m.useRef(t),
      a = m.useRef(1),
      c = m.useRef(1),
      [u, d] = m.useState({}),
      C = m.useRef(),
      h = m.useRef(),
      g = m.useRef(0),
      [v, x] = m.useState(!0),
      [F, L] = m.useState(!1),
      [w, y] = m.useState(1),
      [b, k] = m.useState(!1),
      [M, E] = m.useState(!1),
      [j, O] = m.useState({ showContextMenu: !1, nametag: !1, skin: !1 }),
      A = (P1) => {
        (H.rewind.showSettings(P1), k(P1));
      },
      [P, I] = m.useState();
    (v2(H.rewind, (P1) => {
      ((g.current = P1.playhead),
        x(P1.quickView),
        L(P1.rendering),
        C.current || (C.current = P1.panelX),
        h.current || (h.current = P1.panelY),
        y(P1.progress));
    }),
      v2(H.rewind.interaction, (P1) => {
        (O(P1), P1.showContextMenu || E(!1));
      }));
    const [T, B] = m.useState({ options: [] }),
      [z, Y] = m.useState(void 0),
      [W, U] = m.useState(!1);
    v2(H.rewind.createProject, (P1) => {
      B(P1);
    });
    const q = (P1) => {
        ((l.current = P1), r(P1), H.rewind.setZoom(l.current));
      },
      [G, N] = m.useState({
        timeline: void 0,
        selectedLayer: "",
        additionalSelectedLayers: [],
        links: [],
      }),
      [$, o1] = m.useState(!1),
      n1 = m.useCallback(
        ms((P1, s1) => {
          H.rewind.updatePreviewWindow(P1, s1);
        }, 16),
        [],
      ),
      i1 = m.useCallback(
        ms((P1, s1) => {
          H.rewind.updateEditorLayout(P1, s1);
        }, 16),
        [],
      ),
      l1 = () => {
        if (e.current) {
          const P1 = e.current.clientWidth,
            s1 = e.current.clientHeight;
          n1(P1, s1);
        } else n1(window.innerWidth, window.innerHeight);
        C.current !== void 0 && h.current !== void 0 && i1(C.current, h.current);
      },
      m1 = () => {
        o1((P1) => !P1);
      },
      u1 = (P1) => {
        const s1 = JSON.parse(P1.detail),
          h1 = l.current;
        s1
          ? h1 <= 1
            ? q(Math.max(0.5, h1 - 0.25))
            : q(Math.max(1, Math.round(h1 - Math.max(1, (h1 / 50) * 4))))
          : h1 < 1
            ? q(Math.min(1, h1 + 0.25))
            : q(Math.min(1e3, Math.round(h1 + Math.max(1, (h1 / 50) * 4))));
      },
      e1 = () => {
        (H.rewind.timeline.unselectLayer(), H.rewind.timeline.unselectKeyframe(), r1());
      },
      r1 = () => {
        const P1 = Math.max(5, (a.current * c.current) / 1e3);
        q(Math.min(1e3, Math.max(0.5, Math.round((window.innerWidth - 200) / P1))));
        const s1 = document.querySelector("#rewind-timeline");
        s1 && (s1.scrollLeft = 0);
      },
      t1 = (P1) => {
        (P1.target instanceof HTMLInputElement || P1.target instanceof HTMLTextAreaElement) &&
          H.rewind.setInputFocused(!0);
      },
      a1 = (P1) => {
        (P1.target instanceof HTMLInputElement || P1.target instanceof HTMLTextAreaElement) &&
          H.rewind.setInputFocused(!1);
      };
    (m.useLayoutEffect(() => {
      P &&
        P.id &&
        !G.links.includes(P.id) &&
        (H.rewind.timeline.selectLayer(P.id),
        (G.selectedLayer = P.id),
        (G.additionalSelectedLayers = []),
        (G.links = [P.id]),
        d(D1(G)));
    }, [P, G]),
      m.useEffect(() => {
        (H.rewind.timeline.unselectLayer(),
          H.rewind.timeline.unselectKeyframe(),
          H.rewind.setZoom(l.current));
      }, []),
      m.useEffect(
        () => (
          window.addEventListener("resize", l1),
          window.addEventListener("focusin", t1),
          window.addEventListener("focusout", a1),
          l1(),
          H.subscribe("rewind-toggle-fullscreen", m1),
          H.subscribe("rewind-scroll", u1),
          H.subscribe("rewind-render", e1),
          () => {
            (window.removeEventListener("resize", l1),
              window.removeEventListener("focusin", t1),
              window.removeEventListener("focusout", a1),
              H.unsubscribe("rewind-toggle-fullscreen", m1),
              H.unsubscribe("rewind-scroll", u1),
              H.unsubscribe("rewind-render", e1));
          }
        ),
        [e],
      ),
      m.useEffect(() => {
        l1();
      }, [$, v]),
      v2(H.rewind.timeline, (P1) => {
        var s1, h1, c1;
        ((s1 = P1.timeline) == null || s1.tracks.reverse(),
          d(D1(P1)),
          N(P1),
          (a.current = ((h1 = P1.timeline) == null ? void 0 : h1.actualDurationFrame) ?? 1),
          (c.current = ((c1 = P1.timeline) == null ? void 0 : c1.frameTime) ?? 1),
          o.current || (r1(), (o.current = !0)));
      }),
      m.useLayoutEffect(() => {
        const P1 = document.querySelector("#rewind-timeline");
        if (!P1) return;
        const s1 = s4(l.current, g.current * c.current),
          h1 = P1.clientWidth / 2;
        let c1 = s1 - h1;
        ((c1 = Math.max(0, Math.min(c1, P1.scrollWidth - P1.clientWidth))), (P1.scrollLeft = c1));
      }, [t]),
      m.useLayoutEffect(() => {
        G.timeline && d(D1(G));
      }, [t, G.selectedLayer, G.additionalSelectedLayers, G.links]));
    function D1(P1) {
      return P1.timeline.tracks.reduce(
        (s1, h1) => (
          (s1[h1.id] = {
            id: h1.id,
            type: fl(h1.type),
            openKeyframes: h1.showKeyframes,
            disabled: !h1.enabled,
            mods: h1.properties.map((c1) => ({
              icon: "icons/features/" + c1.id.toLowerCase() + "-20x20.png",
              name: c1.name,
              properties: c1.keyframes,
            })),
            media: h1.layers.map((c1, k1) => ({
              id: c1.id,
              type: fl(c1.type),
              startMs: c1.min * c.current,
              endMs: c1.max * c.current,
              leftDurMs: c1.trimLeft * c.current,
              rightDurMs: c1.trimRight * c.current,
              timelineMs: a.current * c.current,
              selected: P1.selectedLayer == c1.id,
              additionalSelected: P1.additionalSelectedLayers.includes(c1.id),
              highlighted: P1.links.includes(c1.id),
              zoom: l.current,
              snap: !0,
              index: k1,
              thumbnail: c1.thumbnail,
              markersMs: c1.markers ? c1.markers.map((p1) => p1 * c.current) : [],
              waveform: c1.waveform,
              missing: c1.missing,
              name: c1.name,
              onTrimEnd: (p1) => {
                p1 &&
                  H.rewind.timeline.trimLayer(
                    c1.id,
                    Math.round(p1.startMs / c.current),
                    Math.round(p1.endMs / c.current),
                  );
              },
              mods: c1.keyframes.map((p1) => {
                var Z1;
                return {
                  name: p1.propertyName,
                  keyframes:
                    (Z1 = p1.keyframes) == null
                      ? void 0
                      : Z1.map((H1) => ({
                          name: H1.name,
                          milliseconds: H1.milliseconds,
                          selected: H1.selected,
                          onClick: (q1) => {
                            H1.selected && !q1
                              ? H.rewind.timeline.unselectKeyframe()
                              : H.rewind.timeline.selectKeyframe(
                                  c1.id,
                                  p1.propertyId,
                                  H1.id,
                                  H1.frame,
                                  !q1,
                                );
                          },
                          onDragEnd: (q1) => {
                            q1 !== void 0 &&
                              (H.rewind.timeline.selectKeyframe(
                                c1.id,
                                p1.propertyId,
                                H1.id,
                                H1.frame,
                                !1,
                              ),
                              H.rewind.timeline.moveKeyframe(
                                Math.round(q1 / P1.timeline.frameTime),
                              ));
                          },
                        })),
                };
              }),
              onClick: () => {
                (H.rewind.timeline.selectLayer(c1.id), H.rewind.timeline.unselectKeyframe());
              },
            })),
          }),
          s1
        ),
        {},
      );
    }
    const y1 = m.useCallback((P1) => {
        (P1.button === 0 || P1.button === 1 || P1.button === 2) && H.rewind.clickPreview(P1.button);
      }, []),
      z1 = m.useCallback(() => {
        j.showContextMenu ? E((P1) => !P1) : E(!1);
      }, [j.showContextMenu]),
      V1 = i.jsx("div", {
        style: {
          position: "absolute",
          width: "100%",
          height: "100%",
          display: "flex",
          flexDirection: "column",
          justifyContent: "center",
          alignItems: "center",
        },
        onMouseDown: y1,
        onMouseUp: z1,
        children:
          w < 1 &&
          i.jsx("div", {
            style: {
              width: "200px",
              backgroundColor: "var(--colors-neutrals-mightnight-alpha-1)",
              padding: "20px 5px",
              borderRadius: "10px",
            },
            children: i.jsx(aw, { progress: w * 100, text: "Loading...", centered: !0 }),
          }),
      }),
      Q1 = i.jsx(il0, {
        timelineData: G,
        fullscreenMode: $,
        setFullscreenMode: o1,
        selectedLayerId: G.selectedLayer,
        additionalSelectedLayers: G.additionalSelectedLayers,
        links: G.links,
        fitZoom: r1,
        rendering: F,
      }),
      O1 = m.useMemo(
        () =>
          i.jsxs(i.Fragment, {
            children: [
              n == 1 && i.jsx(r31, {}),
              n == 2 &&
                i.jsx(zy, {
                  style: {
                    pointerEvents: "none",
                    position: "absolute",
                    top: 0,
                    left: 0,
                    width: "100%",
                    height: "99%",
                  },
                }),
              n == 3 && i.jsx(n31, {}),
            ],
          }),
        [n],
      ),
      S1 = m.useCallback(
        (P1, s1) => {
          (s1 && s1.type != P1.type && (s1 = void 0),
            H.rewind.timeline.moveLayer(
              s1 ? s1.id : "null",
              P1.id,
              Math.round(P1.startMs / (G.timeline.frameTime ?? 1)),
            ));
        },
        [u, G],
      ),
      B1 = ms(
        m.useCallback(
          (P1) => {
            var s1;
            H.rewind.setPlayhead(
              Math.max(
                0,
                Math.round(P1 / (((s1 = G.timeline) == null ? void 0 : s1.frameTime) ?? 1)),
              ),
            );
          },
          [G],
        ),
        17,
      ),
      W1 = m.useCallback(() => {
        H.rewind.startPlayheadDrag();
      }, [G]),
      M1 = m.useCallback(() => {
        H.rewind.stopPlayheadDrag();
      }, [G]),
      Y1 = m.useCallback((P1) => {
        ((h.current = P1), l1());
      }, []),
      l2 = (P1) => {
        (P1(), E(!1));
      },
      f2 = [
        {
          name: "Set as Camera target",
          icon: Q(K.PI_CAMERA_DEFAULT_SOLID, { style: { width: "16px", height: "16px" } }),
          onClick: () => l2(() => H.rewind.interaction.setAsCameraTarget()),
        },
        {
          name: "Hide",
          icon: Q(K.PI_EYE_OFF_SOLID, { style: { width: "16px", height: "16px" } }),
          onClick: () => l2(() => H.rewind.interaction.hide()),
        },
        {
          name: "Edit Skin",
          icon: Q(K.PI_PEOPLE_MALE_SOLID, { style: { width: "16px", height: "16px" } }),
          hidden: !j.skin,
          onClick: () => l2(() => H.rewind.interaction.skin()),
        },
        {
          name: "Edit Name",
          icon: Q(K.PI_ALPHABET_ABC_UPPERCASE_STROKE, { style: { width: "16px", height: "16px" } }),
          hidden: !j.nametag,
          onClick: () => l2(() => H.rewind.interaction.nametag()),
        },
      ];
    return $ || v
      ? i.jsxs(DO, {
          ref: e,
          children: [
            i.jsxs(jO, { children: [V1, Q1] }),
            i.jsx("div", {
              style: {
                position: "absolute",
                right: "0",
                padding: "20px",
                display: "block",
                height: "100%",
              },
              children: i.jsx(JQ, {
                children: i.jsx(B0, {
                  icon: F5,
                  tooltip: "Exit",
                  dark: !0,
                  onClick: () => {
                    H.rewind.exit();
                  },
                }),
              }),
            }),
          ],
        })
      : i.jsxs(CP2, {
          zoom: t,
          rows: u,
          setRows: d,
          onDragEnd: S1,
          setDndData: I,
          children: [
            i.jsxs(DO, {
              children: [
                i.jsxs(jO, {
                  children: [
                    i.jsx(ff, {
                      options: f2,
                      isVisible: M,
                      children: i.jsxs($O2, { ref: e, children: [V1, Q1] }),
                    }),
                    i.jsx(Ai0, {
                      selectedLayerId: G.selectedLayer,
                      panelX: C,
                      onResize: l1,
                      timeline: G.timeline,
                      overlayIndex: n,
                      setOverlayIndex: s,
                      zoom: t,
                      setCreateTimeline: U,
                      setRemove: Y,
                      rendering: F,
                      setShowSettings: A,
                    }),
                  ],
                }),
                i.jsx(cP2, {
                  y: h.current,
                  onSizeUpdated: Y1,
                  children: i.jsxs(uP2, {
                    rendering: F,
                    children: [
                      i.jsx(Pi0, { timelineData: G }),
                      i.jsxs(sP2, {
                        children: [
                          i.jsx(oP2, {}),
                          i.jsx(nl0, {
                            milliseconds:
                              (((i2 = G.timeline) == null ? void 0 : i2.durationFrame) ?? 0) *
                              (((s2 = G.timeline) == null ? void 0 : s2.frameTime) ?? 0),
                            frametime: ((e2 = G.timeline) == null ? void 0 : e2.frameTime) ?? 0,
                            zoom: t,
                            setPlayhead: B1,
                            onStartDrag: W1,
                            onStopDrag: M1,
                          }),
                          i.jsx(ol0, { timelineData: G, zoom: t }),
                          i.jsx(tl0, { tracks: u, dndData: P }),
                        ],
                      }),
                    ],
                  }),
                }),
              ],
            }),
            W &&
              i.jsx(E31, {
                title: "Create Timeline",
                options: T.options,
                onClose: () => U(!1),
                onCreate: () => {
                  (H.rewind.timelinesList.newTimeline(), U(!1));
                },
                createProject: !0,
              }),
            z &&
              i.jsx(lw, {
                title: `Delete "${z.name}"?`,
                message:
                  "Are you sure you want to delete this " +
                  PC(z.type.toLowerCase()) +
                  `?
This action cannot be undone.`,
                closeText: "Cancel",
                confirmText: "Delete",
                onClose: () => Y(void 0),
                onConfirm: () => {
                  (z.callback(), Y(void 0));
                },
              }),
            b &&
              i.jsx(Z8, {
                width: "900px",
                height: "600px",
                onClose: () => A(!1),
                children: i.jsx(ca, { scopes: [{ scope: H0.REWIND }], onClose: () => A(!1) }),
              }),
            O1,
          ],
        });
  }