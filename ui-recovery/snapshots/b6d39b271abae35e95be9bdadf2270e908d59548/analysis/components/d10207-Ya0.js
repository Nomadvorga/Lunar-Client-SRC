Ya0 = () => {
    const [e, t] = g.useState([]),
      [r, o] = g.useState([]),
      [n, s] = g.useState([]);
    return (
      S2(O.emote, (l) => {
        (t(l.ownedEmotes), s(l.equippedEmotes));
      }),
      S2(O.styngr, (l) => {
        o(l.items);
      }),
      i.jsx(Y31, { emotes: e, equippedEmotes: n, jams: r })
    );
  }