Gu0 = () => {
    const e = k41(),
      t = J1((r) => r.assetsclient.serverDiscovery.announcement);
    return i.jsx(Uu0, {
      children: i.jsx(Ku0, {
        children: i.jsx(P21, {
          translations: e,
          activeTab: "servers",
          announcement: t,
          onDiscover: () => {
            (O.playClickSound(), O.serverDiscovery.openDiscovery());
          },
          onAnnouncement: (r) => {
            (O.playClickSound(), O.serverDiscovery.openDiscovery(r.server.serverMappingsId));
          },
        }),
      }),
    });
  }