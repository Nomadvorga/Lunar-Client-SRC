gu0 = () => {
    const e = L9(),
      [t, r] = m.useState(e.userName ?? "Dulkir"),
      [o, n] = m.useState(e.userName ?? "Dulkir"),
      s = m.useRef(null);
    return i.jsx(H6, {
      windowId: "skyblock-profile-viewer",
      resizeOptions: hu0,
      onClose: () => H.setScreen(c6.NULL),
      canDrag: !0,
      children: i.jsxs(fu0, {
        children: [
          i.jsx($8, {
            name: i.jsx(Cu0, {}),
            description: i.jsx(uu0, {}),
            searchbar: {
              value: t,
              placeholder: "Search...",
              onChange: (l) => r(l.target.value),
              onEnter: () => n(t),
            },
            canResize: !0,
          }),
          i.jsx("iframe", {
            ref: s,
            src: `https://skycrypt-embed.lunarclient.com/stats/${o}`,
            style: { width: "100%", height: "100%", border: "none" },
            title: "Embedded Content",
            sandbox: "allow-scripts allow-forms allow-same-origin",
          }),
        ],
      }),
    });
  }