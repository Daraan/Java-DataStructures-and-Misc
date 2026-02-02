package de.unistuttgart.informatik.fius.jvk.tasks;

import java.util.Iterator;
import java.util.List;
import java.util.Random;

import de.unistuttgart.informatik.fius.icge.simulation.Position;
import de.unistuttgart.informatik.fius.icge.simulation.Simulation;
import de.unistuttgart.informatik.fius.icge.simulation.tasks.Task;
import de.unistuttgart.informatik.fius.icge.simulation.tools.PlayfieldModifier;
import de.unistuttgart.informatik.fius.jvk.provided.entity.*;
import de.unistuttgart.informatik.fius.jvk.provided.factories.*;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.*;

public class Sheet2Task5 implements Task{

    @Override
    public void run(Simulation sim) {
        PlayfieldModifier pm = new PlayfieldModifier(sim.getPlayfield());
        buildEnvironment(pm);

        Neo player = new Neo();
        pm.placeEntityAt(player, new Position(0, 0));

        // Implement (sub)tasks here
        int field = 0;
        while (player.canMove() || player.canCollectCoin()) {
            while (player.canCollectCoin()) {
                player.collectCoin();
            }
            while (player.canMove() && !player.canCollectCoin()) {
                if (player.canDropCoin() && (field % 2)==1){
                    player.dropCoin();
                }
                player.move();
                field += 1;
            }

        }
        // drop rest at wall
        while (player.canDropCoin()) {
            player.dropCoin();
        }
        
        
    }

    private void buildEnvironment(PlayfieldModifier pm){
        // build the outside wall
        pm.placeEntityAtEachPosition(new WallFactory(), new Rectangle(new Position(-1, -2), new Position(10, 2)));

        Random r = new Random();
        pm.placeMultipleEntitiesAt(new CoinFactory(), (int)Math.round(r.nextDouble()*20+45), new Position(1, 0));
        //for (int i=1; i<9; i++) {
        //    pm.placeMultipleEntitiesAt(new CoinFactory(), 3, new Position(i, 0));
        //}
        
        
        for(int i = 0; i < 10; i++){
            if(r.nextDouble() < 0.4)
                pm.placeEntityAt(new Wall(), new Position(i, -1));

            if(r.nextDouble() < 0.4)
                pm.placeEntityAt(new Wall(), new Position(i, 1));
        }
        

    }
}
