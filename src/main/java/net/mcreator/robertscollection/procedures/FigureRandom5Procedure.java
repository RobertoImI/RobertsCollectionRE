package net.mcreator.robertscollection.procedures;

import net.minecraft.world.level.block.state.properties.Property;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.BlockPos;

import net.mcreator.robertscollection.network.RobertsCollectionModVariables;
import net.mcreator.robertscollection.init.RobertsCollectionModBlocks;

import java.util.Map;

public class FigureRandom5Procedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		RobertsCollectionModVariables.MapVariables.get(world).one = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).two = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).three = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).four = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).five = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).six = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).seven = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).eight = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).nine = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).ten = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).eleven = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).twelve = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).thirteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).fourteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).fifteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).sixteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).seventeen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).eighteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).nineteen = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).twenty = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		RobertsCollectionModVariables.MapVariables.get(world).one = Math.random();
		RobertsCollectionModVariables.MapVariables.get(world).syncData(world);
		if (RobertsCollectionModVariables.MapVariables.get(world).one < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.FRIEREN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).two < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.FERN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).three < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.STARK.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).four < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.HIMMEL.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).five < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.SEONG_GI_HUN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).six < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.KANG_SAE_BYEOK.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).seven < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.FRONT_MAN.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).eight < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.SQUARE_GUARD.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).nine < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.TRIANGLE_GUARD.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).ten < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.CIRCLE_GUARD.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).eleven < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.CHARLIE_MORNINGSTAR.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).twelve < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.VAGGIE.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).thirteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.ANGEL_DUST.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).fourteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.ALASTOR.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).fifteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.VOX.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).sixteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.TANJIRO_KAMADO.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).seventeen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.NEZUKO_KAMADO.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).eighteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.INOSUKE_HASHIBIRA.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).nineteen < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.ZENITSU_AGATSUMA.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		} else if (RobertsCollectionModVariables.MapVariables.get(world).twenty < 0.1) {
			{
				BlockPos _bp = BlockPos.containing(x, y, z);
				BlockState _bs = RobertsCollectionModBlocks.MUZAN_KIBUTSUJI.get().defaultBlockState();
				BlockState _bso = world.getBlockState(_bp);
				for (Map.Entry<Property<?>, Comparable<?>> entry : _bso.getValues().entrySet()) {
					Property _property = _bs.getBlock().getStateDefinition().getProperty(entry.getKey().getName());
					if (_property != null && _bs.getValue(_property) != null)
						try {
							_bs = _bs.setValue(_property, (Comparable) entry.getValue());
						} catch (Exception e) {
						}
				}
				world.setBlock(_bp, _bs, 3);
			}
		}
		if (entity instanceof Player _player)
			_player.closeContainer();
		if (world instanceof ServerLevel _level)
			_level.sendParticles(ParticleTypes.FIREWORK, x, y, z, 6, 0.1, 0.1, 0.1, 0.2);
	}
}