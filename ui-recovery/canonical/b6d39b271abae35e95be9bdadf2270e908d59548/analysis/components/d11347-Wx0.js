Wx0 = () => {
    const e = R6(),
      t = g.useRef(null),
      [r, o] = g.useState(e.userName ?? "Dulkir"),
      [n, s] = g.useState(e.userName ?? "Dulkir");
    return i.jsx(o6, {
      windowId: "skyblock-profile-viewer",
      resizeOptions: Nx0,
      onClose: () => O.setScreen(U3.NULL),
      canDrag: !0,
      children: i.jsxs(Vx0, {
        children: [
          i.jsx($5, {
            name: i.jsx(Hx0, {}),
            description: i.jsx(zx0, {}),
            searchbar: {
              value: r,
              placeholder: "Search...",
              onChange: (l) => o(l.target.value),
              onEnter: () => s(r),
            },
            canResize: !0,
          }),
          i.jsx("iframe", {
            ref: t,
            src: `https://skycrypt-embed.lunarclient.com/stats/${n}`,
            style: { width: "100%", height: "100%", border: "none" },
            title: "Embedded Content",
            sandbox: "allow-scripts allow-forms allow-same-origin",
          }),
        ],
      }),
    });
  }