import java.io.*;

/** 
 * NewFile.. currently immutable.
 */
class NewFileChunk extends RawData {
    static final byte[] nada = new byte[0];
    
    public long getLength() {
        return 0;
    }
    
    //XXX: throw out of bounds thing
    public RawDataSelection getSelection(long start, long length) {
        return new RawDataSelection(this, 0, 0);
    }
    
    //public Chunk getMultpleSelection(...);    
    
    public String toString() {
        return "empty file";
    }
        
    public String getType() {
        return "empty file";
    }

    public InputStream getDataStream() {
        return new ByteArrayInputStream(nada);
    }
    
    public InputStream getDataStream(long offset, long length) {
        return new ByteArrayInputStream(nada);
    }
    
}
