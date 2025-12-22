package com.ximr.disgusting;

import com.ximr.disgusting.entity.CockroachEntity;
import com.ximr.disgusting.item.OothecaItem;
import com.ximr.disgusting.model.CockroachModel;
import com.ximr.disgusting.provider.CockroachInfestationProvider;
import com.ximr.disgusting.renderer.CockroachEntityRenderer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.*;
import net.minecraft.world.level.block.entity.BedBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.AttachCapabilitiesEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Disgusting.MODID)
public class Disgusting {

    public static final String MODID = "disgusting";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPE = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES,MODID);
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Item> COCKROACH_SUMMON_ITEM = ITEMS.register("cockroach_spawn_egg",()-> new ForgeSpawnEggItem(Disgusting.COCKROACH,0x381917,0x592420,new Item.Properties()));
    public static final RegistryObject<EntityType<CockroachEntity>> COCKROACH = ENTITY_TYPE.register("cockroach",()->EntityType.Builder.of(CockroachEntity::new, MobCategory.AMBIENT).sized(0.2f,0.2f).build("cockroach"));
    public static final RegistryObject<Item> OOTHECA_ITEM = ITEMS.register("ootheca", () -> new OothecaItem(new Item.Properties()));

    public static final RegistryObject<CreativeModeTab> DISGUSTING_TAB = CREATIVE_MODE_TABS.register("disgusting", () -> CreativeModeTab.builder().withTabsBefore(CreativeModeTabs.COMBAT).icon(() -> OOTHECA_ITEM.get().getDefaultInstance()).displayItems((parameters, output) -> {
        output.accept(OOTHECA_ITEM.get());
        output.accept(COCKROACH_SUMMON_ITEM.get());
    }).build());

    @SuppressWarnings("removal")
    public Disgusting() {
        IEventBus bus= FMLJavaModLoadingContext.get().getModEventBus();
        bus.addListener(this::commonSetup);
        ITEMS.register(bus);
        CREATIVE_MODE_TABS.register(bus);
        ENTITY_TYPE.register(bus);
        MinecraftForge.EVENT_BUS.register(this);
        bus.addListener(this::addCreative);
        bus.addListener(Disgusting::EntityAttributeEvent);
        bus.addListener(Disgusting::registerEntityRenderers);
        bus.addListener(Disgusting::registerLayerDefinition);
        bus.addListener(Disgusting::attachCapabilities);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) event.accept(OOTHECA_ITEM);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }

    @Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {

        }
    }
    @SubscribeEvent
    public static void EntityAttributeEvent(EntityAttributeCreationEvent event){
        event.put(Disgusting.COCKROACH.get(),CockroachEntity.attribute().build());
    }
    @SubscribeEvent
    public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(Disgusting.COCKROACH.get(), CockroachEntityRenderer::new);
    }
    @SubscribeEvent
    public static void registerLayerDefinition(EntityRenderersEvent.RegisterLayerDefinitions event){
        event.registerLayerDefinition(CockroachModel.LAYER_LOCATION,CockroachModel::createBodyLayer);
    }
    @SubscribeEvent
    public static void attachCapabilities(AttachCapabilitiesEvent<BlockEntity> event){
        if(event.getObject() instanceof BedBlockEntity){
            event.addCapability(ResourceLocation.fromNamespaceAndPath(MODID,"cockroach_infestation"),new CockroachInfestationProvider());
        }
    }
}
