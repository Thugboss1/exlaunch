// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class va extends c
{
    public static final String H = "EnclosingMethod";
    
    public String b() {
        return this.k().l(this.g());
    }
    
    public String g() {
        final la k = this.k();
        final int a;
        if ((a = this.a()) == 0) {
            return "<clinit>";
        }
        final la la = k;
        return la.a(la.d(a));
    }
    
    @Override
    public c k(final la a, final Map a) {
        if (this.a() == 0) {
            return new va(a, this.b());
        }
        return new va(a, this.b(), this.g(), this.a());
    }
    
    public va(la a, String a, String a, final String a) {
        final la la = a;
        final String a2 = a;
        super(a, "EnclosingMethod");
        a = (la)a.g(a);
        a = (String)la.k(a2, a);
        a = (String)(Object)new byte[4];
        final int n = 3;
        final String a3 = a;
        final int n2 = 2;
        final int n3 = 1;
        final String s = a;
        s[0] = (byte)(a >>> 8);
        s[n3] = (byte)a;
        a3[n2] = (byte)(a >>> 8);
        a3[n] = (byte)a;
        this.k((byte[])(Object)a3);
    }
    
    public int g() {
        return Za.a(this.k(), 0);
    }
    
    va(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public String a() {
        final la k = this.k();
        final int a = this.a();
        final la la = k;
        return la.a(la.i(a));
    }
    
    public va(la a, String a) {
        final la la = a;
        final String a2 = a;
        super(a, "EnclosingMethod");
        a = (la)la.g(a2);
        a = (String)0;
        final byte[] array = new byte[4];
        final int n = 3;
        final byte[] a3 = array;
        final int n2 = 2;
        final int n3 = 1;
        final byte[] array2 = array;
        array2[0] = (byte)(a >>> 8);
        array2[n3] = (byte)a;
        a3[n2] = (byte)(a >>> 8);
        a3[n] = (byte)a;
        this.k(a3);
    }
    
    public int a() {
        return Za.a(this.k(), 2);
    }
}
