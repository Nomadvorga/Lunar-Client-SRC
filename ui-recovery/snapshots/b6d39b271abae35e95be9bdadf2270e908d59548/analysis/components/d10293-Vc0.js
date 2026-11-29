Vc0 = () => {
    const e = J1(Ps0),
      t = new Map([["fps", i.jsx(Nc0, {}, "fps")]]),
      r = () => {
        for (let o = 0; o < e.length; o++) {
          const n = e[o];
          t.has(n.id) && t.get(n.id) && console.log(`Mod[${n.id}]: called resize`);
        }
      };
    return (
      g.useEffect(
        () => (
          window.addEventListener("resize", r),
          r(),
          () => {
            window.removeEventListener("resize", r);
          }
        ),
        [],
      ),
      i.jsx("div", {
        style: {
          position: "fixed",
          top: 0,
          left: 0,
          right: 0,
          bottom: 0,
          width: "100vw",
          height: "100vh",
          color: "white",
        },
        children: e.map((o) => {
          if (t.has(o.id)) return t.get(o.id);
        }),
      })
    );
  }