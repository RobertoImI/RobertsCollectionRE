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

public class FigureRandomProcedure {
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
				BlockState _bs = RobertsCollectionModBlocks.CRASH_BANDICOOT.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.VAULT_BOY.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.KRATOS.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.LARA_CROFT.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.LINK.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.MASTER_CHIEF.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.PAC_MAN.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.PONG.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.SONIC_THE_HEDGEHOG.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.SUPER_MARIO_BROS.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.ALOY.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.CHUN_LI.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.RYU.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.CLOUD_STRIFE.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.AERITH_GAINSBOROUGH.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.ELLIE_WILLIAMS.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.JOEL_MILLER.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.LEON_SCOTT_KENNEDY.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.EZIO_AUDITORE.get().defaultBlockState();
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
				BlockState _bs = RobertsCollectionModBlocks.TIFA_LOCKHART.get().defaultBlockState();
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