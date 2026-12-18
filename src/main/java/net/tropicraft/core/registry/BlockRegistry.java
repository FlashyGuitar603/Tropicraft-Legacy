package net.tropicraft.core.registry;

import java.util.ArrayList;
import java.util.List;

import com.google.common.collect.Lists;

import it.unimi.dsi.fastutil.ints.Int2ObjectArrayMap;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.block.*;
import net.minecraft.block.material.MapColor;
import net.minecraft.block.material.Material;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.init.Blocks;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraftforge.registries.IForgeRegistry;
import net.tropicraft.Info;
import net.tropicraft.Names;
import net.tropicraft.Tropicraft;
import net.tropicraft.core.common.block.*;
import net.tropicraft.core.common.block.scuba.BlockAirCompressor;
import net.tropicraft.core.common.enums.BlockHardnessValues;
import net.tropicraft.core.common.enums.ITropicraftVariant;
import net.tropicraft.core.common.enums.TropicraftBongos;
import net.tropicraft.core.common.enums.TropicraftBundles;
import net.tropicraft.core.common.enums.TropicraftCorals;
import net.tropicraft.core.common.enums.TropicraftFlowers;
import net.tropicraft.core.common.enums.TropicraftFruitLeaves;
import net.tropicraft.core.common.enums.TropicraftLeaves;
import net.tropicraft.core.common.enums.TropicraftLogs;
import net.tropicraft.core.common.enums.TropicraftOres;
import net.tropicraft.core.common.enums.TropicraftPlanks;
import net.tropicraft.core.common.enums.TropicraftSands;
import net.tropicraft.core.common.enums.TropicraftSaplings;
import net.tropicraft.core.common.enums.TropicraftSlabs;
import net.tropicraft.core.common.itemblock.ItemBlockTropicraft;
import net.tropicraft.core.common.itemblock.ItemTropicraftSlab;
import net.tropicraft.core.registry.ItemRegistry.IBlockItemRegistrar;

import static net.minecraft.block.material.Material.PLANTS;

@Mod.EventBusSubscriber(modid = Info.MODID)
public class BlockRegistry extends TropicraftRegistry {
    
    public static class SimpleItemCreator implements IBlockItemRegistrar {
        private final String name;
        private final boolean useBlock;
        private final Int2ObjectMap<List<String>> oredict = new Int2ObjectArrayMap<>();

        public SimpleItemCreator(String name, boolean useBlock) {
            this.name = name;
            this.useBlock = useBlock;
        }
        
        public SimpleItemCreator withOredict(String name, int... metas) {
            for (int meta : metas) {
                oredict.computeIfAbsent(meta, ArrayList::new).add(name);
            }
            return this;
        }
        
        @Override
        public Item getItem(Block block) {
            return new ItemBlockTropicraft(block);
        }
        
        protected final void registerOres(Item item) {
            oredict.forEach((meta, names) -> names.forEach(name -> OreDictionary.registerOre(name, new ItemStack(item, 1, meta))));
        }
        
        @Override
        public void postRegister(Block block, Item item) {
            if (useBlock) {
                Tropicraft.proxy.registerBlockVariantModel(block.getDefaultState(), item, 0);
            } else {
                Tropicraft.proxy.registerItemVariantModel(item, name, 0, "inventory");
            }
            registerOres(item);
        }
    }
    
    private static class StandardItemCreator extends SimpleItemCreator {
        protected final List<ITropicraftVariant> variants;
        
        public StandardItemCreator(ITropicraftVariant... variants) {
            super(null, false);
            this.variants = Lists.newArrayList(variants);
        }

        @Override
        public Item getItem(Block block) {
            return new ItemBlockTropicraft(block, variants.toArray(new ITropicraftVariant[variants.size()]));
        }

        private void registerVariant(Block block, Item item, String name, int meta) {
            Tropicraft.proxy.registerItemVariantModel(item, name, meta, "inventory");
        }
        
