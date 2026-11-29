td0 = () => {
    const [e, t] = g.useState([]),
      [r, o] = g.useState([]);
    return (
      S2(O.spray, (n) => {
        (t(n.ownedSprays), o(n.equippedSprays));
      }),
      i.jsx(C41, { sprays: e, equippedSprays: r })
    );
  }