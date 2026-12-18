import java.io.*;

class LowerCaseInputStream extends FilterInputStream {

    public LowerCaseInputStream(InputStream in) {
        super(in);
    }

    public int read() throws IOException {
        int c = super.read();
        return (c == -1) ? c : Character.toLowerCase((char) c);
    }

    public int read(byte[] b, int offset, int len) throws IOException {
        int result = super.read(b, offset, len);
        for (int i = offset; i < offset + result; i++) {
            b[i] = (byte) Character.toLowerCase((char) b[i]);
        }
        return result;
    }
}

public class q1 {
    public static void main(String[] args) throws IOException {
        String text = "HELLO WORLD! I Know The Decorator Pattern";
        int c;

        InputStream in = new LowerCaseInputStream(
                            new BufferedInputStream(
                                new ByteArrayInputStream(text.getBytes())));

        while ((c = in.read()) >= 0) {
            System.out.print((char) c);
        }
        in.close();
    }
}