package dev.lunarmodules.modules.markers;
import java.util.*;

/** Source-derived C_03235..C_03266 mapping closure. Native registry/NBT only at Registry/Item. */
public final class MarkerMappings {
 public interface ItemDefinition { boolean bridge$isItemSign(); boolean bridge$isItemSkull(); }
 public interface Tag {
  boolean bridge$contains(String key,int type); Tag bridge$getCompoundTag(String key); String bridge$getString(String key);
  void bridge$putString(String key,String value); void bridge$putCompound(String key,Tag value);
 }
 public interface Item {
  String bridge$getItemRegistryName(); ItemDefinition bridge$getItem(); boolean bridge$isEmpty();
  int bridge$getItemDamage(); void bridge$setItemDamage(int value);
  Optional<String> bridge$getBannerColor(); void bridge$setBannerColor(String value);
  Tag bridge$getTagCompound(); void bridge$setTagCompound(Tag tag);
 }
 public interface Entity {
  String bridge$getEntityString(); boolean bridge$isBoat(); Optional<String> bridge$getBoatType();
  /** Exact legacy-section serialization is supplied by the component bridge. */
  String bridge$getCustomName();
 }
 public interface Registry { Item item(String name);Tag tag();int entityId(String name);void mappingError(Throwable error,String context); }
 private final int version;
 private final Registry registry;
 private final C_03263 items;
 private final C_03237 entities;
 public MarkerMappings(int version,Registry registry){this.version=version;this.registry=Objects.requireNonNull(registry);items=new C_03263();entities=new C_03237();}
 public Optional<C_03265> itemKey(Item item){return items.m_17062(item);}
 public Optional<Item> item(C_03265 key,int sourceVersion){return items.m_17061(key,sourceVersion);}
 public Optional<C_03265> entityKey(Entity entity){return entities.m_17062(entity);}
 public Optional<C_03237.C_03238> entity(C_03265 key,int sourceVersion){return entities.m_17061(key,sourceVersion);}
 public Optional<Item> registryItem(String name){return items.m_17057(name);}
 public record C_03235(String value) {
  public static final C_03235 f_09415=new C_03235(null);
  public String m_17028(String fallback){return isEmpty()?fallback:value;}
  public boolean isEmpty(){return this==f_09415||value==null;}
  public static C_03235 m_17029(){return f_09415;}
  public static C_03235 m_17030(String value){return new C_03235(value);}
 }
 public record C_03265(String value,C_03235 state) {}
 private static final class BiMap<K,V> extends HashMap<K,V> {
  BiMap<V,K> inverse(){BiMap<V,K> result=new BiMap<>();for(var e:entrySet())result.put(e.getValue(),e.getKey());return result;}
  @Override public V put(K key,V value){if(containsValue(value)&&!Objects.equals(get(key),value))throw new IllegalArgumentException("Duplicate bimap value");return super.put(key,value);}
  static final class Builder<K,V> {private final BiMap<K,V> map=new BiMap<>(); Builder<K,V> put(K k,V v){map.put(k,v);return this;} BiMap<K,V> build(){return map;} }
 }
// Captured source: C_03236.java


public interface C_03236<S, T> extends C_03266<C_03265, S, T> {
   default boolean m_17031(C_03265 var1) {
      return this.m_17034().equals(var1.value());
   }

   @Override
   default Optional<C_03265> m_17032(S var1) {
      return Optional.of(new C_03265(this.m_17034(), this.m_17036((S)var1)));
   }

   default Optional<T> m_17033(C_03265 var1) {
      return this.m_17037(var1.state());
   }

   String m_17034();

   @Override
   boolean m_17035(S var1);

   C_03235 m_17036(S var1);

