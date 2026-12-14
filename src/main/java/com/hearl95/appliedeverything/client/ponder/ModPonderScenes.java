package com.hearl95.appliedeverything.client.ponder;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;

import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public final class ModPonderScenes {

    private ModPonderScenes() {
    }

    public static void creativeNuggetGenerator(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        scene.title("creative_nugget_generator", "Making Creative Nuggets");
        scene.configureBasePlate(0, 0, 5);
        scene.showBasePlate();
        scene.idle(10);

        BlockPos generator = util.grid().at(2, 1, 2);

        scene.world().showSection(util.select().position(generator), Direction.DOWN);
        scene.idle(15);
        scene.overlay().showText(70)
                .text("The Creative Nugget Generator turns lava into Creative Nuggets")
                .pointAt(util.vector().topOf(generator))
                .placeNearTarget();
        scene.idle(80);

        scene.world().showSection(util.select().fromTo(0, 1, 2, 1, 1, 2), Direction.EAST);
        scene.idle(15);
        scene.overlay().showText(70)
                .text("Pipe lava into any of its four sides")
                .pointAt(util.vector().blockSurface(generator, Direction.WEST))
                .placeNearTarget();
        scene.idle(80);

        scene.world().showSection(util.select().position(2, 2, 2), Direction.DOWN);
        scene.idle(10);
        scene.world().setKineticSpeed(util.select().fromTo(2, 1, 2, 2, 2, 2), 32);
        scene.overlay().showText(70)
                .text("It needs rotational power through its shaft to run")
                .pointAt(util.vector().topOf(generator))
                .placeNearTarget();
        scene.idle(80);

        scene.overlay().showText(90)
                .text("Every 1000mB of lava becomes one Creative Nugget after 60 seconds")
                .pointAt(util.vector().centerOf(generator))
                .placeNearTarget();
        scene.idle(100);

        scene.overlay().showText(70)
                .text("Pull the nuggets out with a funnel, chute or hopper")
                .pointAt(util.vector().blockSurface(generator, Direction.SOUTH))
                .placeNearTarget();
        scene.idle(80);

        scene.markAsFinished();
    }
}
