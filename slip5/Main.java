import java.util.*;

class EnumerationIterator implements Iterator<Object> {
    Enumeration<?> enumeration;

    public EnumerationIterator(Enumeration<?> enumeration) {
        this.enumeration = enumeration;
    }

    public boolean hasNext() {
        return enumeration.hasMoreElements();
    }

    public Object next() {
        return enumeration.nextElement();
    }

    public void remove() {
        throw new UnsupportedOperationException("remove() is not supported");
    }
}

public class Main {
    public static void main(String[] args) {
        Vector<String> v = new Vector<>();
        v.add("Java");
        v.add("Python");
        v.add("C++");

        Enumeration<String> enumeration = v.elements();      
        Iterator<Object> iterator = new EnumerationIterator(enumeration);  

        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }
    }
}