   Optional<T> m_17037(C_03235 var1);
}

// Captured source: C_03237.java


public class C_03237 extends C_03264<C_03237.C_03238, Entity> {
   @Override
   protected void initMappings() {
      this.m_17059("ThrownEnderpearl", "minecraft:ender_pearl");
      this.m_17059("LavaSlime", "minecraft:magma_cube");
      this.m_17059("ThrownPotion", "minecraft:potion");
      this.m_17059("Item", "minecraft:item");
      this.m_17059("AreaEffectCloud", "minecraft:area_effect_cloud");
      this.m_17059("ElderGuardian", "minecraft:elder_guardian");
      this.m_17059("WitherSkeleton", "minecraft:wither_skeleton");
      this.m_17059("Stray", "minecraft:stray");
      this.m_17059("LeashKnot", "minecraft:leash_knot");
      this.m_17059("Painting", "minecraft:painting");
      this.m_17059("Arrow", "minecraft:arrow");
      this.m_17059("Snowball", "minecraft:snowball");
      this.m_17059("Fireball", "minecraft:fireball");
      this.m_17059("SmallFireball", "minecraft:small_fireball");
      this.m_17059("ItemFrame", "minecraft:item_frame");
      this.m_17059("WitherSkull", "minecraft:wither_skull");
      this.m_17059("Husk", "minecraft:husk");
      this.m_17059("SpectralArrow", "minecraft:spectral_arrow");
      this.m_17059("ShulkerBullet", "minecraft:shulker_bullet");
      this.m_17059("DragonFireball", "minecraft:dragon_fireball");
      this.m_17059("ZombieVillager", "minecraft:zombie_villager");
      this.m_17059("SkeletonHorse", "minecraft:skeleton_horse");
      this.m_17059("ZombieHorse", "minecraft:zombie_horse");
      this.m_17059("ArmorStand", "minecraft:armor_stand");
      this.m_17059("Donkey", "minecraft:donkey");
      this.m_17059("Mule", "minecraft:mule");
      this.m_17059("Vex", "minecraft:vex");
      this.m_17059("Creeper", "minecraft:creeper");
      this.m_17059("Skeleton", "minecraft:skeleton");
      this.m_17059("Spider", "minecraft:spider");
      this.m_17059("Giant", "minecraft:giant");
      this.m_17059("Zombie", "minecraft:zombie");
      this.m_17059("Slime", "minecraft:slime");
      this.m_17059("Ghast", "minecraft:ghast");
      this.m_17059("Enderman", "minecraft:enderman");
      this.m_17059("CaveSpider", "minecraft:cave_spider");
      this.m_17059("Silverfish", "minecraft:silverfish");
      this.m_17059("Blaze", "minecraft:blaze");
      this.m_17059("EnderDragon", "minecraft:ender_dragon");
      this.m_17059("Bat", "minecraft:bat");
      this.m_17059("Witch", "minecraft:witch");
      this.m_17059("Endermite", "minecraft:endermite");
      this.m_17059("Guardian", "minecraft:guardian");
      this.m_17059("Shulker", "minecraft:shulker");
      this.m_17059("Pig", "minecraft:pig");
      this.m_17059("Sheep", "minecraft:sheep");
      this.m_17059("MushroomCow", "minecraft:mooshroom");
      this.m_17059("Cow", "minecraft:cow");
      this.m_17059("Chicken", "minecraft:chicken");
      this.m_17059("Squid", "minecraft:squid");
      this.m_17059("Wolf", "minecraft:wolf");
      this.m_17059("Horse", "minecraft:horse");
      this.m_17059("Rabbit", "minecraft:rabbit");
      this.m_17059("PolarBear", "minecraft:polar_bear");
      this.m_17059("Llama", "minecraft:llama");
      this.m_17059("LlamaSpit", "minecraft:llama_spit");
      this.m_17059("Parrot", "minecraft:parrot");
      this.m_17059("Villager", "minecraft:villager");
      this.m_17059("PigZombie", "minecraft:zombified_piglin");
      this.m_17059("MinecartSpawner", "minecraft:spawner_minecart");
      this.m_17059("FireworksRocketEntity", "minecraft:firework_rocket");
      this.m_17059("ThrownExpBottle", "minecraft:experience_bottle");
      this.m_17059("VillagerGolem", "minecraft:iron_golem");
      this.m_17059("MinecartHopper", "minecraft:hopper_minecart");
      this.m_17059("XPOrb", "minecraft:experience_orb");
      this.m_17059("FallingSand", "minecraft:falling_block");
      this.m_17059("MinecartChest", "minecraft:chest_minecart");
      this.m_17059("WitherBoss", "minecraft:wither");
      this.m_17059("SnowMan", "minecraft:snow_golem");
      this.m_17059("EyeOfEnderSignal", "minecraft:eye_of_ender");
      this.m_17059("MinecartRideable", "minecraft:minecart");
      this.m_17059("EnderCrystal", "minecraft:end_crystal");
      this.m_17059("MinecartFurnace", "minecraft:furnace_minecart");
      this.m_17059("EvocationFangs", "minecraft:evoker_fangs");
      this.m_17059("MinecartCommandBlock", "minecraft:command_block_minecart");
      this.m_17059("PrimedTnt", "minecraft:tnt");
      this.m_17059("MinecartTNT", "minecraft:tnt_minecart");
      this.m_17059("ThrownEgg", "minecraft:egg");
      this.m_17059("Ozelot", "minecraft:ocelot");
      this.m_17059("EvocationIllager", "minecraft:evoker");
      this.m_17059("VindicationIllager", "minecraft:vindicator");
      this.m_17059("IllusionIllager", "minecraft:illusioner");
      this.m_17060(new C_03239());
      this.m_17060(new C_03240());
   }

   public boolean m_17035(Entity var1) {
      return version > 5 ? var1.bridge$getEntityString().startsWith("minecraft:") : true;
   }

   public boolean m_17031(C_03265 var1) {
      return var1.value().startsWith("minecraft:");
   }

   public Optional<C_03265> m_17032(Entity var1) {
      String var2 = var1.bridge$getEntityString();
      return var2 != null && !var2.trim().isEmpty() ? Optional.of(new C_03265(var2, m_17038(var1))) : Optional.empty();
   }

   public Optional<C_03237.C_03238> m_17033(C_03265 var1) {
      return C_03237.C_03238.m_17039(var1);
   }

   public C_03235 m_17038(Entity var0) {
      C_03235 var1 = C_03235.m_17029();
      String var2 = var0.bridge$getCustomName();
      if (var2 != null) {
         var1 = C_03235.m_17030(var2);
      }

      return var1;
   }

   public record C_03238(String typeString, String customDisplayName) {
      public static Optional<C_03237.C_03238> m_17039(C_03265 var0) {
         String var1 = var0.value();
         String var2 = null;
         if (!var0.state().isEmpty()) {
            var2 = var0.state().value();
         }

         return Optional.of(new C_03237.C_03238(var1, var2));
      }
   }
}

// Captured source: C_03239.java


public class C_03239 implements C_03236<Entity, C_03237.C_03238> {
   @Override
   public String m_17034() {
      return "boat";
   }

   public boolean m_17035(Entity var1) {
      return var1.bridge$isBoat();
   }

   public C_03235 m_17036(Entity var1) {
      return var1.bridge$isBoat() && version >= 5 ? C_03235.m_17030(var1.bridge$getBoatType().orElse(null)) : C_03235.m_17029();
   }

   @Override
   public Optional<C_03237.C_03238> m_17037(C_03235 var1) {
      if (version > 23) {
         String var2 = var1.m_17028("oak");
         String var3 = "minecraft:%s_boat".formatted(var2);
         return C_03237.C_03238.m_17039(new C_03265(var3, C_03235.m_17029()));
      } else {
         return version > 5
            ? C_03237.C_03238.m_17039(new C_03265("minecraft:boat", C_03235.m_17029()))
            : C_03237.C_03238.m_17039(new C_03265("Boat", C_03235.m_17029()));
      }
   }
}

// Captured source: C_03240.java


public class C_03240 implements C_03236<Entity, C_03237.C_03238> {
   @Override
   public String m_17034() {
      return "horse";
   }

   public boolean m_17035(Entity var1) {
      String var2 = var1.bridge$getEntityString();
      return "minecraft:horse".equals(var2) || "Horse".equals(var2) || "EntityHorse".equals(var2);
   }

   public C_03235 m_17036(Entity var1) {
      return entities.m_17038(var1);
   }

