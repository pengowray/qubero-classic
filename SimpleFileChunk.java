import java.io.*;

/** 
 * rudimentary file editing. no extending file size.
 * entire file is cached.
 */
class SimpleFileChunk extends RawData {
    protected File file;
    protected byte[] data = null;
    protected String name;

    public SimpleFileChunk(File file) {
	this.file = file;
	name = file.getName();
        readFileToMemory();
    }	

    public SimpleFileChunk(String filename) {
        this(new File(filename));
    }

    /*
    public byte[] getData() {
        return data; // make copy?
    }

    // an attempt to have my own getData method but i figure i'll go with streams instead.
    public int getData(byte[] b, int off) {
        if (b.length + off <= data.length) {
            System.arraycopy(data, off, b, 0, b.length);
            return b.length;
        } else if {
            int bytes = data.length - off;
            if (bytes < 0)
                return -1;
            System.arraycopy(data, off, b, 0, bytes);
            return bytes;
        }
    }
    */
    
    public InputStream getDataStream(long offset, long length) {
        return new ByteArrayInputStream(data, (int)offset, (int)length); // no loss.
    }

    public InputStream getDataStream(){
        return new ByteArrayInputStream(data);
    }
    
    /**
    * reads the entire (hex) file to memory for quick access
    */
    public void readFileToMemory() {
        //XXX: very inefficent! fix it sometime.
	//XXX: should set off a trigger if called after construction
        try {
            File in = file;
            FileInputStream fis = new FileInputStream(in);

            // read in bytes to data

            int ch; // current byte
            int chc = 0; // char count
            if (data == null)
                data = new byte[1024];
            while ((ch=fis.read()) != -1) {
                if (data.length <= chc) {
                    // double data's size
                    byte[] dataTemp = new byte[data.length*2] ;
                    System.arraycopy(data,0,dataTemp,0,data.length);
                    data = dataTemp;
                }
                data[chc] = (byte)ch;
                chc++;
            }
            
            // truncate data to correct size
            if (data.length != chc) {
                byte[] dataTemp = new byte[chc] ;
                System.arraycopy(data,0,dataTemp,0,chc);
                data = dataTemp;
            }
            
        } catch (IOException e) {
            //FIXME: !!!
            data = new String("error reading file: " + e).getBytes();
        }
        
    }

    // make long eventually?
    public long getLength() {
        return data.length;
    }

    public String toString() {
        return name;
    }

    public String getType() {
        return "file";
    }
    
    
}
