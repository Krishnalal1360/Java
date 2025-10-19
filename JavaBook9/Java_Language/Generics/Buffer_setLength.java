public class Buffer_setLength{
  
    public static void main(String[] args) {
        String st = new String("This is a test.");
        StringBuffer sb = new StringBuffer(st);
        System.out.println("buffer = " + sb);

        // setLength(int) - Sets the length of the buffer.
        sb.setLength(st.length()-11);
        System.out.println("buffer = " + sb);
        System.out.println("length = " + sb.length());
    }
}
