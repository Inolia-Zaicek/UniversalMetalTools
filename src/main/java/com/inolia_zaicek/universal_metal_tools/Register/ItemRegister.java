package com.inolia_zaicek.universal_metal_tools.Register;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.*;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

import static com.inolia_zaicek.universal_metal_tools.UniversalMetalTools.MODID;

public class ItemRegister {
    public static final DeferredRegister<Item> ZeroingITEM = DeferredRegister.create(Registries.ITEM, MODID);
    public static List<RegistryObject<Item>> CommonItem = new ArrayList<>(List.of());

    public static RegistryObject<Item> registerCommonMaterials(DeferredRegister<Item> register, String name, Supplier<? extends Item> sup){
        RegistryObject<Item> object = register.register(name,sup);
        CommonItem.add(object);
        return object;
    }
    //伤害：剑A的情况下，斧头A+2，镐A-2，锹A-1.5，锄固定为1
    // 攻击速度（镐统一-2.8，斧头-3.1，剑-2.4，锹-3，锄0
    ///铜
    //tag
    public static final TagKey<Item> copper = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/copper"));
    //等级（耐久等数据
    public static final Tier copper_TIER = new Tier() {
        public int getUses() { return 131; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(copper); }
    };
    //物品
    public static final RegistryObject<Item> copper_sword =registerCommonMaterials(ZeroingITEM, "copper_sword",
            ()->new SwordItem(copper_TIER, 4, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> copper_axe =registerCommonMaterials(ZeroingITEM, "copper_axe",
            ()->new AxeItem(copper_TIER, 6, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> copper_pickaxe =registerCommonMaterials(ZeroingITEM, "copper_pickaxe",
            ()->new PickaxeItem(copper_TIER, 2, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> copper_shovel =registerCommonMaterials(ZeroingITEM, "copper_shovel",
            ()->new ShovelItem(copper_TIER, 2.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> copper_hoe =registerCommonMaterials(ZeroingITEM, "copper_hoe",
            ()->new HoeItem(copper_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///铝
    //tag
    public static final TagKey<Item> aluminum = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/aluminum"));
    //等级（耐久等数据
    public static final Tier aluminum_TIER = new Tier() {
        public int getUses() { return 990; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(aluminum); }
    };
    //物品
    public static final RegistryObject<Item> aluminum_sword =registerCommonMaterials(ZeroingITEM, "aluminum_sword",
            ()->new SwordItem(aluminum_TIER, 5, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> aluminum_axe =registerCommonMaterials(ZeroingITEM, "aluminum_axe",
            ()->new AxeItem(aluminum_TIER, 7, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> aluminum_pickaxe =registerCommonMaterials(ZeroingITEM, "aluminum_pickaxe",
            ()->new PickaxeItem(aluminum_TIER, 3, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> aluminum_shovel =registerCommonMaterials(ZeroingITEM, "aluminum_shovel",
            ()->new ShovelItem(aluminum_TIER, 3.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> aluminum_hoe =registerCommonMaterials(ZeroingITEM, "aluminum_hoe",
            ()->new HoeItem(aluminum_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///铅
    //tag
    public static final TagKey<Item> lead = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/lead"));
    //等级（耐久等数据
    public static final Tier lead_TIER = new Tier() {
        public int getUses() { return 350; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(lead); }
    };
    //物品
    public static final RegistryObject<Item> lead_sword =registerCommonMaterials(ZeroingITEM, "lead_sword",
            ()->new SwordItem(lead_TIER, 5, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> lead_axe =registerCommonMaterials(ZeroingITEM, "lead_axe",
            ()->new AxeItem(lead_TIER, 7, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> lead_pickaxe =registerCommonMaterials(ZeroingITEM, "lead_pickaxe",
            ()->new PickaxeItem(lead_TIER, 3, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> lead_shovel =registerCommonMaterials(ZeroingITEM, "lead_shovel",
            ()->new ShovelItem(lead_TIER, 3.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> lead_hoe =registerCommonMaterials(ZeroingITEM, "lead_hoe",
            ()->new HoeItem(lead_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///镍
    //tag
    public static final TagKey<Item> nickel = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/nickel"));
    //等级（耐久等数据
    public static final Tier nickel_TIER = new Tier() {
        public int getUses() { return 1200; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(nickel); }
    };
    //物品
    public static final RegistryObject<Item> nickel_sword =registerCommonMaterials(ZeroingITEM, "nickel_sword",
            ()->new SwordItem(nickel_TIER, 6, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> nickel_axe =registerCommonMaterials(ZeroingITEM, "nickel_axe",
            ()->new AxeItem(nickel_TIER, 8, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> nickel_pickaxe =registerCommonMaterials(ZeroingITEM, "nickel_pickaxe",
            ()->new PickaxeItem(nickel_TIER, 4, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> nickel_shovel =registerCommonMaterials(ZeroingITEM, "nickel_shovel",
            ()->new ShovelItem(nickel_TIER, 4.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> nickel_hoe =registerCommonMaterials(ZeroingITEM, "nickel_hoe",
            ()->new HoeItem(nickel_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///锇
    //tag
    public static final TagKey<Item> osmium = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/osmium"));
    //等级（耐久等数据
    public static final Tier osmium_TIER = new Tier() {
        public int getUses() { return 1500; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 3; }//挖掘等级（钻石3
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(osmium); }
    };
    //物品
    public static final RegistryObject<Item> osmium_sword =registerCommonMaterials(ZeroingITEM, "osmium_sword",
            ()->new SwordItem(osmium_TIER, 7, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> osmium_axe =registerCommonMaterials(ZeroingITEM, "osmium_axe",
            ()->new AxeItem(osmium_TIER, 9, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> osmium_pickaxe =registerCommonMaterials(ZeroingITEM, "osmium_pickaxe",
            ()->new PickaxeItem(osmium_TIER, 5, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> osmium_shovel =registerCommonMaterials(ZeroingITEM, "osmium_shovel",
            ()->new ShovelItem(osmium_TIER, 5.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> osmium_hoe =registerCommonMaterials(ZeroingITEM, "osmium_hoe",
            ()->new HoeItem(osmium_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///铂
    //tag
    public static final TagKey<Item> platinum = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/platinum"));
    //等级（耐久等数据
    public static final Tier platinum_TIER = new Tier() {
        public int getUses() { return 1100; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 3; }//挖掘等级（钻石3
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(platinum); }
    };
    //物品
    public static final RegistryObject<Item> platinum_sword =registerCommonMaterials(ZeroingITEM, "platinum_sword",
            ()->new SwordItem(platinum_TIER, 7, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> platinum_axe =registerCommonMaterials(ZeroingITEM, "platinum_axe",
            ()->new AxeItem(platinum_TIER, 9, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> platinum_pickaxe =registerCommonMaterials(ZeroingITEM, "platinum_pickaxe",
            ()->new PickaxeItem(platinum_TIER, 5, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> platinum_shovel =registerCommonMaterials(ZeroingITEM, "platinum_shovel",
            ()->new ShovelItem(platinum_TIER, 5.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> platinum_hoe =registerCommonMaterials(ZeroingITEM, "platinum_hoe",
            ()->new HoeItem(platinum_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///银
    //tag
    public static final TagKey<Item> silver = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/silver"));
    //等级（耐久等数据
    public static final Tier silver_TIER = new Tier() {
        public int getUses() { return 460; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级（钻石3
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(silver); }
    };
    //物品
    public static final RegistryObject<Item> silver_sword =registerCommonMaterials(ZeroingITEM, "silver_sword",
            ()->new SwordItem(silver_TIER, 5, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> silver_axe =registerCommonMaterials(ZeroingITEM, "silver_axe",
            ()->new AxeItem(silver_TIER, 7, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> silver_pickaxe =registerCommonMaterials(ZeroingITEM, "silver_pickaxe",
            ()->new PickaxeItem(silver_TIER, 3, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> silver_shovel =registerCommonMaterials(ZeroingITEM, "silver_shovel",
            ()->new ShovelItem(silver_TIER, 3.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> silver_hoe =registerCommonMaterials(ZeroingITEM, "silver_hoe",
            ()->new HoeItem(silver_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///锡
    //tag
    public static final TagKey<Item> tin = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/tin"));
    //等级（耐久等数据
    public static final Tier tin_TIER = new Tier() {
        public int getUses() { return 320; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级（钻石3
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(tin); }
    };
    //物品
    public static final RegistryObject<Item> tin_sword =registerCommonMaterials(ZeroingITEM, "tin_sword",
            ()->new SwordItem(tin_TIER, 5, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> tin_axe =registerCommonMaterials(ZeroingITEM, "tin_axe",
            ()->new AxeItem(tin_TIER, 7, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> tin_pickaxe =registerCommonMaterials(ZeroingITEM, "tin_pickaxe",
            ()->new PickaxeItem(tin_TIER, 3, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> tin_shovel =registerCommonMaterials(ZeroingITEM, "tin_shovel",
            ()->new ShovelItem(tin_TIER, 3.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> tin_hoe =registerCommonMaterials(ZeroingITEM, "tin_hoe",
            ()->new HoeItem(tin_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    ///铀
    //tag
    public static final TagKey<Item> uranium = TagKey.create(Registries.ITEM,new ResourceLocation("forge","ingots/uranium"));
    //等级（耐久等数据
    public static final Tier uranium_TIER = new Tier() {
        public int getUses() { return 750; } // 自定义耐久
        public float getSpeed() { return 0.0F; }
        public float getAttackDamageBonus() {return 0F;}
        public int getLevel() { return 2; }//挖掘等级（钻石3
        public int getEnchantmentValue() { return 14; }//附魔等级
        public @NotNull Ingredient getRepairIngredient() { return Ingredient.of(uranium); }
    };
    //物品
    public static final RegistryObject<Item> uranium_sword =registerCommonMaterials(ZeroingITEM, "uranium_sword",
            ()->new SwordItem(uranium_TIER, 6, -2.4F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> uranium_axe =registerCommonMaterials(ZeroingITEM, "uranium_axe",
            ()->new AxeItem(uranium_TIER, 8, -3.1F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> uranium_pickaxe =registerCommonMaterials(ZeroingITEM, "uranium_pickaxe",
            ()->new PickaxeItem(uranium_TIER, 4, -2F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> uranium_shovel =registerCommonMaterials(ZeroingITEM, "uranium_shovel",
            ()->new ShovelItem(uranium_TIER, 4.5F, -1.5F, new Item.Properties().stacksTo(1)  )  );
    public static final RegistryObject<Item> uranium_hoe =registerCommonMaterials(ZeroingITEM, "uranium_hoe",
            ()->new HoeItem(uranium_TIER, 1, 0F, new Item.Properties().stacksTo(1)  )  );

    public static void register(IEventBus bus){
        ZeroingITEM.register(bus);
    }
}