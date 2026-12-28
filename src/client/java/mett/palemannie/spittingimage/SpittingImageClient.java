package mett.palemannie.spittingimage;

import mett.palemannie.spittingimage.entity.ModEntities;
import net.fabricmc.api.ClientModInitializer;
//import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class SpittingImageClient implements ClientModInitializer {

    @Override
    public void onInitializeClient() {

        KeyInputHandler.register();
        //EntityRendererRegistry.register(ModEntities.SPIT, SpitRenderer::new);
        EntityRenderers.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.SPIT, SpitRenderer::new);
        ModelLayerRegistry.registerModelLayer(SpitModel.SPIT, SpitModel::getTexturedModelData);
    }
}
