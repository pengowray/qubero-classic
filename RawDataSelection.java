import java.io.*;

class RawDataSelection extends RawData {
    //XXX: should listen for updates from its source data (rawdata)
    protected OpenFile openFile = null; // may be left null
    protected RawData sourceData;
    protected long start;
    protected long length;
    protected String name = null;
    
    public RawDataSelection(OpenFile openFile, long start, long length) {
	this.openFile = openFile;
	this.sourceData = openFile.getRawData();
        this.start = start;
        this.length = length;
        //XXX: validate data?
    }

    public long getStart() {
        return start;
    }
    
    public long getLength() {
        return length;
    }

    public boolean equals(RawDataSelection rds) {
	if (rds == null) 
	    return false;

        if (rds.start == this.start &&
                rds.length == this.length &&
                rds.sourceData == this.sourceData) {
            return true;
        }
        
        return false;    
    }

    public RawDataSelection(RawData sourceData, long start, long length) {
        this.sourceData = sourceData;
        this.start = start;
        this.length = length;
        //XXX: validate data?
    }
    
    public String toString() {
	//XXX: change to (optional) hex offset display?
	if (name == null)
	    return getShortDesc();

	return name + " " + getShortDesc();
    }

    public String getShortDesc() {
	return "[" + start + "-" + (start+length-1) + "]";
    }

    public void setName(String name) {
	this.name = name;
    }

    public String getName() {
	// see also: toString()
	return name;
    }
    
    public String getType() {
        return "selection";
    }

    public OpenFile getOpenFile() {
	return openFile;
    }

    public InputStream getDataStream() {
        return sourceData.getDataStream(start, length);
    }
    
    public InputStream getDataStream(long offset, long len) {
        if (offset+len > length) { //xxx
            System.out.println("Error. Throw something! Requested range out of bounds");
        }
        return sourceData.getDataStream(start+offset, len);
    }
    
    public byte[] getData() {
        try {
            byte[] b = new byte[(int)length]; // XXX: possible loss of precision
            getDataStream().read(b);
            return b;
        } catch (IOException e) {
            e.printStackTrace();
            return new byte[(int)length];
            // XXX throw
        }
    }
    
}