   @Override
   public Optional<C_03237.C_03238> m_17037(C_03235 var1) {
      String var2 = version > 5 ? "minecraft:horse" : (version == 5 ? "Horse" : "EntityHorse");
      return C_03237.C_03238.m_17039(new C_03265(var2, var1));
   }
}

// Captured source: C_03241.java


public class C_03241 extends C_03252 {
   public static final BiMap<String, Integer> f_09422 = new BiMap.Builder<String, Integer>()
      .put("oak", 0)
      .put("spruce", 1)
      .put("birch", 2)
      .put("jungle", 3)
      .put("acacia", 4)
      .put("dark_oak", 5)
      .build();
   private final String f_09423;

   @Override
   protected String m_17042(int var1, Item var2) {
      return f_09422.inverse().getOrDefault(var1, "oak");
   }

   @Override
   protected int m_17043(String var1) {
      return f_09422.getOrDefault(var1, 0);
   }

   @Override
   protected String m_17044() {
      return "oak";
   }

   @Override
   public String m_17034() {
      return this.f_09423;
   }

   public C_03241(String var1) {
      this.f_09423 = var1;
   }
}

// Captured source: C_03242.java


public class C_03242 implements C_03236<Item, Item> {
   private final String f_09424;

   @Override
   public String m_17034() {
      return this.f_09424;
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_" + this.m_17034()) || var2.equals("minecraft:" + this.m_17034());
   }

   public C_03235 m_17036(Item var1) {
      if (version == 0) {
         return C_03235.m_17029();
      }

      Optional var2 = items.m_17054(var1);
      return var2.isPresent() && ((String)var2.get()).contains("_") ? C_03235.m_17030((String)var2.orElse(null)) : C_03235.m_17029();
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         Optional var3 = items.m_17057("minecraft:" + var1.m_17028("oak_" + this.m_17034()));
         return var3.isPresent() ? var3 : items.m_17057("minecraft:oak_" + this.m_17034());
      }

      if (version == 0) {
         return items.m_17057("minecraft:" + this.m_17034());
      }

      Optional var2 = items.m_17057("minecraft:" + var1.m_17028(this.m_17034()));
      return var2.isPresent() ? var2 : items.m_17057("minecraft:" + this.m_17034());
   }

   public C_03242(String var1) {
      this.f_09424 = var1;
   }
}

// Captured source: C_03243.java


public class C_03243 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "banners";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return "minecraft:banner".equals(var2)
         || "minecraft:wall_banner".equals(var2)
         || "minecraft:standing_banner".equals(var2)
         || var2.endsWith("_banner")
         || var2.endsWith("_wall_banner")
         || var2.endsWith("_standing_banner");
   }

   public C_03235 m_17036(Item var1) {
      return C_03235.m_17030(var1.bridge$getBannerColor().orElse(null));
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         Optional var3 = items.m_17057("minecraft:%s_banner".formatted(var1.value()));
         return var3.isPresent() ? var3 : items.m_17057("minecraft:white_banner");
      } else if (version > 0) {
         Item var2 = items.m_17058("minecraft:banner");
         var2.bridge$setBannerColor(var1.value());
         return items.m_17056(var2);
      } else {
         return Optional.empty();
      }
   }
}

// Captured source: C_03244.java


public class C_03244 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "signs";
   }

   public boolean m_17035(Item var1) {
      return var1.bridge$getItem().bridge$isItemSign();
   }

   public C_03235 m_17036(Item var1) {
      return version > 5 ? items.m_17054(var1).map(var0 -> {
         if (var0.contains("_hanging_sign")) {
            var0 = var0.replace("_hanging_sign", "");
            return C_03235.m_17030(var0 + ":hanging");
         } else {
            var0 = var0.replace("_standing_sign", "");
            var0 = var0.replace("_wall_sign", "");
            var0 = var0.replace("_sign", "");
            return C_03235.m_17030(var0);
         }
      }).orElse(C_03235.m_17029()) : C_03235.m_17029();
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = var1.m_17028("oak");
      boolean var3 = false;
      if (var2.endsWith(":hanging")) {
         var2 = var2.replace(":hanging", "");
         var3 = true;
      }

      if (version <= 5) {
         return items.m_17057("minecraft:sign");
      }

      String var4 = var2;
      if (var3 && version >= 15) {
         var4 = var4 + "_hanging_sign";
      } else {
         var4 = var4 + "_sign";
      }

      Optional var5 = items.m_17057("minecraft:" + var4);
      return var5.isPresent() ? var5 : items.m_17057("minecraft:oak_sign");
   }
}

// Captured source: C_03245.java


public class C_03245 extends C_03257 {
   public C_03245() {
      super("stone_bricks", "mossy_stone_bricks", "cracked_stone_bricks", "chiseled_stone_bricks");
   }

   @Override
   protected String m_17046() {
      return version > 5 ? "stone_bricks" : "stonebrick";
   }
}

// Captured source: C_03246.java


