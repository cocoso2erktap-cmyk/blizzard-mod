package simsdlc.mixin;

import com.mojang.blaze3d.pipeline.CompiledRenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.GpuDevice;
import net.minecraft.client.gl.ShaderLoader;
import net.minecraft.client.gl.ShaderSourceGetter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(ShaderLoader.class)
public class ShaderLoaderMixin {

    @Redirect(
            method = "apply(Lnet/minecraft/client/gl/ShaderLoader$Definitions;Lnet/minecraft/resource/ResourceManager;Lnet/minecraft/util/profiler/Profiler;)V",
            at = @At(
                    value = "INVOKE",
                    target = "Lcom/mojang/blaze3d/systems/GpuDevice;precompilePipeline(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/client/gl/ShaderSourceGetter;)Lcom/mojang/blaze3d/pipeline/CompiledRenderPipeline;"
            ),
            require = 0
    )
    private CompiledRenderPipeline simsdlc$safePrecompilePipeline(GpuDevice instance, RenderPipeline pipeline, ShaderSourceGetter getter) {
        try {
            return instance.precompilePipeline(pipeline, getter);
        } catch (Throwable t) {
            System.err.println("[SimsDLC] Warning: Shader pipeline failed to precompile: " + (pipeline != null ? pipeline.getLocation() : "null")
                    + " (" + t.getMessage() + "), skipping precompile to prevent startup crash.");
            t.printStackTrace();
            return () -> true;
        }
    }
}
