package com.brimvisual;

import com.brimvisual.feature.FeatureManager;
import com.brimvisual.feature.impl.AutoSprint;
import com.brimvisual.feature.impl.CustomFog;
import com.brimvisual.feature.impl.Stretch;
import com.brimvisual.feature.impl.Zoom;
import com.brimvisual.feature.Config;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.glfw.GLFW;

public class BrimVisualClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        // 1. Регистрируем все функции
        FeatureManager.register(
            new AutoSprint(),
            new Zoom(),
            new CustomFog(),
            new Stretch()
        );

        // 2. Загружаем конфиг (чтобы настройки сохранились после перезахода)
        Config.load();

        // 3. Регистрируем клавишу для зума (если она есть в классе Zoom)
        // Примечание: в классе Zoom мы тоже должны зарегистрировать KeyBinding, 
        // но здесь можно сделать глобальную инициализацию, если нужно.
        // Для простоты оставим регистрацию внутри Zoom, но убедимся, что она вызывается.
        // В нашем коде Zoom.registerKey() нужно вызвать явно или в конструкторе.
        // Давай вызовем здесь для надежности:
        Zoom.registerKey();
    }
}
