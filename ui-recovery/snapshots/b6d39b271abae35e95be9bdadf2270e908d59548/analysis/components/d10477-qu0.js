qu0 = () => {
    const e = R6(),
      t = J1(s6),
      [r, o] = g.useState(e.title),
      [n, s] = g.useState(e.privacy || S41.UNLISTED),
      [l, a] = g.useState(!1);
    return i.jsxs(c9, {
      title: "Upload Screenshot",
      onClose: () => {
        (O.playClickSound(), O.setScreen(U3.NULL));
      },
      width: 510,
      children: [
        i.jsx($u0, { format: t, title: r, setTitle: o, privacy: n, setPrivacy: s }),
        i.jsx(Yu0, {
          format: t,
          routeProps: e,
          uploading: l,
          onUpload: () => {
            ((e.title = r), (e.privacy = n), O.screenshotUpload.upload(e), a(!0));
          },
        }),
      ],
    });
  }