public class C_03246 implements C_03236<Item, Item> {
   private static final BiMap<Integer, String> f_09426 = new BiMap.Builder<Integer, String>()
      .put(1, "item")
      .put(2, "experience_orb")
      .put(3, "area_effect_cloud")
      .put(4, "elder_guardian")
      .put(5, "wither_skeleton")
      .put(6, "stray")
      .put(7, "egg")
      .put(8, "leash_knot")
      .put(9, "painting")
      .put(10, "arrow")
      .put(11, "snowball")
      .put(12, "fireball")
      .put(13, "small_fireball")
      .put(14, "ender_pearl")
      .put(15, "eye_of_ender")
      .put(16, "potion")
      .put(17, "experience_bottle")
      .put(18, "item_frame")
      .put(19, "wither_skull")
      .put(20, "tnt")
      .put(21, "falling_block")
      .put(22, "firework_rocket")
      .put(23, "husk")
      .put(24, "spectral_arrow")
      .put(25, "shulker_bullet")
      .put(26, "dragon_fireball")
      .put(27, "zombie_villager")
      .put(28, "skeleton_horse")
      .put(29, "zombie_horse")
      .put(30, "armor_stand")
      .put(31, "donkey")
      .put(32, "mule")
      .put(33, "evoker_fangs")
      .put(34, "evoker")
      .put(35, "vex")
      .put(36, "vindicator")
      .put(37, "illusioner")
      .put(40, "command_block_minecart")
      .put(41, "null")
      .put(42, "minecart")
      .put(43, "chest_minecart")
      .put(44, "furnace_minecart")
      .put(45, "tnt_minecart")
      .put(46, "hopper_minecart")
      .put(47, "spawner_minecart")
      .put(50, "creeper")
      .put(51, "skeleton")
      .put(52, "spider")
      .put(53, "giant")
      .put(54, "zombie")
      .put(55, "slime")
      .put(56, "ghast")
      .put(57, "zombified_piglin")
      .put(58, "enderman")
      .put(59, "cave_spider")
      .put(60, "silverfish")
      .put(61, "blaze")
      .put(62, "magma_cube")
      .put(63, "ender_dragon")
      .put(64, "wither")
      .put(65, "bat")
      .put(66, "witch")
      .put(67, "endermite")
      .put(68, "guardian")
      .put(69, "shulker")
      .put(90, "pig")
      .put(91, "sheep")
      .put(92, "cow")
      .put(93, "chicken")
      .put(94, "squid")
      .put(95, "wolf")
      .put(96, "mooshroom")
      .put(97, "snow_golem")
      .put(98, "ocelot")
      .put(99, "iron_golem")
      .put(100, "horse")
      .put(101, "rabbit")
      .put(102, "polar_bear")
      .put(103, "llama")
      .put(104, "llama_spit")
      .put(105, "parrot")
      .put(120, "villager")
      .put(200, "end_crystal")
      .build();

   @Override
   public String m_17034() {
      return "spawn_eggs";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return "minecraft:spawn_egg".equals(var2) || "minecraft:monster_egg".equals(var2) || var2.endsWith("_spawn_egg");
   }

   public C_03235 m_17036(Item var1) {
      if (version > 5) {
         return items.m_17054(var1).map(var0 -> C_03235.m_17030(var0.replace("_spawn_egg", ""))).orElse(C_03235.m_17029());
      }

      if (version == 5) {
         Tag var5 = var1.bridge$getTagCompound();
         if (var5 != null && var5.bridge$contains("EntityTag", 10)) {
            var5 = var5.bridge$getCompoundTag("EntityTag");
            String var3 = var5.bridge$getString("id");
            if (var3 != null) {
               int var4 = registry.entityId(var3);
               return C_03235.m_17030(f_09426.get(var4));
            }
         }

         return C_03235.m_17029();
      } else {
         int var2 = var1.bridge$getItemDamage();
         return C_03235.m_17030(f_09426.get(var2));
      }
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (var1.isEmpty()) {
         return items.m_17057("minecraft:spawn_egg");
      }

      if (version > 5) {
         return items.m_17057("minecraft:" + var1.value() + "_spawn_egg");
      }

      Item var2 = items.m_17058("minecraft:spawn_egg");
      if (version == 5) {
         Tag var3 = registry.tag();
         Tag var4 = registry.tag();
         var4.bridge$putString("id", "minecraft:" + var1.value());
         var3.bridge$putCompound("EntityTag", var4);
         var2.bridge$setTagCompound(var3);
      } else {
         Integer var5 = f_09426.inverse().get(var1.value());
         if (var5 != null) {
            var2.bridge$setItemDamage(var5);
         }
      }

      return items.m_17056(var2);
   }
}

// Captured source: C_03247.java


public class C_03247 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "terracota";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return version <= 5 && var2.equals("minecraft:stained_hardened_clay") || !var2.endsWith("_glazed_terracotta") && var2.endsWith("_terracotta");
   }

   public C_03235 m_17036(Item var1) {
      if (version <= 5) {
         String var2 = C_03249.f_09427.inverse().get(15 - var1.bridge$getItemDamage());
         return C_03235.m_17030(var2);
      } else {
         return items.m_17054(var1).map(var0 -> C_03235.m_17030(var0.replace("_terracotta", ""))).orElse(C_03235.m_17029());
      }
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         String var4 = "minecraft:" + (var1.isEmpty() ? "terracotta" : var1.value() + "_terracotta");
         Optional var3 = items.m_17057(var4);
         return var3.isPresent() ? var3 : items.m_17057("minecraft:terracotta");
      }

      Item var2 = items.m_17058("minecraft:stained_hardened_clay");
      if (!var1.isEmpty()) {
         var2.bridge$setItemDamage(15 - C_03249.f_09427.get(var1.value()));
      }

      return items.m_17056(var2);
   }
}

// Captured source: C_03248.java


public class C_03248 extends C_03252 {
   @Override
   public String m_17034() {
      return "log";
   }

   @Override
   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_log") || var2.equals("minecraft:log") || var2.equals("minecraft:log2");
   }

   @Override
   protected String m_17042(int var1, Item var2) {
      int var3 = var2.bridge$getItemDamage();
      if (var2.bridge$getItemRegistryName().endsWith("log2")) {
         var3 += 4;
      }

      return C_03241.f_09422.inverse().getOrDefault(var3, "oak");
   }

   @Override
   protected int m_17043(String var1) {
      return C_03241.f_09422.getOrDefault(var1, 0);
   }

   @Override
   protected String m_17044() {
      return "oak";
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         return super.m_17037(var1);
      }

      int var2 = this.m_17043(var1.value());
      String var3 = "minecraft:log";
      if (var2 > 3) {
         var3 = var3 + "2";
         var2 -= 4;
      }

      Item var4 = items.m_17058(var3);
      var4.bridge$setItemDamage(var2);
      return items.m_17056(var4);
   }
}

// Captured source: C_03249.java


public class C_03249 extends C_03252 {
   public static final BiMap<String, Integer> f_09427 = new BiMap.Builder<String, Integer>()
      .put("white", 15)
      .put("orange", 14)
      .put("magenta", 13)
      .put("light_blue", 12)
      .put("yellow", 11)
      .put("lime", 10)
      .put("pink", 9)
      .put("gray", 8)
      .put("silver", 7)
      .put("cyan", 6)
      .put("purple", 5)
      .put("blue", 4)
      .put("brown", 3)
      .put("green", 2)
      .put("red", 1)
      .put("black", 0)
      .build();
   private final String f_09428;
   private final boolean f_09429;

