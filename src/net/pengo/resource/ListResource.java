/*
 * Created on Dec 30, 2003
 */
package net.pengo.resource;

import net.pengo.pointer.JavaPointer;
import net.pengo.pointer.MethodQFunction;
import net.pengo.pointer.QFunction;
import net.pengo.pointer.SmartPointer;

import net.pengo.resource.TypeResource;
import javax.swing.JSeparator;
import javax.swing.JMenu;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import net.pengo.listEditor.ListEditor;
import java.util.Iterator;
/**
 * @author Peter Halasz
 *
 * perhaps better named ArrayResource. This should be used a lot more.
 *
 * Should have an abstract (list-ish) parent, that ListAddressedResource inherets from.
 * this class should be ArrayResource, i guess
 *
 */
public class ListResource extends DefinitionResource {
    
    public final SmartPointer count = new JavaPointer("net.pengo.resource.IntResource");
    public final SmartPointer type = new JavaPointer("net.pengo.resource.TypeResource");
    
    public final MethodQFunction elementAt = new MethodQFunction();
    public final MethodQFunction setElement = new MethodQFunction();
    
    private Resource[] array;

    public ListResource(TypeResource type) {
        this.type.setName("Type");
        this.type.addSink(this);
        this.type.setValue(type);
        
        this.count.setName("Count");
		this.count.addSink(this);
		this.count.setValue(new IntPrimativeResource(0));
		this.count.addAlertListenerer(new ResourceAlertListener() {

            public void valueChanged(Resource updated) {
                lengthChange();
            }

            public void resourceRemoved(Resource removed) {
                //FIXME: should reset value to 0 ?
            }
		    
		});

		elementAt.setName("element at");
		elementAt.addSink(this);
		
		setElement.setName("set element");
		setElement.addSink(this);
		
		try {
		    elementAt.setValue(getClass().getMethod("elementAt",new Class[]{IntResource.class}));
		    setElement.setValue(getClass().getMethod("setElement",new Class[]{IntResource.class, Resource.class}));
		} catch (NoSuchMethodException e) {
            //FIXME: in theory, should be caught happen compile time
            // TODO: handle exception
            e.printStackTrace();
        }
		
    }

    public ListResource(String classname){
        //FIXME: probably should be part of TypeRegistry
        this(StringToJavaType(classname));
    }
	
	private static TypeResource StringToJavaType(String classname) {

        Class cl = null;
        try {
            cl = Class.forName(classname);

        } catch (ClassNotFoundException e) {
			//fixme: handle exception
            e.printStackTrace();
        }
		
		return new JavaType(cl);
		
	}
	
	public TypeResource getType() {
		return (TypeResource)type.evaluate();
	}
	
	public void setType(TypeResource type) {
		this.type.setValue(type);
	}
    
    public Resource elementAt(IntResource index) {
        return array[index.getValue().intValue()];
    }

    public void setElement(IntResource index, Resource value) {
        array[index.getValue().intValue()] = value;
    }

    public Resource[] getSources() {
        return new Resource[] { count, type };
    }
    
    public QFunction[] getMethods(){
        return new QFunction[]{elementAt, setElement};
    }
    
    public void setValue(Resource[] array){
        //FIXME: this is serious mum.. just discard the old array without updating its resources sinks etc?
        this.array = array;
        this.count.setValue(new IntPrimativeResource(array.length));
    }
    
    // triggered when length variable is changed
    private void lengthChange(){
        int len = ( (IntResource) count.evaluate() ).getValue().intValue();

        if (array == null) {
	        //FIXME: array length limited to int sizes
	        array = new Resource[len];
	    } else {
	        //FIXME: shouldn't need this check -- lack of change should be handled by JavaPointer
	        if (array.length != len) {
	            Resource[] newArray = new Resource[len];
	            System.arraycopy(array,0,newArray,0,len<array.length?len:array.length);
	            setValue(array);
	        }
	    }
    }
	
	// check if this instance is null or void or not totally initialised or whatever
	//fixme: i don't like this much, but makes things easier for creating a ListResource with current GUI
	public boolean isVoid() {
		return true;
	}
	
    public void giveActions(JMenu m) {
        super.giveActions(m);
        m.add(new JSeparator());
        m.add(
                new AbstractAction("List editor") {
                    public void actionPerformed(ActionEvent e) {
                        new ListEditor(ListResource.this).show();
                    }
                }
        );
	}
	
	public void setCount(IntResource count) {
		this.count.setValue(count);
	}
	
	public IntResource getCount() {
		return (IntResource)count.evaluate();
	}
	
	public Iterator iterator() {
		return new Iterator() {
			private int current = 0;
			
			/**
			 * Returns <tt>true</tt> if the iteration has more elements. (In other
			 * words, returns <tt>true</tt> if <tt>next</tt> would return an element
			 * rather than throwing an exception.)
			 *
			 * @return <tt>true</tt> if the iterator has more elements.
			 */
			public boolean hasNext()
			{
				if (getCount().toLong() > current)
					return true;
				
				return false;
			}
			
			/**
			 * Returns the next element in the iteration.
			 *
			 * @return the next element in the iteration.
			 * @exception NoSuchElementException iteration has no more elements.
			 */
			public Object next()
			{
				Resource ret = elementAt(new IntPrimativeResource(current));
				current++;
				return ret;
			}
			
			public void remove() throws UnsupportedOperationException
			{
				throw new UnsupportedOperationException();
			}
			
			
		};
	}
	
	public synchronized Resource[] toArray() {
		Iterator iter = iterator();
		Resource[] ret = new Resource[ getCount().toInt() ];
		
		
		for (int i = 0; iter.hasNext(); i++ ) {
			ret[i] = (Resource)iter.next();
		}
		
		return ret;
	}

}
