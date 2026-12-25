package acmenu;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class AcMenu implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        KeyBinding key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "AutoCrystal меню", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "AutoCrystal"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (key.wasPressed()) {
                if (client.player != null) client.setScreen(new Menu());
            }
        });
    }

    static class Menu extends Screen {
        Menu() { super(Text.literal("AutoCrystal")); }

        @Override
        protected void init() {
            int x = width / 2, y = height / 2 - 60;
            add("Увімкнути / вимкнути", 7, x - 100, y, 200);
            add("Вороги", 1, x - 100, y + 40, 64);
            add("Тварини", 2, x - 32, y + 40, 64);
            add("Всі моби", 3, x + 36, y + 40, 64);
            add("Швидко", 4, x - 100, y + 80, 64);
            add("Середньо", 5, x - 32, y + 80, 64);
            add("Повільно", 6, x + 36, y + 80, 64);
        }

        private void add(String label, int value, int x, int y, int w) {
            addDrawableChild(ButtonWidget.builder(Text.literal(label), b -> {
                if (client.player != null)
                    client.player.networkHandler.sendChatCommand("trigger ac.menu set " + value);
            }).dimensions(x, y, w, 20).build());
        }

        @Override
        public void renderBackground(DrawContext c, int mouseX, int mouseY, float delta) {
            int x = width / 2, y = height / 2 - 60;
            c.fill(x - 112, y - 28, x + 112, y + 110, 0xE0202230);
            c.drawCenteredTextWithShadow(textRenderer, "AutoCrystal", x, y - 18, 0xC9A0FF);
            c.drawCenteredTextWithShadow(textRenderer, "Кого бахати", x, y + 28, 0xFFFFFF);
            c.drawCenteredTextWithShadow(textRenderer, "Швидкість", x, y + 68, 0xFFFFFF);
        }

        @Override
        public boolean shouldPause() { return false; }
    }
}