   public C_03249(String var1, boolean var2) {
      this.f_09428 = var1;
      this.f_09429 = var2;
   }

   public C_03249(String var1) {
      this(var1, true);
   }

   @Override
   protected String m_17042(int var1, Item var2) {
      return f_09427.inverse().getOrDefault(this.f_09429 ? 15 - var1 : var1, "black");
   }

   @Override
   protected int m_17043(String var1) {
      int var2 = f_09427.getOrDefault(var1, 15);
      return this.f_09429 ? 15 - var2 : var2;
   }

   @Override
   protected String m_17044() {
      return "white";
   }

   @Override
   public String m_17034() {
      return this.f_09428;
   }
}

// Captured source: C_03250.java


public class C_03250 implements C_03236<Item, Item> {
   private static final List<String> f_09430 = Arrays.asList("skeleton", "wither_skeleton", "zombie", "player", "creeper", "dragon");

   @Override
   public String m_17034() {
      return "skulls";
   }

   public boolean m_17035(Item var1) {
      return var1.bridge$getItem().bridge$isItemSkull();
   }

   public C_03235 m_17036(Item var1) {
      if (version > 5) {
         return items.m_17054(var1).map(var0 -> {
            if (var0.contains("_wall_")) {
               var0 = var0.replace("_wall_", "");
            }

            if (var0.contains("_skull")) {
               return C_03235.m_17030(var0.replace("_skull", ""));
            } else {
               return var0.contains("_head") ? C_03235.m_17030(var0.replace("_head", "")) : C_03235.m_17029();
            }
         }).orElse(C_03235.m_17029());
      }

      int var2 = var1.bridge$getItemDamage();
      if (var2 >= f_09430.size()) {
         return C_03235.m_17029();
      }

      String var3 = f_09430.get(var2);
      return C_03235.m_17030(var3);
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = var1.m_17028("player");
      if (version > 5) {
         return !"skeleton".equals(var2) && !"wither_skeleton".equals(var2)
            ? items.m_17057("minecraft:" + var2 + "_head")
            : items.m_17057("minecraft:" + var2 + "_skull");
      }

      Item var3 = items.m_17058("minecraft:skull");
      int var4 = f_09430.indexOf(var2);
      if (var4 != -1) {
         var3.bridge$setItemDamage(var4);
      }

      return items.m_17056(var3);
   }
}

// Captured source: C_03251.java


public class C_03251 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "grass";
   }

   public boolean m_17035(Item var1) {
      if (version <= 5) {
         return false;
      }

      String var2 = var1.bridge$getItemRegistryName();
      return "minecraft:short_grass".equals(var2)
         || "minecraft:grass_path".equals(var2)
         || "minecraft:grass".equals(var2)
         || "minecraft:dirt_path".equals(var2);
   }

   public C_03235 m_17036(Item var1) {
      return var1.bridge$getItemRegistryName().endsWith("_path") ? C_03235.m_17030("path") : C_03235.m_17029();
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = var1.m_17028(null);
      if ("path".equals(var2)) {
         var2 = version > 7 ? "minecraft:dirt_path" : "minecraft:grass_path";
      } else {
         var2 = version >= 20 ? "minecraft:short_grass" : "minecraft:grass";
      }

      return items.m_17057(var2);
   }
}

// Captured source: C_03252.java


public abstract class C_03252 implements C_03236<Item, Item> {
   protected abstract String m_17042(int var1, Item var2);

   protected abstract int m_17043(String var1);

   protected abstract String m_17044();

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_" + this.m_17034()) || var2.equals("minecraft:" + this.m_17034());
   }

   public C_03235 m_17036(Item var1) {
      if (version <= 5) {
         int var2 = var1.bridge$getItemDamage();
         return C_03235.m_17030(this.m_17042(var2, var1));
      } else {
         return items.m_17054(var1).map(var1x -> C_03235.m_17030(var1x.replace("_" + this.m_17034(), ""))).orElse(C_03235.m_17029());
      }
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         Optional var4 = items.m_17057("minecraft:" + var1.m_17028(this.m_17044()) + "_" + this.m_17034());
         return var4.isPresent() ? var4 : items.m_17057("minecraft:" + this.m_17044() + "_" + this.m_17034());
      } else {
         int var2 = this.m_17043(var1.value());
         Item var3 = items.m_17058("minecraft:" + this.m_17034());
         var3.bridge$setItemDamage(var2);
         return items.m_17056(var3);
      }
   }
}

// Captured source: C_03253.java


public class C_03253 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "trapdoor";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_trapdoor")
         || var2.equals("minecraft:trapdoor")
         || var2.equals("minecraft:wooden_trapdoor")
         || var2.equals("minecraft:iron_trapdoor");
   }

   public C_03235 m_17036(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.contains("_trapdoor") ? C_03235.m_17030(var2.split(":")[1].replace("_trapdoor", "")) : C_03235.m_17029();
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         Optional var3 = items.m_17057("minecraft:" + var1.m_17028("oak") + "_trapdoor");
         return var3.isPresent() ? var3 : items.m_17057("minecraft:oak_trapdoor");
      } else {
         String var2 = var1.value();
         return "iron".equals(var2) ? items.m_17057("minecraft:iron_trapdoor") : items.m_17057("minecraft:trapdoor");
      }
   }
}

// Captured source: C_03254.java


public class C_03254 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "scute";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_scute") || var2.equals("minecraft:scute");
   }

   public C_03235 m_17036(Item var1) {
      if (version >= 22) {
         String var2 = var1.bridge$getItemRegistryName();
         var2 = var2.split(":")[1];
         return C_03235.m_17030(var2);
      } else {
         return C_03235.m_17029();
      }
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = "minecraft:scute";
      if (version >= 22) {
         var2 = "minecraft:" + var1.m_17028("turtle_scute");
      }

      return items.m_17057(var2);
   }
}

// Captured source: C_03255.java


public class C_03255 implements C_03236<Item, Item> {
   private final String f_09431;

