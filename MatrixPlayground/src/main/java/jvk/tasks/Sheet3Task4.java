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

import java.util.Iterator;

import de.unistuttgart.informatik.fius.icge.simulation.Position;
import de.unistuttgart.informatik.fius.icge.simulation.Simulation;
import de.unistuttgart.informatik.fius.icge.simulation.entity.CollectableEntity;
import de.unistuttgart.informatik.fius.icge.simulation.tasks.Task;
import de.unistuttgart.informatik.fius.icge.simulation.tools.PlayfieldModifier;
import de.unistuttgart.informatik.fius.jvk.provided.entity.*;
import de.unistuttgart.informatik.fius.jvk.provided.factories.*;
import de.unistuttgart.informatik.fius.jvk.provided.shapes.*;


/**
 * TODO: Description
 * 
 * @author Jannik
 */
public class Sheet3Task4 implements Task {
    @Override
    public void run(Simulation sim) {
        PlayfieldModifier pm = new PlayfieldModifier(sim.getPlayfield());
        Neo neo = new Neo();
        neo.setCoinsInWallet(12);
        pm.placeEntityAt(neo, new Position(0, 0));

        //write code here
        /*for (int i=1; cumsum(1, i)<=12;i++) {
            walkAndTurn(neo, i);
        }*/
        walkSteps(neo, Integer.MAX_VALUE);
        
    }
    
    private int cumsum(int from, int to) {
        int sum = 0;
        for (int i=from;i<=to;i++) {
            sum += i;
        }
        return sum;
    }
    
    /**
     * 
     * @param neo
     * @param n Amount of steps
     * @throws IllegalArgumentException
     *          if n is alrger than 50 or negative
     */
    public static void walkSteps(Neo neo, int n) {
        if (n>=50 || n<=0){
            throw new IllegalArgumentException("negative or to large amount of steps");
        }
        //write the Code for b) here
        for (int i=0;i<n;i++) {
            neo.move();            
        }
    }
    
    private void walkAndTurn(Neo neo, int n) {
        //write the Code for b) here
        for (int i=0;i<n;i++) {
            neo.move();            
        }
        neo.turnClockWise();
    }

    //write the code for c and d here
    
}
