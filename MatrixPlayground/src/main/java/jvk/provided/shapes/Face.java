/*
 * This source file is part of the FIUS JVK 2019 project.
 * For more information see github.com/FIUS/JVK-2019
 *
 * Copyright (c) 2019 the FIUS JVK 2019 project authors.
 * 
 * This software is available under the MIT license.
 * SPDX-License-Identifier:    MIT
 */
package de.unistuttgart.informatik.fius.jvk.provided.shapes;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import de.unistuttgart.informatik.fius.icge.simulation.Position;

/**
 * TODO: Description
 * @author 
 */
public class Face implements Shape{
    
    private List<Shape> subs;
    private List<Position> points;
    
    /*
     * Contructor
     */
    public Face(int x, int y) {
        this.subs = new ArrayList<>();
        // Eyes
        this.subs.add(new Rectangle(new Position(x-4-1, y+4-1), new Position(x-4+1, y+4+1)));
        this.subs.add(new Rectangle(new Position(x+4-1, y+4-1), new Position(x+4+1, y+4+1)));
        
        this.points = new ArrayList<Position>();
        for (Shape sub:this.subs) {
            this.points.addAll(sub);         
        }
    }
    
    
    @Override
    public Iterator<Position> iterator() {
        return this.points.iterator();
    }
    
}
