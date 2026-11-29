Ba0 = () => {
    var d, u;
    const e = wk(),
      t = J1((C) => C.storePreview),
      r = (d = t.previewEntry) == null ? void 0 : d.id,
      o = (((u = t.previewEntries) == null ? void 0 : u.length) ?? 0) > 0,
      n = async () => {
        (await O.playClickSound(), await O.setScreen(U3.NULL));
      },
      s = async () => {
        (await O.playClickSound(), await O.cosmeticPreview.exitPreview());
      },
      l = async () => {
        (await O.playClickSound(), await O.cosmeticPreview.openStore());
      },
      a = async () => {
        (await O.playClickSound(), await O.cosmeticPreview.openPreviewModal());
      },
      c = r
        ? async () => {
            (await O.playClickSound(), await O.cosmeticPreview.checkout(r));
          }
        : void 0;
    return i.jsx(lS2, {
      showBackToStore: !0,
      showInstantCheckout: r !== void 0,
      showPreviewCosmetics: o,
      translations: e,
      onReturnToGame: n,
      onExit: s,
      onStore: l,
      onInstantCheckout: c,
      onPreviewCosmetics: a,
    });
  }