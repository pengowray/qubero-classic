import java.io.*;

/** 
 * rudimentary file editing. no extending file size.
 * entire file is cached.
 */
class FileChunk extends RawData {
    protected File file;
    protected String name;
    protected long length;

    public FileChunk(File file) {
	this.file = file;

        if (!file.isFile()) {
            System.out.println("Not a file. Should probably be throwing an exception really.");
        }
        
        name = file.getName();
        this.length = file.length();
        
        if (length > Integer.MAX_VALUE) {
            System.out.println("Note: Long file being OPENED.");
        }
    }	

    public FileChunk(String filename) {
        this(new File(filename));
    }

    //XXX: make long eventually?
    public long getLength() {
        return length;
    }

    public String toString() {
        return name;
    }

    public String getType() {
        return "file";
    }
    
    public InputStream getDataStream() {
        try {
            return new FileInputStream(file);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        }
        
    }    
    
    public InputStream getDataStream(long offset, long length) {
        try {
            FileInputStream fis = new FileInputStream(file);
            fis.skip(offset);
            return fis;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
    
}
