/**
 * ListAddressedResource.java
 *
 * Simple.. All items the same size (x bytes)
 *
 * @author Created by Omnicore CodeGuide
 */

package net.pengo.resource;

import net.pengo.pointer.SmartPointer;
import net.pengo.pointer.JavaPointer;
import net.pengo.pointer.QFunction;
import net.pengo.selection.LongListSelectionModel;

public class ListAddressedResource extends ListResource
{
	private SmartPointer selResP = new JavaPointer("net.pengo.resource.SelectionResource");
	private SmartPointer itemLengthP = new JavaPointer("net.pengo.resource.IntResource");
	private SmartPointer constructorP = new JavaPointer("net.pengo.pointer.QFunction");
	
	
	public ListAddressedResource(SelectionResource selRes) {
		super(new JavaType(IntAddressedResource.class));
		
        selResP.addSink(this);
        selResP.setName("Selection");
        setSelectionResource(selRes);
		
        itemLengthP.addSink(this);
        itemLengthP.setName("Item length");
		itemLengthP.setValue(new IntPrimativeResource(4));
		
		//fixme: urgent. very very dodgy. should trigger when itemLength changed.
		setCount(new IntPrimativeResource(selRes.getSelection().getSelectionIndexes().length/4));
		
		/* constructor for building objects from the array */
        constructorP.addSink(this);
        constructorP.setName("Constructor");
		constructorP.setValue(getType().getConstructorsForSelections()[0]); // FIXME!!
	}
	
    public SelectionResource getSelectionResource() {
        return (SelectionResource)selResP.evaluate();
    }
    
    public void setSelectionResource(SelectionResource selRes) {
        selResP.setValue(selRes);
    }

    public Resource[] getSources() {
        return new Resource[] { type, selResP, itemLengthP, count };
    }
	
    public Resource elementAt(IntResource index) {
        //return array[index.getValue().intValue()];
		QFunction cons = getConstructor();
		long il = getItemLength().toLong();
		LongListSelectionModel elementSelection = getSelection().getSelection().slice(il*index.toLong(), il);
		DefaultSelectionResource selResource = new DefaultSelectionResource(getSelection().getOpenFile(), elementSelection);
			
		SmartPointer ret = cons.invoke(null, new Resource[] { selResource });
		
		return ret;
    }

    public void setElement(IntResource index, Resource value) {
        //array[index.getValue().intValue()] = value;
    }
	
	public QFunction getConstructor() {
		return (QFunction)constructorP.evaluate();
	}
	
	public SelectionResource getSelection() {
		return (SelectionResource)selResP.evaluate();
	}
	
	public IntResource getItemLength() {
		return (IntResource)itemLengthP.evaluate();
	}
	
}

