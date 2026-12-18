package jack.wildlifespotter;

import java.util.Map;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.CreativeModeTab.Row;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAssets;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;

public class Trophies implements ModInitializer {
    public static final String MOD_ID = "wildlifespotter";
    public static final String[] IDS = new String[]{
        "trophy_animal_lover",
        "trophy_field_naturalist",
        "trophy_seasoned_tracker",
        "trophy_expedition_leader",
        "trophy_seen_them_all",
        "trophy_farm_animals",
        "trophy_horses_and_llamas",
        "trophy_pets",
        "trophy_nether",
        "trophy_end",
        "trophy_ocean_and_shore",
        "trophy_sea_bear"
    };
    private static final Item[] ITEMS = new Item[IDS.length];
    private static Item SEA_BEAR_HAT;
    private static final ArmorMaterial SEA_BEAR_HAT_MATERIAL = new ArmorMaterial(
        5,
        Map.of(ArmorType.BOOTS, 1, ArmorType.LEGGINGS, 2, ArmorType.CHESTPLATE, 3, ArmorType.HELMET, 1, ArmorType.BODY, 3),
        15,
        SoundEvents.ARMOR_EQUIP_LEATHER,
        0.0F,
        0.0F,
        TagKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("wildlifespotter", "repairs_sea_bear_hat")),
        ResourceKey.create(EquipmentAssets.ROOT_ID, Identifier.fromNamespaceAndPath("wildlifespotter", "sea_bear_hat"))
    );

    public void onInitialize() {
        for (int i = 0; i < IDS.length; i++) {
            Identifier id = Identifier.fromNamespaceAndPath("wildlifespotter", IDS[i]);
            ResourceKey blockKey = ResourceKey.create(Registries.BLOCK, id);
            TrophyBlock block = new TrophyBlock(Properties.of().strength(5.0F).sound(BlockSoundSets.METAL).noOcclusion().lightLevel(state -> 5).setId(blockKey));
            Registry.register(BuiltInRegistries.BLOCK, blockKey, block);
            ResourceKey itemKey = ResourceKey.create(Registries.ITEM, id);
            ITEMS[i] = Registry.register(
                BuiltInRegistries.ITEM,
                itemKey,
                new BlockItem(block, new net.minecraft.world.item.Item.Properties().setId(itemKey).useBlockDescriptionPrefix().rarity(Rarity.EPIC))
            );
        }

        ResourceKey hatKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("wildlifespotter", "sea_bear_hat"));
        SEA_BEAR_HAT = Registry.register(
            BuiltInRegistries.ITEM,
            hatKey,
            new Item(
                new net.minecraft.world.item.Item.Properties()
                    .setId(hatKey)
                    .durability(ArmorType.HELMET.getDurability(SEA_BEAR_HAT_MATERIAL.durability()))
                    .attributes(SEA_BEAR_HAT_MATERIAL.createAttributes(ArmorType.HELMET))
                    .enchantable(SEA_BEAR_HAT_MATERIAL.enchantmentValue())
                    .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.HEAD).setEquipSound(SEA_BEAR_HAT_MATERIAL.equipSound()).build())
                    .repairable(SEA_BEAR_HAT_MATERIAL.repairIngredient())
                    .rarity(Rarity.EPIC)
            )
        );
        Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            Identifier.fromNamespaceAndPath("wildlifespotter", "trophies"),
            CreativeModeTab.builder(Row.TOP, 0)
                .title(Component.translatable("itemGroup.wildlifespotter"))
                .icon(() -> new ItemStack(ITEMS[4]))
                .displayItems((parameters, output) -> {
                    for (Item item : ITEMS) {
                        output.accept(item);
                    }

                    output.accept(SEA_BEAR_HAT);
                })
                .build()
        );
    }
}
