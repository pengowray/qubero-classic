/*
 * UnifiedSelectionModel.java
 *
 * Created on 30 October 2002, 20:24
 */

/**
 *
 * a selection model which stores selection information about a list, and allows
 * the list to be treated as a 2D array, or as two separate Row/Column models.
 *
 * @author  Noam Chomsky
 */
public class UnifiedSelectionModel extends javax.swing.DefaultListSelectionModel {
    
    // keep track of how many in each row/col selected.
    // if 1 or more, then count [entre] row/col as selected.
    int[] rowSelectionCount;
    int[] colSelectionCount;
    
    /** Creates a new instance of UnifiedSelectionModel */
    public UnifiedSelectionModel() {
        super();
        //xxx: allow setting of offsets?
    }
    
}
