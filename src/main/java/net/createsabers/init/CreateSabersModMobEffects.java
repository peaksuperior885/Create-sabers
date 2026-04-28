/*    */ package net.createsabers.init;
/*    */ 
/*    */ import net.createsabers.potion.BrassNauseaMobEffect;
/*    */ import net.createsabers.potion.ScatteredZincMobEffect;
/*    */ import net.minecraft.world.effect.MobEffect;
/*    */ import net.minecraftforge.registries.DeferredRegister;
/*    */ import net.minecraftforge.registries.ForgeRegistries;
/*    */ import net.minecraftforge.registries.RegistryObject;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ public class CreateSabersModMobEffects
/*    */ {
/* 18 */   public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, "create_sabers");
/* 19 */   public static final RegistryObject<MobEffect> BRASS_NAUSEA = REGISTRY.register("brass_nausea", () -> new BrassNauseaMobEffect());
/* 20 */   public static final RegistryObject<MobEffect> SCATTERED_ZINC = REGISTRY.register("scattered_zinc", () -> new ScatteredZincMobEffect());
/*    */ }


/* Location:              C:\Users\sylwe\Downloads\create_sabers-1.20.1-1.3.0 (1).jar!\net\createsabers\init\CreateSabersModMobEffects.class
 * Java compiler version: 17 (61.0)
 * JD-Core Version:       1.2.3
 */