   @Override
   public String m_17034() {
      return this.f_09431;
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.endsWith("_" + this.f_09431);
   }

   public C_03235 m_17036(Item var1) {
      return items.m_17054(var1).map(var1x -> {
         var1x = var1x.replace("_" + this.f_09431, "");
         if ("wooden".equals(var1x)) {
            var1x = "oak";
         }

         return C_03235.m_17030(var1x);
      }).orElse(C_03235.m_17029());
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = var1.m_17028("oak");
      if (version > 5) {
         Optional var4 = items.m_17057("minecraft:" + var2 + "_" + this.f_09431);
         return var4.isPresent() ? var4 : items.m_17057("minecraft:oak_" + this.f_09431);
      }

      if ("oak".equals(var2)) {
         var2 = "wooden";
      }

      Optional var3 = items.m_17057("minecraft:" + var2 + "_" + this.f_09431);
      return var3.isPresent() ? var3 : items.m_17057("minecraft:wooden_" + this.f_09431);
   }

   public C_03255(String var1) {
      this.f_09431 = var1;
   }
}

// Captured source: C_03256.java


public class C_03256 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "powered";
   }

   public boolean m_17035(Item var1) {
      return version > 5
         ? false
         : var1.bridge$getItemRegistryName().endsWith("_comparator") || var1.bridge$getItemRegistryName().endsWith("_repeater");
   }

   public C_03235 m_17036(Item var1) {
      return items.m_17054(var1).map(var0 -> C_03235.m_17030(var0.split("_")[1])).orElse(C_03235.m_17029());
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      return "repeater".equals(var1.value())
         ? items.m_17057("minecraft:repeater")
         : ("comparator".equals(var1.value()) ? items.m_17057("minecraft:comparator") : Optional.empty());
   }
}

// Captured source: C_03257.java


public class C_03257 implements C_03236<Item, Item> {
   private final List<String> f_09425;

   public C_03257(String... var1) {
      this.f_09425 = Arrays.asList(var1);
   }

   @Override
   public String m_17034() {
      return this.f_09425.get(0);
   }

   protected String m_17046() {
      return this.m_17034();
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      if (("minecraft:" + this.m_17046()).equals(var2)) {
         return true;
      }

      for (String var4 : this.f_09425) {
         if (("minecraft:" + var4).equals(var2)) {
            return true;
         }
      }

      return false;
   }

   public C_03235 m_17036(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      if (version > 5) {
         return ("minecraft:" + this.m_17046()).equals(var2) ? C_03235.m_17029() : C_03235.m_17030(var2.split(":")[1]);
      }

      int var3 = var1.bridge$getItemDamage();
      return C_03235.m_17030(this.f_09425.get(var3));
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (var1.isEmpty()) {
         return items.m_17057("minecraft:" + this.m_17046());
      }

      if (version > 5) {
         return items.m_17057("minecraft:" + var1.value());
      }

      Item var2 = items.m_17058("minecraft:" + this.m_17046());
      int var3 = this.f_09425.indexOf(var1.value());
      if (var3 == -1) {
         return Optional.empty();
      }

      var2.bridge$setItemDamage(var3);
      return items.m_17056(var2);
   }

   public List<String> m_17053() {
      return this.f_09425;
   }
}

// Captured source: C_03258.java


public class C_03258 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "boat";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_boat") || var2.equals("minecraft:boat");
   }

   public C_03235 m_17036(Item var1) {
      return version < 5 ? C_03235.m_17029() : items.m_17054(var1).map(C_03235::m_17030).orElse(C_03235.m_17029());
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version >= 5) {
         String var2 = var1.m_17028("oak_boat");
         Optional var3 = items.m_17057("minecraft:" + var2);
         return var3.isPresent() ? var3 : items.m_17057("minecraft:oak_boat");
      } else {
         return items.m_17057("minecraft:boat");
      }
   }
}

// Captured source: C_03259.java


public class C_03259 extends C_03252 {
   @Override
   public String m_17034() {
      return "leaves";
   }

   @Override
   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.startsWith("minecraft:") && var2.endsWith("_leaves") || var2.equals("minecraft:leaves") || var2.equals("minecraft:leaves2");
   }

   @Override
   protected String m_17042(int var1, Item var2) {
      int var3 = var2.bridge$getItemDamage();
      if (var2.bridge$getItemRegistryName().endsWith("leaves2")) {
         var3 += 4;
      }

      return C_03241.f_09422.inverse().getOrDefault(var3, "oak");
   }

   @Override
   protected int m_17043(String var1) {
      return C_03241.f_09422.getOrDefault(var1, 0);
   }

   @Override
   protected String m_17044() {
      return "oak";
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if (version > 5) {
         return super.m_17037(var1);
      }

      int var2 = this.m_17043(var1.value());
      String var3 = "minecraft:leaves";
      if (var2 > 3) {
         var3 = var3 + "2";
         var2 -= 4;
      }

      Item var4 = items.m_17058(var3);
      var4.bridge$setItemDamage(var2);
      return items.m_17056(var4);
   }
}

// Captured source: C_03260.java


public class C_03260 implements C_03236<Item, Item> {
   private final String f_09432;
   private final String f_09433;

   @Override
   public String m_17034() {
      return this.f_09433.split(":")[1];
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return this.f_09433.equals(var2) || this.f_09432.equals(var2);
   }

   public C_03235 m_17036(Item var1) {
      return C_03235.m_17029();
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      return items.m_17057(this.f_09433);
   }

   public C_03260(String var1, String var2) {
      this.f_09432 = var1;
      this.f_09433 = var2;
   }
}

// Captured source: C_03261.java


public class C_03261 implements C_03236<Item, Item> {
   private final C_03257 f_09434 = new C_03257(
      "stone_slab", "sandstone_slab", "wood_old", "cobblestone_slab", "brick_slab", "stone_brick_slab", "nether_brick_slab", "quartz_slab"
   );
   private final C_03241 slab = new C_03241("slab");
   private final C_03241 f_09436 = new C_03241("wooden_slab");
   private final C_03255 f_09437 = new C_03255("slab");

   @Override
   public String m_17034() {
      return "slabs";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return var2.endsWith("_slab") || var2.endsWith("_slab2");
   }

