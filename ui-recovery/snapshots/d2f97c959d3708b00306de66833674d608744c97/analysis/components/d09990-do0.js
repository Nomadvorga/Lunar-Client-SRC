do0 = () => {
    const [e, t] = m.useState([]),
      [r, o] = m.useState([]);
    return (
      v2(H.spray, (n) => {
        (t(n.ownedSprays), o(n.equippedSprays));
      }),
      i.jsx(f31, { sprays: e, equippedSprays: r })
    );
  }