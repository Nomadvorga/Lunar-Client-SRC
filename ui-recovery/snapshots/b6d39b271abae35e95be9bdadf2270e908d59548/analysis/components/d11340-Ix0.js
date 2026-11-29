Ix0 = () => {
    var S;
    const [e, t] = g.useState(!1),
      [r, o] = g.useState(),
      [n, s] = g.useState(),
      [l, a] = g.useState(),
      [c, d] = g.useState(),
      [u, C] = g.useState(),
      [h, p] = g.useState(),
      [m, x] = g.useState(),
      [F, y] = g.useState(),
      [w, k] = g.useState(),
      b = (M) => (E) => {
        O.shaderEditor.updateMiscToggle(M, E);
      };
    return (
      S2(O.shaderEditor, (M) => {
        o(M);
      }),
      S2(O.shaderEditor, (M) => {
        a(M);
      }),
      S2(O.shaderEditor, (M) => {
        s(M);
      }),
      S2(O.shaderEditor, (M) => {
        d(M);
      }),
      S2(O.shaderEditor, (M) => {
        C(M);
      }),
      S2(O.shaderEditor, (M) => {
        p(M);
      }),
      S2(O.shaderEditor, (M) => {
        x(M);
      }),
      S2(O.shaderEditor, (M) => {
        y(M);
      }),
      S2(O.shaderEditor, (M) => {
        k(M);
      }),
      i.jsxs("div", {
        children: [
          i.jsxs(f20, {
            cosmeticPath: (r == null ? void 0 : r.cosmeticPath) ?? "",
            onExportButton: () => t(!0),
            fps: w == null ? void 0 : w.fps,
            onClose: () => {
              O.setScreen(U3.NULL);
            },
            children: [
              r &&
                l &&
                c &&
                u &&
                n &&
                i.jsx(h20, {
                  hasShaderData: r.hasShaderData,
                  resX: r.resX,
                  resY: r.resY,
                  allUniforms: l.allUniforms,
                  selectedUniforms: l.selectedUniforms,
                  hiddenUniforms: l.hiddenUniforms,
                  samplers: n.samplers,
                  vshCustom: c.vshCustom,
                  vsh: c.vsh,
                  vshStatics: c.vshStatics,
                  vshUseUniforms: c.vshUseUniforms,
                  fshCustom: u.fshCustom,
                  fsh: u.fsh,
                  fshStatics: u.fshStatics,
                  limitTo20FPS: r.limitTo20FPS,
                  autoHotReload: r.autoHotReload,
                  onResolution: O.shaderEditor.updateResolution,
                  onLimitFps: b(Fn.LIMIT_TICK),
                  onVshUniforms: b(Fn.VSH_UNIFORMS),
                  onAutoHotReload: b(Fn.AUTO_HOT_RELOAD),
                  onUniform: O.shaderEditor.toggleUniform,
                  onUniformHide: O.shaderEditor.toggleHiddenUniform,
                  onShaderType: O.shaderEditor.updateShaderType,
                  onStaticShader: O.shaderEditor.updateStaticShader,
                  onCustomShaderRequest: O.shaderEditor.requestCustomShader,
                  onCreateSampler: O.shaderEditor.createSampler,
                  onRequestSamplerFile: O.shaderEditor.requestSamplerFile,
                  onRequestSamplerRename: O.shaderEditor.requestSamplerRename,
                  onRequestDeleteSampler: O.shaderEditor.requestDeleteSampler,
                  onHotReload: O.shaderEditor.requestHotReload,
                  onRunAction: O.shaderEditor.requestFeedAction,
                }),
              r &&
                h &&
                m &&
                i.jsx(p20, {
                  hasShaderData: r.hasShaderData,
                  texPreviewSeparate: h.texPreviewSeparate,
                  errors: m.errors,
                  warnings: m.warnings,
                  onSeparateFaces: b(Fn.TEX_PREVIEW_SEPARATE),
                  onFeedAction: O.shaderEditor.requestFeedAction,
                  onExportButton: () => {
                    t(!0);
                  },
                  children: i.jsx(ng, { id: "shader-fb-preview", flipY: !1 }),
                }),
              F &&
                i.jsx(g20, {
                  playerPreviewCloth: F.playerPreviewCloth,
                  onClothCloak: b(Fn.PLAYER_PREVIEW_CLOTH),
                  children: i.jsx(
                    G0,
                    {
                      id: "SHADER_EDITOR_PLAYER_PREVIEW",
                      skin: K0.SELF,
                      display: z0.CLOAK,
                      ignoreDisplayZoomOffsets: !0,
                      zoom: 0.75,
                      renderContext: N0.IN_COSMETIC_PLAYER_MODEL,
                      cosmetics: [
                        {
                          id: (r == null ? void 0 : r.cosmeticId) ?? -1e3,
                          metadata: { clothCloak: F.playerPreviewCloth },
                        },
                      ],
                      canDragModel: !0,
                      canRotateHorizontal: !0,
                      canRotateVertical: !0,
                      canManuallyZoom: !0,
                    },
                    "SHADER_EDITOR_PLAYER_PREVIEW",
                  ),
                }),
            ],
          }),
          e &&
            i.jsx(b10, {
              cosmeticPath: r == null ? void 0 : r.cosmeticPath,
              canExportCDN:
                (((S = m == null ? void 0 : m.errors) == null ? void 0 : S.length) ?? 0) == 0,
              onExport: (M) => {
                O.shaderEditor.requestFeedAction(M ? "export:cdn" : "export:dev");
              },
              onClose: () => {
                t(!1);
              },
            }),
        ],
      })
    );
  }