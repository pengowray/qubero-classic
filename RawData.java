import java.io.*;

/** 
 * RawData is a fixed length chunk of data. e.g. a binary file, or an area of memory.
 */
abstract class RawData implements Chunk {
    abstract public long getLength();
    
    /**
     * fill byte[] with data, starting at offset of the data itself (not the array).
     * @ returns the total number of bytes read into the buffer, or -1 if there 
     * is no more data because the end of the data-chunk has been reached. 
     */
    //abstract public int getData(byte[] b, int off);
    
    //XXX: throw out of bounds thing
    public RawDataSelection getSelection(long start, long length) {
        return new RawDataSelection(this, start, length);
    }
    
    //public Chunk getMultpleSelection(...);    
    
    public String toString() {
        return "raw data";
    }
        
    public String getType() {
        return "Raw data";
    }

    abstract public InputStream getDataStream(long offset, long length);

    abstract public InputStream getDataStream();
}
