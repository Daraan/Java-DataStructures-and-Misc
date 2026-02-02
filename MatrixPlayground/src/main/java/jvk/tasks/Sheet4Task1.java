/*
 * This source file is part of the FIUS JVK 2019 project.
 * For more information see github.com/FIUS/JVK-2019
 *
 * Copyright (c) 2019 the FIUS JVK 2019 project authors.
 * 
 * This software is available under the MIT license.
 * SPDX-License-Identifier:    MIT
 */
package de.unistuttgart.informatik.fius.jvk.tasks;

import de.unistuttgart.informatik.fius.icge.simulation.Position;
import de.unistuttgart.informatik.fius.icge.simulation.Simulation;
import de.unistuttgart.informatik.fius.icge.simulation.tasks.Task;
import de.unistuttgart.informatik.fius.icge.simulation.tools.PlayfieldModifier;
import de.unistuttgart.informatik.fius.jvk.provided.entity.Coin;
import de.unistuttgart.informatik.fius.jvk.provided.entity.Neo;
import de.unistuttgart.informatik.fius.jvk.provided.factories.CoinFactory;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.Face;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.Pixel;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.Rectangle;


/**
 * @author Maximilian Reichel
 */
public class Sheet4Task1 implements Task {
    
    @Override
    public void run(Simulation sim) {
        PlayfieldModifier pm = new PlayfieldModifier(sim.getPlayfield());
        
        // put your implementation below this comment
        //für b)
        //drawEye(pm, new Position(2, 3));
        //drawEye(pm, new Position(8, 3));

        //pm.placeEntityAtEachPosition(new CoinFactory(), new Rectangle(new Position(1,1), new Position(3,3)));
        //drawEye(pm, new Position(8,2));
        pm.placeEntityAtEachPosition(new CoinFactory(), new Face(3, 3));
        //
        
        //für c)
        
        //für h)
    }
    
    public void drawEye(PlayfieldModifier pm, Position center) {
        int x = center.getX(), y = center.getY();
        pm.placeEntityAtEachPosition(new CoinFactory(), new Rectangle(new Position(x-1,y-1), new Position(x+1,y+1)));
    }
    
}
