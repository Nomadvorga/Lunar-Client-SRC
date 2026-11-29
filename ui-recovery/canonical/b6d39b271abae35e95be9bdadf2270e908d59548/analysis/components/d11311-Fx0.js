Fx0 = () => {
    const [e, t] = g.useState({ effects: [] }),
      [r, o] = g.useState(null),
      [n, s] = g.useState(0),
      [l, a] = g.useState(0);
    S2(O.rewind.effects, (h) => {
      (t(h), a(Math.random() / 1e3));
    });
    const c = (h) => {
        O.rewind.effects.updateBoundingBoxes(h);
      },
      d = g.useCallback(() => {
        const h = [];
        (e.effects.forEach((p) => {
          const m = document.getElementById(p.id);
          m && h.push(m.getBoundingClientRect());
        }),
          c(h));
      }, [e.effects]);
    g.useEffect(() => {
      d();
      const h = () => d();
      return (
        window.addEventListener("resize", h),
        () => {
          window.removeEventListener("resize", h);
        }
      );
    }, [e, d]);
    const u = g.useCallback(
        (h, p) => {
          const m = e.effects.map((F) => (F.id === h.id ? h : F)),
            x = { ...e, effects: m };
          (t(x), O.rewind.timeline.selectLayer(h.id), O.rewind.properties.startPropertyUpdate());
          for (const F in p)
            if (Object.prototype.hasOwnProperty.call(p, F)) {
              const y = p[F];
              O.rewind.properties.updatePropertyValue(h.type, F, y.value, !0);
            }
          (O.rewind.properties.endPropertyUpdate(), d());
        },
        [e, d],
      ),
      C = () => {
        (o(null), s(0));
      };
    return (
      g.useEffect(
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
                onClick: (p) => {
                  (r === h.id && s(n + 1),
                    O.rewind.timeline.selectLayer(h.id),
                    o(h.id),
                    p.stopPropagation());
                },
                children: i.jsx(xx0, {
                  effect: h,
                  onUpdate: u,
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
                onClick: (p) => {
                  (r === h.id && s(n + 1),
                    O.rewind.timeline.selectLayer(h.id),
                    o(h.id),
                    p.stopPropagation());
                },
                children: i.jsx(vx0, {
                  effect: h,
                  onUpdate: u,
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