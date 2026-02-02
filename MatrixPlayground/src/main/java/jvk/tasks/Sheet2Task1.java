package de.unistuttgart.informatik.fius.jvk.tasks;

import de.unistuttgart.informatik.fius.icge.simulation.Position;
import de.unistuttgart.informatik.fius.icge.simulation.Simulation;
import de.unistuttgart.informatik.fius.icge.simulation.tasks.Task;
import de.unistuttgart.informatik.fius.icge.simulation.tools.PlayfieldModifier;
import de.unistuttgart.informatik.fius.jvk.provided.entity.*;
import de.unistuttgart.informatik.fius.jvk.provided.factories.*;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.*;

public class Sheet2Task1 implements Task {


    static void turnNtimes(Neo player, int N) {
        for (int i = 0; i < N; i++) {
            player.turnClockWise();
        }
    }
    
    static void walkNtimes(Neo player, int N) {
        for (int i = 0; i < N; i++) {
            player.move();
        }
    }
    
    @Override
    public void run(Simulation sim) {
        // Your Implementation here
        Neo player = new Neo();
        PlayfieldModifier pm = new PlayfieldModifier(sim.getPlayfield());
        pm.placeEntityAt(player, new Position(1,1));
        
 
          
        
        // Tasks
        walkNtimes(player, 2);
        turnNtimes(player, 1);
        player.move();
        turnNtimes(player, 3);
        walkNtimes(player, 4);
        turnNtimes(player, 1);  
        player.move();
        
        
        
        
        
    }

}