   public C_03235 m_17036(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      if (var2.endsWith("_slab2")) {
         return C_03235.m_17030("red_sandstone_slab");
      }

      Optional var3 = items.m_17054(var1);
      if ((!var3.isPresent() || !C_03241.f_09422.containsKey(((String)var3.get()).replace("_slab", ""))) && !"minecraft:wooden_slab".equals(var2)) {
         return f_09434.m_17036(var1);
      }

      C_03235 var4 = slab.m_17036(var1);
      return var4.isEmpty() ? C_03235.m_17029() : C_03235.m_17030("wood~" + var4.value().replace("_slab", ""));
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      if ("red_sandstone_slab".equals(var1.value())) {
         if (version > 5) {
            return items.m_17057("minecraft:red_sandstone_slab");
         }

         Item var4 = items.m_17058("minecraft:stone_slab2");
         int var3 = f_09434.m_17053().indexOf(var1.value());
         if (var3 != -1) {
            var4.bridge$setItemDamage(var3);
         }

         return items.m_17056(var4);
      } else if (!var1.isEmpty() && var1.value().startsWith("wood~")) {
         C_03235 var2 = C_03235.m_17030(var1.value().replace("wood~", ""));
         return version > 5 ? f_09437.m_17037(var2) : f_09436.m_17037(var2);
      } else {
         return f_09434.m_17037(var1);
      }
   }
}

// Captured source: C_03262.java


public class C_03262 implements C_03236<Item, Item> {
   @Override
   public String m_17034() {
      return "nether_brick";
   }

   public boolean m_17035(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      return "minecraft:nether_bricks".equals(var2)
         || "minecraft:red_nether_bricks".equals(var2)
         || "minecraft:nether_brick".equals(var2)
         || "minecraft:netherbrick".equals(var2)
         || "minecraft:red_nether_brick".equals(var2);
   }

   public C_03235 m_17036(Item var1) {
      String var2 = var1.bridge$getItemRegistryName();
      if (!"minecraft:red_nether_bricks".equals(var2) && !"minecraft:red_nether_brick".equals(var2)) {
         if (!"minecraft:nether_bricks".equals(var2) && (version > 5 || !"minecraft:nether_brick".equals(var2))) {
            return !"minecraft:netherbrick".equals(var2) && (version <= 5 || !"minecraft:nether_brick".equals(var2))
               ? C_03235.m_17029()
               : C_03235.m_17030("item");
         } else {
            return C_03235.m_17030("block");
         }
      } else {
         return C_03235.m_17030("red");
      }
   }

   @Override
   public Optional<Item> m_17037(C_03235 var1) {
      String var2 = switch (var1.m_17028("block")) {
         case "red" -> version > 5 ? "minecraft:red_nether_bricks" : "minecraft:red_nether_brick";
         case "block" -> version > 5 ? "minecraft:nether_bricks" : "minecraft:nether_brick";
         case "item" -> version > 5 ? "minecraft:nether_brick" : "minecraft:netherbrick";
         default -> "";
      };
      return items.m_17057(var2);
   }
}

// Captured source: C_03263.java


public class C_03263 extends C_03264<Item, Item> {
   @Override
   protected void initMappings() {
      this.m_17059("minecraft:end_bricks", "minecraft:end_stone_bricks");
      this.m_17059("minecraft:golden_rail", "minecraft:powered_rail");
      this.m_17059("minecraft:grass", "minecraft:grass_block");
      this.m_17059("minecraft:magma", "minecraft:magma_block");
      this.m_17059("minecraft:brick_block", "minecraft:bricks");
      this.m_17059("minecraft:quartz_ore", "minecraft:nether_quartz_ore");
      this.m_17059("minecraft:melon_block", "minecraft:melon");
      this.m_17059("minecraft:lit_pumpkin", "minecraft:carved_pumpkin");
      this.m_17059("minecraft:mob_spawner", "minecraft:spawner");
      this.m_17059("minecraft:slime", "minecraft:slime_block");
      this.m_17059("minecraft:grass_path", "minecraft:dirt_path");
      this.m_17059("minecraft:snow_layer", "minecraft:snow");
      this.m_17059("minecraft:yellow_flower", "minecraft:dandelion");
      this.m_17059("minecraft:web", "minecraft:cobweb");
      this.m_17059("minecraft:reeds", "minecraft:sugar_cane");
      this.m_17059("minecraft:waterlily", "minecraft:lily_pad");
      this.m_17059("minecraft:noteblock", "minecraft:note_block");
      this.m_17059("minecraft:deadbush", "minecraft:dead_bush");
      this.m_17059("minecraft:portal", "minecraft:nether_portal");
      this.m_17059("minecraft:silver_shulker_box", "minecraft:shulker_box");
      this.m_17059("minecraft:silver_glazed_terracotta", "minecraft:terracotta");
      this.m_17059("minecraft:record_13", "minecraft:music_disc_13");
      this.m_17059("minecraft:record_cat", "minecraft:music_disc_cat");
      this.m_17059("minecraft:record_blocks", "minecraft:music_disc_blocks");
      this.m_17059("minecraft:record_chirp", "minecraft:music_disc_chirp");
      this.m_17059("minecraft:record_far", "minecraft:music_disc_far");
      this.m_17059("minecraft:record_mall", "minecraft:music_disc_mall");
      this.m_17059("minecraft:record_mellohi", "minecraft:music_disc_mellohi");
      this.m_17059("minecraft:record_stal", "minecraft:music_disc_stal");
      this.m_17059("minecraft:record_strad", "minecraft:music_disc_strad");
      this.m_17059("minecraft:record_ward", "minecraft:music_disc_ward");
      this.m_17059("minecraft:record_11", "minecraft:music_disc_11");
      this.m_17059("minecraft:record_wait", "minecraft:music_disc_wait");
      this.m_17059("minecraft:speckled_melon", "minecraft:glistering_melon_slice");
      this.m_17059("minecraft:fish", "minecraft:cod");
      this.m_17059("minecraft:cooked_fish", "minecraft:cooked_cod");
      this.m_17059("minecraft:chorus_fruit_popped", "minecraft:chorus_fruit");
      this.m_17059("minecraft:fireworks", "minecraft:firework_rocket");
      this.m_17059("minecraft:firework_charge", "minecraft:firework_star");
      this.m_17059("minecraft:tallgrass", "minecraft:tall_grass");
      this.m_17059("minecraft:hardened_clay", "minecraft:terracota");
      this.m_17060(new C_03254());
      this.m_17060(new C_03251());
      this.m_17060(new C_03258());
      this.m_17060(new C_03259());
      this.m_17060(new C_03248());
      this.m_17060(new C_03256());
      this.m_17060(new C_03262());
      this.m_17060(new C_03243());
      this.m_17060(new C_03244());
      this.m_17060(new C_03253());
      this.m_17060(new C_03247());
      this.m_17060(new C_03250());
      this.m_17060(new C_03245());
      this.m_17060(new C_03261());
      this.m_17060(new C_03246());
      this.m_17060(new C_03241("planks"));
      this.m_17060(new C_03241("sapling"));
      this.m_17060(new C_03242("fence"));
      this.m_17060(new C_03242("fence_gate"));
      this.m_17060(new C_03255("door"));
      this.m_17060(new C_03255("button"));
      this.m_17060(new C_03255("pressure_plate"));
      this.m_17060(new C_03249("dye", false));
      this.m_17060(new C_03249("carpet"));
      this.m_17060(new C_03249("bed"));
      this.m_17060(new C_03249("wool"));
      this.m_17060(new C_03249("stained_glass"));
      this.m_17060(new C_03249("stained_glass_pane"));
      this.m_17060(new C_03249("concrete"));
      this.m_17060(new C_03249("concrete_powder"));
      this.m_17060(new C_03260("minecraft:daylight_detector_inverted", "minecraft:daylight_detector"));
      this.m_17060(new C_03260("minecraft:unlit_redstone_torch", "minecraft:redstone_torch"));
      this.m_17060(new C_03260("minecraft:piston_extension", "minecraft:piston"));
      this.m_17060(new C_03260("minecraft:lit_furnace", "minecraft:furnace"));
      this.m_17060(new C_03260("minecraft:lit_redstone_ore", "minecraft:redstone_ore"));
      this.m_17060(new C_03260("minecraft:lit_redstone_lamp", "minecraft:redstone_lamp"));
      this.m_17060(new C_03257("stone", "granite", "polished_granite", "diorite", "polished_diorite", "andesite", "polished_andesite"));
      this.m_17060(new C_03257("quartz_block", "chiseled_quartz_block", "quartz_pillar", "quartz_pillar", "quartz_pillar"));
      this.m_17060(new C_03257("sandstone", "chiseled_sandstone", "smooth_sandstone"));
      this.m_17060(new C_03257("red_sandstone", "chiseled_red_sandstone", "smooth_red_sandstone"));
   }

