Xn0 = () => {
    const [e, t] = m.useState([]),
      r = m.useRef(-1);
    v2(H.markers, (n) => {
      t(n.flags);
    });
    const o = (n, s) => {
      const l = e[n];
      l && H.markers.mark(l.id, s);
    };
    return (
      m.useEffect(
        () => () => {
          r.current != null && r.current != -1 && o(r.current, !1);
        },
        [e],
      ),
      i.jsx(zX, {
        maxItems: e.length,
        items: e.map((n, s) => ({
          index: s,
          name: n.name,
          icon: i.jsx("img", { src: n.icon, width: "32px", height: "32px", alt: "" }),
        })),
        onClick: (n) => {
          (H.setScreen(c6.NULL), o(n, !0));
        },
        onSelectItem: (n) => {
          n != null && (r.current = n);
        },
        fullScreenHover: !0,
        render: (n, s, l) => {
          var a;
          return i.jsx("div", {
            style: {
              display: "flex",
              alignItems: "center",
              justifyContent: "center",
              width: "100%",
              height: "100%",
            },
            children: i.jsx("img", {
              src: (a = e[s]) == null ? void 0 : a.icon,
              alt: "",
              width: "32px",
              height: "32px",
            }),
          });
        },
        size: "sm",
        showSelection: !1,
      })
    );
  }