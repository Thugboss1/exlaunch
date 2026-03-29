// 
// Decompiled by Procyon v0.6.0
// 

package c.k;

public class g extends ThreadLocal
{
    public static String g(final String a) {
        final int n = 5 << 4 ^ 2 << 1;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public int k() {
        return this.get().k();
    }
    
    @Override
    protected synchronized Object initialValue() {
        return new Object() {
            private int H = h;
            
            int k() {
                return this.H;
            }
            
            void a() {
                --this.H;
            }
            
            void k() {
                ++this.H;
            }
        };
    }
    
    public void a() {
        this.get().a();
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 0x1;
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public void k() {
        this.get().k();
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x2;
        final int n2 = 0x2 ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n3;
            final char c = (char)(a.charAt(n6) ^ n5);
            --n3;
            array3[n6] = c;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n3;
            final char char1 = a.charAt(n7);
            final char c2 = (char)n4;
            --n3;
            array4[n7] = (char)(char1 ^ c2);
            i = n3;
        }
        return new String(array2);
    }
}
