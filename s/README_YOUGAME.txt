Blizzard — 3D Снег, Сугробы, Следы, Сосульки и Метель (Fabric 1.21.11)
==========================================================================

Чистые исходники без обфускации, без сбилженных файлов/логов/лишних ассетов.

Состав архива:
1) java/modules/Blizzard.java                — основной модуль (снежинки, порывы ветра, метельный дым, звук, настройки)
2) java/render/SnowCoverMesh.java            — 3D-покров до 120 блоков (LOD 2x2/3x3, cone culling, гладкие закругления, пиксельное задувание под деревья, листва, сосульки, сглаженный свет)
3) java/render/SnowFootprints.java           — объёмные 3D-следы с yaw-POM параллаксом
4) java/render/BlizzardPipelines.java        — RenderPipeline / RenderLayer (SNOW_WORLD и QUADS_DEPTH_LAYER)
5) java/events/WorldRenderEvent.java         — ивент рендера мира
6) java/mixin/FogRendererMixin.java          — белый туман (Whiteout)
7) java/mixin/WeatherRenderingMixin.java     — скрытие ванильных частиц погоды
8) java/mixin/WorldRendererWeatherMixin.java — скрытие ванильного рендера погоды
9) java/mixin/ShaderLoaderMixin.java         — защита от краша при предкомпиляции шейдеров
10) java/mixin/GameRendererMixin_WorldRenderHook.txt — хук в GameRenderer.renderWorld для вызова WorldRenderEvent
11) resources/assets/simsdlc/shaders/core/snow_world.vsh & snow_world.fsh — GLSL-шейдеры снега/дыма/следов/сосулек

Как подключить и скомпилировать (Gradle + Fabric Loom 1.21.11):
1. Скопируй Java-файлы к себе в проект и замени пакеты `simsdlc.*` на свои.
2. Замени базовые классы модуля/настроек (`ModuleStructure`, `BooleanSetting`, `SliderSettings`, `SelectSetting`, `ColorSetting`, `EventHandler`) и `FullBright.getInstance()` на классы своей базы (или оставь только `StatusEffects.NIGHT_VISION`).
3. Положи `snow_world.vsh` и `snow_world.fsh` в `src/main/resources/assets/<твой_modid>/shaders/core/` и в `BlizzardPipelines.java` замени `"simsdlc"` на `<твой_modid>`.
4. Подключи хук `GameRenderer.renderWorld` (см. `GameRendererMixin_WorldRenderHook.txt`) и добавь миксины `FogRendererMixin`, `WeatherRenderingMixin`, `WorldRendererWeatherMixin`, `ShaderLoaderMixin` в свой `mixins.json`.
5. Сборка через Gradle: `./gradlew build` (полученный `.jar` из `build/libs/` кидаешь в папку `mods/`).