   public boolean m_17035(Item var1) {
      return var1.bridge$getItemRegistryName().startsWith("minecraft:");
   }

   public boolean m_17031(C_03265 var1) {
      return var1.value().startsWith("minecraft:");
   }

   public Optional<C_03265> m_17032(Item var1) {
      return m_17055(var1) ? Optional.of(new C_03265(var1.bridge$getItemRegistryName(), C_03235.m_17029())) : Optional.empty();
   }

   public Optional<Item> m_17033(C_03265 var1) {
      return m_17057(var1.value());
   }

   public Optional<String> m_17054(Item var0) {
      String var1 = var0.bridge$getItemRegistryName();
      return !var1.contains(":") ? Optional.empty() : Optional.of(var1.split(":")[1]);
   }

   public boolean m_17055(Item var0) {
      return var0 != null && var0.bridge$getItem() != null && !var0.bridge$isEmpty();
   }

   public Optional<Item> m_17056(Item var0) {
      return m_17055(var0) ? Optional.of(var0) : Optional.empty();
   }

   public Optional<Item> m_17057(String var0) {
      return m_17056(m_17058(var0));
   }

   public Item m_17058(String var0) {
      return registry.item(var0);
   }
}

// Captured source: C_03264.java


public abstract class C_03264<T, S> implements C_03266<C_03265, S, T> {
   private final BiMap<String, String> f_09418 = new BiMap<>();
   private final List<C_03236<S, T>> f_09419 = new ArrayList<>();

   public C_03264() {
      this.initMappings();
   }

   protected void m_17059(String var1, String var2) {
      this.f_09418.put(var1, var2);
   }

   protected void m_17060(C_03236<S, T> var1) {
      this.f_09419.add(var1);
   }

   protected abstract void initMappings();

   public Optional<T> m_17061(C_03265 var1, int var2) {
      for (C_03236 var4 : this.f_09419) {
         try {
            if (var4.m_17031(var1)) {
               return var4.m_17033(var1);
            }
         } catch (Throwable var6) {
            registry.mappingError(var6, "Error while applying DynamicMapping in adaptFrom");
            return Optional.empty();
         }
      }

      if (!this.m_17031(var1)) {
         return this.m_17033(var1);
      }

      String var7 = var1.value();
      int var8 = version;
      if (var8 > 5 && var2 <= 5) {
         var7 = this.f_09418.getOrDefault(var7, var7);
      } else if (var8 <= 5 && var2 > 5) {
         var7 = this.f_09418.inverse().getOrDefault(var7, var7);
      }

      return this.m_17033(new C_03265(var7, var1.state()));
   }

   public Optional<C_03265> m_17062(S var1) {
      if (this.m_17035((S)var1)) {
         for (C_03236 var3 : this.f_09419) {
            try {
               if (var3.m_17035(var1)) {
                  return var3.m_17032(var1);
               }
            } catch (Throwable var5) {
               registry.mappingError(var5, "Error while applying DynamicMapping in getKeyFor");
               return Optional.empty();
            }
         }
      }

      return this.m_17032((S)var1);
   }

}

// Captured source: C_03266.java


public interface C_03266<K, S, T> {
   boolean m_17035(S var1);

   boolean m_17031(K var1);

   Optional<K> m_17032(S var1);

   Optional<T> m_17033(K var1);
}

}