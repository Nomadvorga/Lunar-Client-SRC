tu0 = () => {
    const [e, t] = m.useState({ effects: [] }),
      [r, o] = m.useState(null),
      [n, s] = m.useState(0),
      [l, a] = m.useState(0);
    v2(H.rewind.effects, (h) => {
      (t(h), a(Math.random() / 1e3));
    });
    const c = (h) => {
        H.rewind.effects.updateBoundingBoxes(h);
      },
      u = m.useCallback(() => {
        const h = [];
        (e.effects.forEach((g) => {
          const v = document.getElementById(g.id);
          v && h.push(v.getBoundingClientRect());
        }),
          c(h));
      }, [e.effects]);
    m.useEffect(() => {
      u();
      const h = () => u();
      return (
        window.addEventListener("resize", h),
        () => {
          window.removeEventListener("resize", h);
        }
      );
    }, [e, u]);
    const d = m.useCallback(
        (h, g) => {
          const v = e.effects.map((F) => (F.id === h.id ? h : F)),
            x = { ...e, effects: v };
          (t(x), H.rewind.timeline.selectLayer(h.id), H.rewind.properties.startPropertyUpdate());
          for (const F in g)
            if (Object.prototype.hasOwnProperty.call(g, F)) {
              const L = g[F];
              H.rewind.properties.updatePropertyValue(h.type, F, L.value, !0);
            }
          (H.rewind.properties.endPropertyUpdate(), u());
        },
        [e, u],
      ),
      C = () => {
        (o(null), s(0));
      };
    return (
      m.useEffect(
        () => (
          document.addEventListener("click", C),
          () => {
            document.removeEventListener("click", C);
          }
        ),
        [],
      ),
      i.jsx("div", {
        style: {
          position: "absolute",
          overflow: "hidden",
          width: "100%",
          height: "100%",
          top: "0",
          left: "0",
          opacity: 1 - l,
        },
        children: e.effects.map((h) => {
          if (h.type === "text")
            return i.jsx(
              "div",
              {
                onClick: (g) => {
                  (r === h.id && s(n + 1),
                    H.rewind.timeline.selectLayer(h.id),
                    o(h.id),
                    g.stopPropagation());
                },
                children: i.jsx(eu0, {
                  effect: h,
                  onUpdate: d,
                  isActive: r === h.id,
                  editing: n > 2,
                }),
              },
              h.id,
            );
          if (h.type === "image")
            return i.jsx(
              "div",
              {
                onClick: (g) => {
                  (r === h.id && s(n + 1),
                    H.rewind.timeline.selectLayer(h.id),
                    o(h.id),
                    g.stopPropagation());
                },
                children: i.jsx(Jc0, {
                  effect: h,
                  onUpdate: d,
                  isActive: r === h.id,
                  editing: n > 2,
                }),
              },
              h.id,
            );
        }),
      })
    );
  }