package com.hearl95.appliedeverything.client.ponder;

import com.simibubi.create.foundation.ponder.CreateSceneBuilder;

import net.createmod.ponder.api.scene.SceneBuilder;
import net.createmod.ponder.api.scene.SceneBuildingUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public final class ModPonderScenes {

    private ModPonderScenes() {
    }

    // Schematic: assets/applied_everything/ponder/creative_nugget_generator.nbt
    // Layout: 5x5 base plate, generator at (2,1,2), pipes at (0..1,1,2), creative motor at (2,2,2).
    public static void creativeNuggetGenerator(SceneBuilder builder, SceneBuildingUtil util) {
        CreateSceneBuilder scene = new CreateSceneBuilder(builder);

        // Every text below needs a matching lang key: applied_everything.ponder.creative_nugget_generator.text_N
        scene.title("creative_nugget_generator", "Making Creative Nuggets");
        scene.configureBasePlate(0, 0, 5);
        scene.showBasePlate();
        scene.idle(10);

        BlockPos generator = util.grid().at(2, 1, 2);

        // 1. The generator
        scene.world().showSection(util.select().position(generator), Direction.DOWN);
        scene.idle(15);
        scene.overlay().showText(70)
                .text("The Creative Nugget Generator turns lava into Creative Nuggets")
                .pointAt(util.vector().topOf(generator))
                .placeNearTarget();
        scene.idle(80);

        // 2. Lava input from the side
        scene.world().showSection(util.select().fromTo(0, 1, 2, 1, 1, 2), Direction.EAST);
        scene.idle(15);
        scene.overlay().showText(70)
                .text("Pipe lava into any of its four sides")
                .pointAt(util.vector().blockSurface(generator, Direction.WEST))
                .placeNearTarget();
        scene.idle(80);

        // 3. Rotational power through the shaft
        scene.world().showSection(util.select().position(2, 2, 2), Direction.DOWN);
        scene.idle(10);
        scene.world().setKineticSpeed(util.select().fromTo(2, 1, 2, 2, 2, 2), 32);
        scene.overlay().showText(70)
                .text("It needs rotational power through its shaft to run")
                .pointAt(util.vector().topOf(generator))
                .placeNearTarget();
        scene.idle(80);

        // 4. Production rate
        scene.overlay().showText(90)
                .text("Every 1000mB of lava becomes one Creative Nugget after 60 seconds")
                .pointAt(util.vector().centerOf(generator))
                .placeNearTarget();
        scene.idle(100);

        // 5. Output
        scene.overlay().showText(70)
                .text("Pull the nuggets out with a funnel, chute or hopper")
                .pointAt(util.vector().blockSurface(generator, Direction.SOUTH))
                .placeNearTarget();
        scene.idle(80);

        scene.markAsFinished();
    }
}
