package dev.renderhud.deobfuscated.communication;

import dev.renderhud.deobfuscated.ModuleBridge;
import dev.renderhud.deobfuscated.PortableSettings;
import net.minecraft.client.gui.screen.Screen;

/** Reuses the root scalar settings view while persisting through the registered parent bridge. */
final class SettingsPage extends CommunicationScreen {
    private final ModuleBridge owner;
    private final Object bean;
    private final Runnable apply;
    SettingsPage(Screen parent, ModuleBridge owner, Object bean, Runnable apply) {
        super(parent, owner.id() + " settings"); this.owner = owner; this.bean = bean; this.apply = apply;
    }
    @Override protected void init() {
        begin();
        for (var option : PortableSettings.options(bean)) {
            String unavailable = owner.settingUnavailableReason(option.path());
            if (!unavailable.isEmpty()) {
                label(option.path() + ": unavailable");
                label(unavailable);
                continue;
            }
            if (option.type() == boolean.class) button(option.path() + ": " + option.value(), () -> {
                PortableSettings.change(bean, option.path(), Boolean.toString(!Boolean.TRUE.equals(option.value()))); save(); clearAndInit();
            });
            else if (!option.choices().isEmpty()) button(option.path() + ": " + option.value(), () -> {
                int index = option.choices().indexOf(String.valueOf(option.value()));
                PortableSettings.change(bean, option.path(), option.choices().get((index + 1) % option.choices().size())); save(); clearAndInit();
            });
            else {
                var edit = field(option.path(), String.valueOf(option.value()));
                button("Apply " + option.path(), () -> { PortableSettings.change(bean, option.path(), edit.getText()); save(); notice = "Saved " + option.path(); });
            }
        }
        done();
    }
    private void save() { apply.run(); CommunicationModules.persist(owner); }
}
