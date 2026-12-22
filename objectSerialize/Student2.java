package objectSerialize;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class Student2 implements Externalizable{

	int id;
	String name;
	double mark;
	
	public Student2() {
		
	}
	
	public Student2(int id, String name, double mark) {
        this.id = id;
        this.name = name;
        this.mark = mark;
    }
	
	
	@Override
	public void writeExternal(ObjectOutput out) throws IOException {
        out.writeInt(id);
        out.writeUTF(name);
	}

	@Override
	public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        id = in.readInt();
        name = in.readUTF();
	}
	
	
}
