Zu0 = () => {
    const e = g.useRef(-1);
    S2(O.markers, (n) => {
      r(n.flags);
    });
    const [t, r] = g.useState([]),
      o = (n, s) => {
        const l = t[n];
        l && O.markers.mark(l.id, s);
      };
    return (
      g.useEffect(
        () => () => {
          e.current != null && e.current != -1 && o(e.current, !1);
        },
        [t],
      ),
      i.jsx(XQ, {
        maxItems: t.length,
        items: t.map((n, s) => ({
          index: s,
          name: n.name,
          icon: i.jsx("img", { src: n.icon, width: "32px", height: "32px", alt: "" }),
        })),
        onClick: (n) => {
          (O.setScreen(U3.NULL), o(n, !0));
        },
        onSelectItem: (n) => {
          n != null && (e.current = n);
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
              src: (a = t[s]) == null ? void 0 : a.icon,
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