/*
 * Created on Dec 30, 2003
 *
 * What's this class for?
 */
package net.pengo.resource;

import net.pengo.pointer.JavaPointer;
import net.pengo.pointer.MethodQFunction;
import net.pengo.pointer.SmartPointer;

/**
 * 
 */
public class ListArraySelectionResource extends ListResource {
    
    public final SmartPointer type = new JavaPointer("net.pengo.resource.TypeResource");
    
    private Resource[] array;
    
    /**
     * @param openFile
     */
    public ListArraySelectionResource(TypeResource type, IntResource length) {
        super(type);
        
		this.type.setName("Type");
		this.type.addSink(this);
    }
    
    public Resource[] getSources() {
        return new Resource[] { count, type };
    }

}
