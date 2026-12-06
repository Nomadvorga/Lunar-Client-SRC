package dev.renderhud.deobfuscated.hud;

import dev.lunarmodules.modules.stopwatch.Timer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;

final class TimerDurationScreen extends Screen {
    private final Screen parent;
    private final Timer timer;
    private final Runnable save;
    private TextFieldWidget hours, minutes, seconds;
    private String error = "";
    TimerDurationScreen(Screen parent, Timer timer, Runnable save) {
        super(Text.literal("Timer duration")); this.parent = parent; this.timer = timer; this.save = save;
    }
    @Override protected void init() {
        hours = field(-110, timer.settings().hours(), "Hours");
        minutes = field(-30, timer.settings().minutes(), "Minutes");
        seconds = field(50, timer.settings().seconds(), "Seconds");
        addDrawableChild(ButtonWidget.builder(Text.literal("Apply"), button -> {
            try {
                int h = Integer.parseInt(hours.getText()), m = Integer.parseInt(minutes.getText()), s = Integer.parseInt(seconds.getText());
                if (h < 0 || h > 23 || m < 0 || m > 59 || s < 0 || s > 59) throw new IllegalArgumentException("Hours 0–23; minutes and seconds 0–59");
                timer.settings().hours(h); timer.settings().minutes(m); timer.settings().seconds(s); save.run(); close();
            } catch (RuntimeException failure) { error = String.valueOf(failure.getMessage()); }
        }).dimensions(width / 2 - 110, height / 2 + 18, 105, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.translatable("gui.cancel"), button -> close())
                .dimensions(width / 2 + 5, height / 2 + 18, 105, 20).build());
    }
    private TextFieldWidget field(int offset, int value, String label) {
        var field = addDrawableChild(new TextFieldWidget(textRenderer, width / 2 + offset, height / 2 - 16, 60, 20, Text.literal(label)));
        field.setMaxLength(2); field.setText(String.valueOf(value)); return field;
    }
    @Override public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(textRenderer, title, width / 2, height / 2 - 60, -1);
        context.drawCenteredTextWithShadow(textRenderer, "Hours       Minutes      Seconds", width / 2, height / 2 - 34, -1);
        if (!error.isEmpty()) context.drawCenteredTextWithShadow(textRenderer, error, width / 2, height / 2 + 48, 0xffff7777);
    }
    @Override public void close() { client.setScreen(parent); }
}