        @Override
        public void postRegister(Block block, Item item) {
            for (int i = 0; i < variants.size(); i++) {
                registerVariant(block, item, variants.get(i).getSimpleName() + "_" + variants.get(i).getTypeName(), i);
            }
            registerOres(item);
        }
    }
    
    private static class MultiBlockItemCreator extends StandardItemCreator {
        
        public MultiBlockItemCreator(ITropicraftVariant... names) {
            super(names);
        }

        @Override
        public void postRegister(Block block, Item item) {
            Tropicraft.proxy.registerBlockVariantModels(block, item);
            registerOres(item);
        }
    }

    public static Block chunk;
	public static Block chunkBricks;
	public static Block chunkBricksCracked;
	public static Block chunkBricksMossy;
	public static Block chunkTiles;
	public static Block chunkTilesCracked;
	public static Block chunkChiseled;
	public static Block zirconiumBlock;

    public static BlockTropicraftEnumVariants<TropicraftOres> ore;
    public static BlockTropicraftEnumVariants<TropicraftOres> oreBlock;

	public static BlockTropicsFlowers flowers;
	public static Block logs;
	public static BlockTropicraftEnumVariants<TropicraftCorals> coral;
	public static Block seaweed;

    // purified sand AND mineral sands. Oh variants, what can't you do?
    public static Block sands;

    /** Thatch and bamboo bundles */
    public static BlockTropicraftEnumVariants<TropicraftBundles> bundles;

    /** Log planks */
    public static BlockTropicraftEnumVariants<TropicraftPlanks> planks;

    /** Bamboo chute (plant) */
    public static BlockBambooShoot bambooShoot;

    /** Stairs */
    public static Block chunkStairs;
	public static Block chunkStairsBricks;
	public static Block chunkStairsTiles;
    public static Block thatchStairs;
    public static Block bambooStairs;
    public static Block palmStairs;
    public static Block mahoganyStairs;
    public static Block thatchStairsFuzzy;

    /** Fluids */
    public static BlockTropicsWater tropicsWater;
    public static BlockTropicsPortal tropicsPortal, tropicsPortalTeleporter;
    public static BlockPortalWall portalWall;

	/** Leaves */
	public static Block leaves;
	public static Block fruitLeaves;

	public static Block bambooChest;
	//public static BlockBambooMug bambooMug;
	
	public static Block saplings;
	
	public static Block coconut;
	
	public static Block pineapple;
	public static Block iris;
	public static BlockCoffeeBush coffeePlant;

	public static BlockCake pineappleCake;
	
	public static Block volcano;
	
	public static Block tikiTorch;
	
	public static Block drinkMixer;
	public static Block sifter;
	public static Block airCompressor;
	public static Block firePit;
	
	public static Block flowerPot;
	public static Block bambooDoor;
	public static Block mahoganyDoor;
	public static Block palmDoor;
	public static Block thatchDoor;

	public static Block bambooTrapdoor;
	public static Block mahoganyTrapdoor;
	public static Block palmTrapdoor;
	public static Block thatchTrapdoor;

	public static Block bambooCraftingTable;
	public static Block chunkFurnace;
	public static Block chunkFurnaceLit;

	public static BlockTropicraftSlab slabs;
	public static BlockTropicraftSlab doubleSlabs;

	public static Block bongo;

	public static Block bambooFence;
	public static Block thatchFence;
	public static Block chunkFence;
	public static Block palmFence;
	public static Block mahoganyFence;

	public static Block chunkWall;
	public static Block chunkWallBricks;
	public static Block chunkWallTiles;

	public static BlockFenceGate bambooFenceGate;
	public static BlockFenceGate thatchFenceGate;
	public static BlockFenceGate chunkFenceGate;
	public static BlockFenceGate palmFenceGate;
	public static BlockFenceGate mahoganyFenceGate;

	public static Block bambooLadder;

	public static Block packedPurifiedSand;

	public static Block donation;

