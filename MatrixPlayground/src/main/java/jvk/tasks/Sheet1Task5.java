package de.unistuttgart.informatik.fius.jvk.tasks;

import de.unistuttgart.informatik.fius.icge.simulation.Position;
import de.unistuttgart.informatik.fius.icge.simulation.Simulation;
import de.unistuttgart.informatik.fius.icge.simulation.tasks.Task;
import de.unistuttgart.informatik.fius.icge.simulation.tools.PlayfieldModifier;
import de.unistuttgart.informatik.fius.jvk.provided.entity.*;
import de.unistuttgart.informatik.fius.jvk.provided.factories.*;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.*;

public class Sheet1Task5 implements Task {

     
    
    @Override
    public void run(Simulation sim) {
        // Implementation here
        PlayfieldModifier pm = new PlayfieldModifier(sim.getPlayfield());
        
        for (int i = 5, j = 0; i <= 9; i++, j+=2) {
            pm.placeEntityAt(new Coin(), new Position(i, j));
            
        }
  
        
        pm.placeEntityAt(new Morpheus(), new Position(3, 3));

        pm.placeMultipleEntitiesAt(new CoinFactory(), 20, new Position(2, 3));
        pm.placeEntityAtEachPosition(new CoinFactory(), 
                new Line(new Position(0,9), new Position(6,9)));
        pm.placeEntityAtEachPosition(new CoinFactory(), 
                new Line(new Position(0,10), new Position(6,10)));
        pm.placeEntityAtEachPosition(new CoinFactory(), 
                new Line(new Position(0,11), new Position(6,11)));
    }

}
