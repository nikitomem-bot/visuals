package com.you.visuals;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Главный класс мода (точка входа на клиенте).
 * Fabric вызывает onInitializeClient() один раз при запуске игры.
 * Пока здесь только лог: проверяем, что мод загрузился.
 * Менеджер модулей и рендер добавим на Шаге 2.
 */
public class VisualsClient implements ClientModInitializer {

    public static final String MOD_ID = "visualsmod";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("Visuals Mod загружен");
    }
}