	/**
	 * Register blocks in preInit
	 */
    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        TCFluidRegistry.preInit();
        
        IForgeRegistry<Block> registry = event.getRegistry();
		chunk = registerBlock(registry, new BlockChunkOHead(), Names.BLOCK_CHUNK_O_HEAD);
		chunkBricks = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_BRICKS);
		chunkBricksCracked = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_BRICKS_CRACKED);
		chunkBricksMossy = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_BRICKS_MOSSY);
		chunkTiles = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_TILES);
		chunkTilesCracked = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_TILES_CRACKED);
		chunkChiseled  = registerBlock(registry, new BlockChunkOHead(), Names.CHUNK_CHISELED);

		zirconiumBlock = registerBlock(registry, new BlockZirconiumBlock(), Names.BLOCK_ZIRCONIUM);

		ore = registerBlock(registry, new BlockTropicraftOre(), Names.ORE, new MultiBlockItemCreator(TropicraftOres.VALUES)
		        .withOredict("oreAzurite", TropicraftOres.AZURITE.getMeta())
		        .withOredict("oreEudialyte", TropicraftOres.EUDIALYTE.getMeta())
		        .withOredict("oreZircon", TropicraftOres.ZIRCON.getMeta())
		        .withOredict("oreManganese", TropicraftOres.MANGANESE.getMeta())
				.withOredict("oreShaka", TropicraftOres.SHAKA.getMeta()));
		// FIXME ew
		oreBlock = registerBlock(registry, new BlockTropicraftOreBlock(), Names.ORE_BLOCK, new MultiBlockItemCreator(TropicraftOres.ORES_WITH_BLOCKS) {
		    @Override
		    public Item getItem(Block block) {
	            return new ItemBlockTropicraft(block, variants.toArray(new ITropicraftVariant[variants.size()])) {
		            @Override
		            public String getUnlocalizedName(ItemStack itemstack) {
		                return super.getUnlocalizedName(itemstack).replaceAll(TropicraftOres.AZURITE.getTypeName(), "oreblock");
		            }
		        };
		    }
		});
		flowers = registerBlock(registry, new BlockTropicsFlowers(), Names.FLOWER, new StandardItemCreator(TropicraftFlowers.VALUES)
				.withOredict("flowerBlue", TropicraftFlowers.COMMELINA_DIFFUSA.getMeta())
				.withOredict("flowerGreen", TropicraftFlowers.FERN.getMeta())
				.withOredict("flowerMagenta", TropicraftFlowers.ORCHID.getMeta())
				.withOredict("flowerOrange", TropicraftFlowers.CROCOSMIA.getMeta())
				.withOredict("flowerOrange", TropicraftFlowers.ORANGE_ANTHURIUM.getMeta())
				.withOredict("flowerRed", TropicraftFlowers.BROMELIAD.getMeta())
				.withOredict("flowerRed", TropicraftFlowers.RED_ANTHURIUM.getMeta())
				.withOredict("flowerWhite", TropicraftFlowers.ANEMONE.getMeta())
				.withOredict("flowerYellow", TropicraftFlowers.CANNA.getMeta())
				.withOredict("listAllMushroom", TropicraftFlowers.MAGIC_MUSHROOM.getMeta())

				.withOredict("flower", TropicraftFlowers.COMMELINA_DIFFUSA.getMeta())
				.withOredict("flower", TropicraftFlowers.FERN.getMeta())
				.withOredict("flower", TropicraftFlowers.ORCHID.getMeta())
				.withOredict("flower", TropicraftFlowers.CROCOSMIA.getMeta())
				.withOredict("flower", TropicraftFlowers.ORANGE_ANTHURIUM.getMeta())
				.withOredict("flower", TropicraftFlowers.BROMELIAD.getMeta())
				.withOredict("flower", TropicraftFlowers.RED_ANTHURIUM.getMeta())
				.withOredict("flower", TropicraftFlowers.ANEMONE.getMeta())
				.withOredict("flower", TropicraftFlowers.CANNA.getMeta()));

		logs = registerBlock(registry, new BlockTropicraftLog(), Names.LOG, new MultiBlockItemCreator(TropicraftLogs.values()).withOredict("logWood", OreDictionary.WILDCARD_VALUE));
		coral = registerBlock(registry, new BlockCoral(), "coral", new StandardItemCreator(TropicraftCorals.VALUES));
		bundles = registerBlock(registry, new BlockBundle(Material.WOOD), "bundle", new StandardItemCreator(TropicraftBundles.values())
		        .withOredict("blockThatch", TropicraftBundles.THATCH.getMeta())
		        .withOredict("blockBamboo", TropicraftBundles.BAMBOO.getMeta()));

		seaweed = registerBlockNoItem(registry, new BlockSeaweed(), Names.SEAWEED);

		slabs = new BlockTropicraftSlab(Material.WOOD, false);
		doubleSlabs = new BlockTropicraftSlab(Material.WOOD, true);

		IBlockItemRegistrar slabRegistrar = new MultiBlockItemCreator(TropicraftSlabs.VALUES) {

		    @Override
		    public ItemTropicraftSlab getItem(Block block) {
		        return new ItemTropicraftSlab(block, slabs, doubleSlabs);
		    }
		}.withOredict("slabWood", TropicraftSlabs.PALM.getMeta(), TropicraftSlabs.MAHOGANY.getMeta());

		slabs = registerBlock(registry, slabs, Names.SLAB, slabRegistrar);
		doubleSlabs = registerBlock(registry, doubleSlabs, Names.DOUBLE_SLAB, slabRegistrar);

		planks = registerBlock(registry, new BlockTropicraftPlank(Material.WOOD), Names.PLANK, new MultiBlockItemCreator(TropicraftPlanks.VALUES).withOredict("plankWood", OreDictionary.WILDCARD_VALUE));

		bambooShoot = registerBlock(registry, new BlockBambooShoot(), Names.BAMBOO_SHOOT, new SimpleItemCreator(Names.BAMBOO_SHOOT, false).withOredict("bamboo", 0).withOredict("cropBambooshoot", 0).withOredict("cropBamboo", 0));
		thatchStairs = registerBlock(registry, new BlockTropicraftStairs(bundles.defaultForVariant(TropicraftBundles.THATCH)), Names.BLOCK_THATCH_STAIRS, new SimpleItemCreator(Names.BLOCK_THATCH_STAIRS, true));
		bambooStairs = registerBlock(registry, new BlockTropicraftStairs(bundles.defaultForVariant(TropicraftBundles.BAMBOO)), Names.BLOCK_BAMBOO_STAIRS, new SimpleItemCreator(Names.BLOCK_BAMBOO_STAIRS, true));
		palmStairs = registerBlock(registry, new BlockTropicraftStairs(planks.defaultForVariant(TropicraftPlanks.PALM)).setHardness(2.0F).setResistance(5.0F), Names.BLOCK_PALM_STAIRS, new SimpleItemCreator(Names.BLOCK_PALM_STAIRS, true).withOredict("stairsWood", OreDictionary.WILDCARD_VALUE));
		chunkStairs = registerBlock(registry, new BlockTropicraftStairs(chunk.getDefaultState()), Names.BLOCK_CHUNK_O_HEAD_STAIRS, new SimpleItemCreator(Names.BLOCK_CHUNK_O_HEAD_STAIRS, true));
		chunkStairsBricks = registerBlock(registry, new BlockTropicraftStairs(chunk.getDefaultState()), Names.CHUNK_STAIRS_BRICKS, new SimpleItemCreator(Names.CHUNK_STAIRS_BRICKS, true));
		chunkStairsTiles = registerBlock(registry, new BlockTropicraftStairs(chunk.getDefaultState()), Names.CHUNK_STAIRS_TILES, new SimpleItemCreator(Names.CHUNK_STAIRS_TILES, true));
		mahoganyStairs = registerBlock(registry, new BlockTropicraftStairs(planks.defaultForVariant(TropicraftPlanks.MAHOGANY)).setHardness(2.0F).setResistance(5.0F), Names.BLOCK_MAHOGANY_STAIRS, new SimpleItemCreator(Names.BLOCK_MAHOGANY_STAIRS, true).withOredict("stairsWood", OreDictionary.WILDCARD_VALUE));
		thatchStairsFuzzy = registerBlock(registry, new BlockTropicraftStairsFuzzy(bundles.defaultForVariant(TropicraftBundles.THATCH)).setHardness(0.2F).setResistance(0F), Names.BLOCK_THATCH_STAIRS_FUZZY, new SimpleItemCreator(Names.BLOCK_THATCH_STAIRS_FUZZY, true));

		leaves = registerBlock(registry, new BlockTropicraftLeaves(), Names.LEAVES, new MultiBlockItemCreator(TropicraftLeaves.VALUES).withOredict("treeLeaves", OreDictionary.WILDCARD_VALUE));
		fruitLeaves = registerBlock(registry, new BlockFruitLeaves(), Names.LEAVES_FRUIT, new MultiBlockItemCreator(TropicraftFruitLeaves.VALUES).withOredict("treeLeaves", OreDictionary.WILDCARD_VALUE));

		bambooChest = registerBlock(registry, new BlockBambooChest(), Names.BAMBOO_CHEST,
			new SimpleItemCreator(Names.BAMBOO_CHEST, true).withOredict("chest", OreDictionary.WILDCARD_VALUE));

		//bambooMug = registerBlock(registry, new BlockBambooMug(), Names.BAMBOO_MUG);
		
		saplings = registerBlock(registry, new BlockTropicsSapling(), Names.SAPLING, new StandardItemCreator(TropicraftSaplings.VALUES).withOredict("treeSapling", OreDictionary.WILDCARD_VALUE));
		
		coconut = registerBlock(registry, new BlockCoconut(), Names.COCONUT);

		pineapple = registerBlock(registry, new BlockPineapple(), Names.PINEAPPLE);
		iris = registerBlock(registry, new BlockIris(), Names.IRIS
				//, new SimpleItemCreator("iris", true).withOredict("flower", OreDictionary.WILDCARD_VALUE)
				// Assigning this block to the flower ore dictionary for some reason breaks it's item model
		);

		coffeePlant = registerBlock(registry, new BlockCoffeeBush(), Names.COFFEE_BUSH, (IBlockItemRegistrar) null);

		pineappleCake = registerBlock(registry, new BlockPineappleCake(), Names.PINEAPPLE_CAKE);

		sands = registerBlock(registry, new BlockTropicraftSands(), Names.SAND, new MultiBlockItemCreator(TropicraftSands.VALUES)
				.withOredict("sand", TropicraftSands.PURIFIED.getMeta())
				.withOredict("sand", TropicraftSands.CORAL.getMeta())
				.withOredict("sand", TropicraftSands.FOAMY.getMeta())
				.withOredict("sand", TropicraftSands.VOLCANIC.getMeta())
				.withOredict("sand", TropicraftSands.MINERAL.getMeta()));

		volcano = registerBlock(registry, new BlockVolcano(), Names.VOLCANO, (IBlockItemRegistrar) null);
		
		tikiTorch = registerBlock(registry, new BlockTikiTorch(), Names.TIKI_TORCH);
		
		drinkMixer = registerBlock(registry, new BlockDrinkMixer(), Names.DRINK_MIXER);
		sifter = registerBlock(registry, new BlockSifter(), Names.SIFTER);
		airCompressor = registerBlock(registry, new BlockAirCompressor(), Names.AIR_COMPRESSOR);
		firePit = registerBlock(registry, new BlockFirePit(), Names.FIRE_PIT);

		flowerPot = registerBlockNoItem(registry, new BlockTropicraftFlowerPot(), Names.FLOWER_POT);
		bambooDoor = registerBlockNoItem(registry, new BlockBambooDoor(), Names.BAMBOO_DOOR);
		mahoganyDoor = registerBlockNoItem(registry, new BlockMahoganyDoor(), Names.MAHOGANY_DOOR);
		palmDoor = registerBlockNoItem(registry, new BlockPalmDoor(), Names.PALM_DOOR);
		thatchDoor = registerBlockNoItem(registry, new BlockThatchDoor(), Names.THATCH_DOOR);

		bambooTrapdoor = registerBlockNoItem(registry, new BlockBambooTrapdoor(), Names.BAMBOO_TRAPDOOR);
		mahoganyTrapdoor = registerBlockNoItem(registry, new BlockMahoganyTrapdoor(), Names.MAHOGANY_TRAPDOOR);
		palmTrapdoor = registerBlockNoItem(registry, new BlockPalmTrapdoor(), Names.PALM_TRAPDOOR);
		thatchTrapdoor = registerBlockNoItem(registry, new BlockThatchTrapdoor(), Names.THATCH_TRAPDOOR);

		bambooCraftingTable = registerBlock(registry, new BlockBambooCraftingTable(), Names.BAMBOO_CRAFTING_TABLE,
				new SimpleItemCreator(Names.BAMBOO_CRAFTING_TABLE, true).withOredict("workbench", OreDictionary.WILDCARD_VALUE));

		//chunkFurnace = registerBlock(registry, new BlockChunkFurnace(false), Names.CHUNK_FURNACE,
		//		new SimpleItemCreator(Names.CHUNK_FURNACE, true).withOredict("furnace", OreDictionary.WILDCARD_VALUE));
		//chunkFurnaceLit = registerBlock(registry, new BlockChunkFurnace(false).setLightLevel(0.875F), Names.CHUNK_FURNACE_LIT/*, (IBlockItemRegistrar) null*/);

		bongo = registerBlock(registry, new BlockBongoDrum(), Names.BONGO, new MultiBlockItemCreator(TropicraftBongos.VALUES));

		bambooFenceGate = registerBlock(registry, (BlockTropicraftFenceGate) new BlockTropicraftFenceGate(BlockPlanks.EnumType.BIRCH, SoundType.PLANT).setHardness(0.2F).setResistance(0F), Names.BAMBOO_FENCE_GATE);
		thatchFenceGate = registerBlock(registry, (BlockTropicraftFenceGate) new BlockTropicraftFenceGate(BlockPlanks.EnumType.BIRCH, SoundType.PLANT).setHardness(0.2F).setResistance(0F), Names.THATCH_FENCE_GATE);
		chunkFenceGate = registerBlock(registry, (BlockTropicraftFenceGate) new BlockTropicraftFenceGate(BlockPlanks.EnumType.DARK_OAK, SoundType.STONE).setHardness(2.0F).setResistance(30F), Names.CHUNK_FENCE_GATE);

		palmFenceGate = registerBlock(registry, (BlockTropicraftFenceGate) new BlockTropicraftFenceGate(BlockPlanks.EnumType.SPRUCE, SoundType.WOOD).setHardness(2.0F).setResistance(5.0F), Names.PALM_FENCE_GATE,
		        new SimpleItemCreator(Names.PALM_FENCE_GATE, false).withOredict("fenceGateWood", OreDictionary.WILDCARD_VALUE));
		mahoganyFenceGate = registerBlock(registry, (BlockTropicraftFenceGate) new BlockTropicraftFenceGate(BlockPlanks.EnumType.OAK, SoundType.WOOD).setHardness(2.0F).setResistance(5.0F), Names.MAHOGANY_FENCE_GATE,
		        new SimpleItemCreator(Names.MAHOGANY_FENCE_GATE, false).withOredict("fenceGateWood", OreDictionary.WILDCARD_VALUE));

		bambooFence = registerBlock(registry, new BlockTropicraftFence(bambooFenceGate, Material.WOOD, MapColor.SAND, SoundType.PLANT), Names.BAMBOO_FENCE);
		thatchFence = registerBlock(registry, new BlockTropicraftFence(thatchFenceGate, PLANTS, MapColor.SAND, SoundType.PLANT), Names.THATCH_FENCE);
		chunkFence = registerBlock(registry, new BlockTropicraftFence(chunkFenceGate, Material.ROCK, MapColor.SAND, SoundType.STONE).setHardness(2.0F).setResistance(30F), Names.CHUNK_FENCE);

		palmFence = registerBlock(registry, new BlockTropicraftFence(palmFenceGate, Material.WOOD, MapColor.SAND, SoundType.WOOD).setHardness(2.0F).setResistance(5.0F), Names.PALM_FENCE,
		        new SimpleItemCreator(Names.PALM_FENCE, true).withOredict("fenceWood", OreDictionary.WILDCARD_VALUE));
		mahoganyFence = registerBlock(registry, new BlockTropicraftFence(mahoganyFenceGate, Material.WOOD, MapColor.SAND, SoundType.WOOD).setHardness(2.0F).setResistance(5.0F), Names.MAHOGANY_FENCE,
		        new SimpleItemCreator(Names.MAHOGANY_FENCE, true).withOredict("fenceWood", OreDictionary.WILDCARD_VALUE));

		chunkWall = registerBlock(registry, new BlockTropicraftWall(2.0F), Names.CHUNK_WALL);
		chunkWallBricks = registerBlock(registry, new BlockTropicraftWall(2.0F), Names.CHUNK_WALL_BRICKS);
		chunkWallTiles = registerBlock(registry, new BlockTropicraftWall(2.0F), Names.CHUNK_WALL_TILES);

		bambooLadder = registerBlock(registry, new BlockTropicraftLadder().setHardness(BlockHardnessValues.BAMBOO.hardness).setResistance(BlockHardnessValues.BAMBOO.resistance), Names.BAMBOO_LADDER);
		packedPurifiedSand = registerBlock(registry, new BlockPackedPurifiedSand(), Names.PACKED_PURIFIED_SAND);

		// Water must be after fences to reference them in ctor
        tropicsWater = registerBlockNoItem(registry, new BlockTropicsWater(TCFluidRegistry.tropicsWater, Material.WATER), Names.TROPICS_WATER);
        tropicsPortal = registerBlockNoItem(registry, new BlockTropicsPortal(TCFluidRegistry.tropicsPortal, Material.WATER, false), Names.TROPICS_PORTAL);
        tropicsPortalTeleporter = registerBlockNoItem(registry, new BlockTropicsPortal(TCFluidRegistry.tropicsPortal, Material.WATER, true), Names.TROPICS_PORTAL_TELEPORTER);
        Tropicraft.proxy.registerFluidBlockRendering(BlockRegistry.tropicsWater, Names.TROPICS_WATER);
        Tropicraft.proxy.registerFluidBlockRendering(BlockRegistry.tropicsPortal, Names.TROPICS_PORTAL);
        Tropicraft.proxy.registerFluidBlockRendering(BlockRegistry.tropicsPortalTeleporter, Names.TROPICS_PORTAL_TELEPORTER);
        portalWall = registerBlockNoItem(registry, new BlockPortalWall(), Names.PORTAL_WALL);

        donation = registerBlock(registry, new BlockDonation(), Names.DONATION, new SimpleItemCreator(Names.DONATION, true));
    }

	public static void init() {
	    setFireInfo(leaves, 30, 60);
	    setFireInfo(fruitLeaves, 30, 60);
	    setFireInfo(logs, 5, 5);
	    setFireInfo(mahoganyStairs, 5, 20);
	    setFireInfo(palmStairs, 5, 20);
	    setFireInfo(thatchFence, 30, 60);
	    setFireInfo(thatchStairs, 30, 60);
	    setFireInfo(thatchStairsFuzzy, 30, 60);
	    setFireInfo(thatchFenceGate, 30, 60);
	    setFireInfo(planks, 5, 20);
	    setFireInfo(flowers, 60, 100);
	    setFireInfo(iris, 60, 100);
	    setFireInfo(pineapple, 60, 100);

		setFireInfo(bambooChest, 5, 20);
		//setFireInfo(slabs, 5, 20);// Of course there's no easy way to stop chunk slabs from also burning
		setFireInfo(bambooShoot, 5, 5);
		setFireInfo(saplings, 30, 60);
		setFireInfo(bambooCraftingTable, 5, 20);
		setFireInfo(tikiTorch, 5, 5);
		setFireInfo(bongo, 5, 20);

		setFireInfo(bambooFence, 30, 60);
		setFireInfo(mahoganyFence, 30, 60);
		setFireInfo(palmFence, 30, 60);
		setFireInfo(bambooFenceGate, 30, 60);
		setFireInfo(palmFenceGate, 30, 60);
		setFireInfo(mahoganyFenceGate, 30, 60);
		setFireInfo(bambooLadder, 30, 60);

		setFireInfo(bambooDoor, 5, 20);
		setFireInfo(mahoganyDoor, 5, 20);
		setFireInfo(palmDoor, 5, 20);
		setFireInfo(thatchDoor, 5, 20);
		setFireInfo(bambooTrapdoor, 5, 20);
		setFireInfo(mahoganyTrapdoor, 5, 20);
		setFireInfo(palmTrapdoor, 5, 20);
		setFireInfo(thatchTrapdoor, 5, 20);
	}

	private static final void setFireInfo(Block block, int encouragement, int flammability) {
	    Blocks.FIRE.setFireInfo(block, encouragement, flammability);
	}
	
	public static void clientProxyInit() {
		Tropicraft.proxy.registerColoredBlock(sands);
	}

	public static <T extends Block> T registerBlock(IForgeRegistry<Block> registry, T block, String name, IBlockItemRegistrar item, CreativeTabs tab) {
		block.setUnlocalizedName(getNamePrefixed(name));
		block.setRegistryName(new ResourceLocation(Info.MODID, name));
		registry.register(block);
		block.setCreativeTab(tab);

		if (item != null) {
		    ItemRegistry.addBlockItem(block, item);
		}

		return block;
	}

	/**
	 * Built especially for registering blocks with multiple variants
	 * @param block
	 * @param registryName
	 * @param stateMeta
	 * @param variantName
	 */
	public static void registerBlockVariant(Block block, String registryName, int stateMeta, String variantName) {
		Item item = Item.getItemFromBlock(block);
		Tropicraft.proxy.registerItemVariantModel(item, registryName, stateMeta, variantName);
	}

	public static <T extends Block> T registerBlock(IForgeRegistry<Block> registry, T block, String name) {
		return registerBlock(registry, block, name, new SimpleItemCreator(name, false));
	}

	private static <T extends Block> T registerBlock(IForgeRegistry<Block> registry, T block, String name, IBlockItemRegistrar item) {
	    return registerBlock(registry, block, name, item, CreativeTabRegistry.tropicraftTab);
    }

    public static <T extends Block> T registerBlockNoItem(IForgeRegistry<Block> registry, T block, String name) {
        return registerBlock(registry, block, name, (IBlockItemRegistrar) null);
    }

	public static <T extends Block> T registerBlock(IForgeRegistry<Block> registry, T block, String name, CreativeTabs tab) {
		return registerBlock(registry, block, name, new SimpleItemCreator(name, false), tab);
	}

	public static void registerOreDictWildcard(String oreDictName, Block block) {
		OreDictionary.registerOre(oreDictName, new ItemStack(block, 1, OreDictionary.WILDCARD_VALUE));
	}
}