ur0 = () => {
    const [e, t] = m.useState([]),
      [r, o] = m.useState([]),
      [n, s] = m.useState([]);
    return (
      v2(H.emote, (l) => {
        (t(l.ownedEmotes), s(l.equippedEmotes));
      }),
      v2(H.styngr, (l) => {
        o(l.items);
      }),
      i.jsx(e31, { emotes: e, equippedEmotes: n, jams: r })
    );
  }