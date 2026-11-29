Px0 = () => {
    const e = k41(),
      t = Ax0(),
      { sections: r, isDiscovering: o, setSections: n } = Rx0(),
      s = J1((M) => M.assetsclient.serverDiscovery.totalServers),
      l = J1((M) => M.assetsclient.serverDiscovery.announcement),
      a = J1((M) => M.assetsclient.serverDiscovery.gameTypes),
      [c, d] = g.useState(),
      u = c && l && l.server.serverMappingsId === c ? l : null;
    g.useEffect(() => {
      const M = O.serverDiscovery.takePendingAnnouncementServerMappingsId();
      M && d(M);
    }, []);
    const C = g.useCallback(
        (M, E) =>
          O.serverPing.ping(M, (j) => {
            E({
              status: j.status,
              playersOnline: j.playersOnline,
              playersMax: j.playersMax,
              ping: j.ping,
            });
          }),
        [],
      ),
      h = g.useCallback((M, E) => {
        O.serverDiscovery.joinServer(M, E);
      }, []),
      p = g.useCallback((M) => {
        O.serverDiscovery.saveServer(M);
      }, []),
      m = g.useCallback((M) => O.serverDiscovery.trackSectionNotInterested(M), []),
      x = g.useCallback(
        (M) => {
          n((E) => E.filter((j) => j.id !== M));
        },
        [n],
      ),
      F = g.useCallback(() => O.serverDiscovery.loadAutocompleteSuggestions(), []),
      y = g.useCallback((M) => O.serverDiscovery.loadServerModal(M), []),
      w = g.useCallback((M) => {
        O.openUri(M, lr.INITIATOR_SOCIAL_LINK);
      }, []),
      k = g.useCallback((M) => {
        const E = M.currentTarget.querySelector("[data-server-discovery-scroll-container]");
        !(E instanceof HTMLElement) ||
          (M.target instanceof Node && E.contains(M.target)) ||
          (E.scrollTop += M.deltaY);
      }, []),
      b = g.useCallback(
        async (M) => {
          const E = await O.serverDiscovery.searchServers(M);
          return [
            {
              id: Ex0,
              name: e.searchResults,
              icon: V.PI_MAGNETIC_COMPASS_SOLID,
              showNotInterested: !1,
              cardSize: "md",
              cards: E,
              forceExpanded: !0,
            },
          ];
        },
        [e.searchResults],
      ),
      S = g.useMemo(
        () =>
          i.jsx(P21, {
            translations: e,
            activeTab: "discover",
            onServers: () => {
              (O.playClickSound(), O.setScreen(U3.MULTIPLAYER));
            },
          }),
        [e],
      );
    return i.jsxs(jx0, {
      onWheel: k,
      children: [
        i.jsx(y10, {
          translations: e,
          sections: r,
          gameTypes: a,
          loading: o,
          onSearch: b,
          searchPlaceholder: s > 0 ? e.searchServersWithCount(s) : e.searchServers,
          loadSuggestions: F,
          pingServer: C,
          joinServer: h,
          saveServer: p,
          notInterested: m,
          onSectionDismissed: x,
          loadServerModal: y,
          openUrl: w,
          friendsByServerMappingsId: t,
          headerCenter: S,
          onClose: () => {
            (O.playClickSound(), O.setScreen(U3.NULL));
          },
        }),
        u &&
          i.jsx(Dx0, {
            announcement: u,
            translations: e,
            joinServer: h,
            saveServer: p,
            loadServerModal: y,
            openUrl: w,
            onClose: () => d(void 0),
          }),
      ],
    });
  }