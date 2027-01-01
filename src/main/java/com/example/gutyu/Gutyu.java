package com.example.gutyu;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(Gutyu.MOD_ID)
public class Gutyu {

	public static final String MOD_ID = "gutyu";

	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MOD_ID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

	// ---- الميزات المولدة تلقائياً (forge/neo native) ----
	public static final RegistryObject<Item> OBJECT_OBJECT = ITEMS.register("object_object",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "teleport", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_2 = ITEMS.register("object_object_2",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT = ITEMS.register("object_object",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_2 = ITEMS.register("object_object_2",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_3 = ITEMS.register("object_object_3",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_4 = ITEMS.register("object_object_4",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_5 = ITEMS.register("object_object_5",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_6 = ITEMS.register("object_object_6",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "spawn_aimed", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_7 = ITEMS.register("object_object_7",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_8 = ITEMS.register("object_object_8",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_9 = ITEMS.register("object_object_9",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_10 = ITEMS.register("object_object_10",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_11 = ITEMS.register("object_object_11",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_12 = ITEMS.register("object_object_12",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT = ITEMS.register("object_object",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "heal", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_2 = ITEMS.register("object_object_2",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_3 = ITEMS.register("object_object_3",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_4 = ITEMS.register("object_object_4",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_5 = ITEMS.register("object_object_5",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_6 = ITEMS.register("object_object_6",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_7 = ITEMS.register("object_object_7",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_8 = ITEMS.register("object_object_8",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_9 = ITEMS.register("object_object_9",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_10 = ITEMS.register("object_object_10",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "summon", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_11 = ITEMS.register("object_object_11",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "summon", "", 6, 300, 5));
	public static final RegistryObject<Item> OBJECT_OBJECT_12 = ITEMS.register("object_object_12",
			() -> new CapItem(new Item.Properties().stacksTo(1).durability(120), "area_damage", "", 6, 300, 5));

	public static class CapItem extends Item {
		public final String prim;
		public final String entityId;
		public final int dmg;
		public final int cooldownTicks;
		public final int radius;
		public CapItem(Properties properties, String prim, String entityId, int dmg, int cooldownTicks, int radius) {
			super(properties);
			this.prim = prim == null ? "area_damage" : prim; this.entityId = entityId == null ? "" : entityId; this.dmg = dmg; this.cooldownTicks = cooldownTicks; this.radius = radius;
		}

		public float dmgF() { return (float) this.dmg; }
		public double radiusF() { return (double) this.radius; }

		@Override
		public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
			if (level.isClientSide) return InteractionResultHolder.consume(stack0());
			ItemStack stack = player.getItemInHand(hand);
			switch (this.prim) {
				case "summon": {
			for (int i = 0; i < 2; i++) {
				EntityType.byString((this.entityId.isEmpty() ? "minecraft:iron_golem" : this.entityId)).ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(player.blockPosition(), 0.0F, 0.0F); level.addFreshEntity(e); } });
			}
			level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.WOLF_AMBIENT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					break;
				}
				case "spawn_aimed": {
		var look = player.getLookAngle();
EntityType.byString((this.entityId.isEmpty() ? "minecraft:fireball" : this.entityId)).ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(player.getEyePosition()); e.setDeltaMovement(look.scale(1.5D)); level.addFreshEntity(e); } });
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.GHAST_SHOOT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					break;
				}
				case "lightning": {
		var hit = player.pick(64.0D, 1.0F, false);
		BlockPos at = BlockPos.containing(hit.getLocation());
EntityType.byString("minecraft:lightning_bolt").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(at, 0.0F, 0.0F); level.addFreshEntity(e); } });
		level.playSound(null, at, net.minecraft.sounds.SoundEvents.LIGHTNING_BOLT_THUNDER, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					break;
				}
				case "beam": {
		var look = player.getLookAngle();
		if (level instanceof net.minecraft.server.level.ServerLevel sl) {
			for (int i = 1; i <= 10; i++) {
				double d = i * 1.2D;
				sl.sendParticles(net.minecraft.core.particles.ParticleTypes.END_ROD, player.getX() + look.x * d, player.getEyePosition().y + look.y * d, player.getZ() + look.z * d, 2, 0.05D, 0.05D, 0.05D, 0.0D);
			}
		}
		var ehr = player.pick(24.0D, 1.0F, false);
		if (ehr instanceof net.minecraft.world.phys.EntityHitResult entHit && entHit.getEntity() instanceof net.minecraft.world.entity.LivingEntity target) {
			target.hurt(player.damageSources().magic(), this.dmgF());
		}
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.EXPERIENCE_ORB_PICKUP, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.4F);
					break;
				}
				case "teleport": {
		var look = player.getLookAngle();
		player.teleportTo(player.getX() + look.x * 10.0D, Math.max(-60.0D, player.getY() + look.y * 10.0D), player.getZ() + look.z * 10.0D);
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.ENDERMAN_TELEPORT, net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 1.2F);
					break;
				}
				case "area_damage": {
		var near = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, player.getBoundingBox().inflate(this.radiusF()));
		for (var t : near) {
			if (t == player || !(t instanceof net.minecraft.world.entity.monster.Monster)) continue;
			t.hurt(player.damageSources().magic(), this.dmgF());
			t.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 200, 1));
		}
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.LIGHTNING_BOLT_THUNDER, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
					break;
				}
				case "ignite": {
		var near = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, player.getBoundingBox().inflate(this.radiusF()));
		for (var t : near) {
			if (t == player || !(t instanceof net.minecraft.world.entity.monster.Monster)) continue;
			t.hurt(player.damageSources().magic(), this.dmgF());
			t.igniteForSeconds(8);
		}
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.BLAZE_SHOOT, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
					break;
				}
				case "iceburst": {
		var targets = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, player.getBoundingBox().inflate(this.radiusF()));
		for (net.minecraft.world.entity.LivingEntity t : targets) {
			if (t == player || !(t instanceof net.minecraft.world.entity.monster.Monster)) continue;
			t.hurt(player.damageSources().freeze(), this.dmgF());
			t.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 100, 2));
		}
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.GLASS_BREAK, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.6F);
					break;
				}
				case "heal": {
		player.heal(this.dmgF());
		player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.REGENERATION, 100, 1));
		player.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.DAMAGE_RESISTANCE, 200, 0));
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.PLAYER_LEVELUP, net.minecraft.sounds.SoundSource.PLAYERS, 0.8F, 1.2F);
					break;
				}
				case "rain": {
		var hitAt = BlockPos.containing(player.pick(28.0D, 1.0F, false).getLocation());
		for (int i = 0; i < 4; i++) {
			EntityType.byString("minecraft:lightning_bolt").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(hitAt.getX() + level.getRandom().nextInt(9) - 4, hitAt.getY() + 6, hitAt.getZ() + level.getRandom().nextInt(9) - 4, 0.0F, 0.0F); level.addFreshEntity(e); } });
			EntityType.byString("minecraft:lightning_bolt").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(hitAt.getX() + level.getRandom().nextInt(9) - 4, hitAt.getY() + 6, hitAt.getZ() + level.getRandom().nextInt(9) - 4, 0.0F, 0.0F); level.addFreshEntity(e); } });
			EntityType.byString("minecraft:lightning_bolt").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(hitAt.getX() + level.getRandom().nextInt(9) - 4, hitAt.getY() + 6, hitAt.getZ() + level.getRandom().nextInt(9) - 4, 0.0F, 0.0F); level.addFreshEntity(e); } });
			EntityType.byString("minecraft:lightning_bolt").ifPresent(t -> { var e = t.create(level); if (e != null) { e.moveTo(hitAt.getX() + level.getRandom().nextInt(9) - 4, hitAt.getY() + 6, hitAt.getZ() + level.getRandom().nextInt(9) - 4, 0.0F, 0.0F); level.addFreshEntity(e); } });
		}
		level.playSound(null, hitAt, net.minecraft.sounds.SoundEvents.LIGHTNING_BOLT_THUNDER, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 1.0F);
					break;
				}
				default: {
		var near = level.getEntitiesOfClass(net.minecraft.world.entity.LivingEntity.class, player.getBoundingBox().inflate(this.radiusF()));
		for (var t : near) {
			if (t == player || !(t instanceof net.minecraft.world.entity.monster.Monster)) continue;
			t.hurt(player.damageSources().magic(), this.dmgF());
			t.addEffect(new net.minecraft.world.effect.MobEffectInstance(net.minecraft.world.effect.MobEffects.MOVEMENT_SLOWDOWN, 200, 1));
		}
		level.playSound(null, player.blockPosition(), net.minecraft.sounds.SoundEvents.LIGHTNING_BOLT_THUNDER, net.minecraft.sounds.SoundSource.PLAYERS, 1.0F, 0.8F);
					break;
				}
			}
			player.getCooldowns().addCooldown(this, this.cooldownTicks);
			player.sendSystemMessage(net.minecraft.network.chat.Component.literal("القدرة استُعملت — تبريد " + (this.cooldownTicks / 20) + " ثانية"));
			return InteractionResultHolder.consume(stack);
		}
		private static ItemStack stack0() { return ItemStack.EMPTY; }
	}

	public Gutyu() {
		IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();
		BLOCKS.register(modBus);
		ITEMS.register(modBus);
		modBus.addListener(this::addCreative);
	}

	private void addCreative(BuildCreativeModeTabContentsEvent event) {
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_2.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_2.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_3.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_4.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_5.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_6.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_7.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_8.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_9.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_10.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_11.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_12.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_2.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_3.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_4.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_5.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_6.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_7.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_8.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_9.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_10.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_11.get()); }
		if (event.getTabKey() == CreativeModeTabs.COMBAT) { event.accept(OBJECT_OBJECT_12.get()); }
	}
}
