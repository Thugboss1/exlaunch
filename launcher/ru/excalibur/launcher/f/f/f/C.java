// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.image.BufferedImage;

public class C extends K
{
    private final M H;
    
    public void b(final float a) {
        this.k(this.a(), this.b(), this.k(), a);
    }
    
    public float b() {
        return this.H.g();
    }
    
    public float g() {
        return this.H.a();
    }
    
    public C() {
        this.H = new Object() {
            private float J;
            private float l;
            private float A;
            private float H;
            
            public void k(final float a, final float a, final float a, final float a) {
                this.A = a;
                this.J = a;
                this.H = a;
                this.l = a;
            }
            
            {
                this.k(a, a, a, a);
            }
            
            public int k() {
                return ((0xFF & (int)(this.l * 255.0f)) << 24) + ((0xFF & (int)(this.A * 255.0f)) << 16) + ((0xFF & (int)(this.J * 255.0f)) << 8) + ((0xFF & (int)(this.H * 255.0f)) << 0);
            }
            
            public void k(final int a) {
                this.k(a >> 16 & 0xFF, a >> 8 & 0xFF, a & 0xFF, a >> 24 & 0xFF);
            }
            
            public void k(final M a) {
                this.A = k(this.A * a.A);
                this.J = k(this.J * a.J);
                this.H = k(this.H * a.H);
                this.l = k(this.l * a.l);
            }
            
            public float b() {
                return this.H;
            }
            
            public float g() {
                return this.J;
            }
            
            public static String k(final String a) {
                final int n = (0x3 ^ 0x5) << 3 ^ 0x4;
                final int n2 = 5 << 4 ^ 4 << 1;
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
            
            public float a() {
                return this.l;
            }
            
            protected static float k(final float a) {
                if (a < 0.0f) {
                    return 0.0f;
                }
                if (a > 1.0f) {
                    return 1.0f;
                }
                return a;
            }
            
            public void k(final int a, final int a, final int a, final int a) {
                this.k(a / 255.0f, a / 255.0f, a / 255.0f, a / 255.0f);
            }
            
            public float k() {
                return this.A;
            }
        };
    }
    
    public void g(final float a) {
        this.k(this.a(), a, this.k(), this.g());
    }
    
    public C k(float a, float a, float a, float a) {
        a = M.k(a);
        a = M.k(a);
        a = M.k(a);
        a = M.k(a);
        if (a != this.H.k() || a != this.H.g() || a != this.H.b() || a != this.H.a()) {
            this.H.k(a, a, a, a);
            this.k();
        }
        return this;
    }
    
    public float a() {
        return this.H.k();
    }
    
    public void a(final float a) {
        this.k(this.a(), this.b(), a, this.g());
    }
    
    public void k(final float a) {
        this.k(a, this.b(), this.k(), this.g());
    }
    
    public float k() {
        return this.H.b();
    }
    
    public BufferedImage k(BufferedImage a) {
        final BufferedImage a2 = a;
        a = (BufferedImage)a2.getWidth();
        final int height = a2.getHeight();
        final int[] array = new int[a * height];
        K.k(a2, 0, 0, (int)a, height, array);
        final Object object = new Object() {
            private float J;
            private float l;
            private float A;
            private float H;
            
            public void k(final float a, final float a, final float a, final float a) {
                this.A = a;
                this.J = a;
                this.H = a;
                this.l = a;
            }
            
            {
                this.k(a, a, a, a);
            }
            
            public int k() {
                return ((0xFF & (int)(this.l * 255.0f)) << 24) + ((0xFF & (int)(this.A * 255.0f)) << 16) + ((0xFF & (int)(this.J * 255.0f)) << 8) + ((0xFF & (int)(this.H * 255.0f)) << 0);
            }
            
            public void k(final int a) {
                this.k(a >> 16 & 0xFF, a >> 8 & 0xFF, a & 0xFF, a >> 24 & 0xFF);
            }
            
            public void k(final M a) {
                this.A = k(this.A * a.A);
                this.J = k(this.J * a.J);
                this.H = k(this.H * a.H);
                this.l = k(this.l * a.l);
            }
            
            public float b() {
                return this.H;
            }
            
            public float g() {
                return this.J;
            }
            
            public static String k(final String a) {
                final int n = (0x3 ^ 0x5) << 3 ^ 0x4;
                final int n2 = 5 << 4 ^ 4 << 1;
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
            
            public float a() {
                return this.l;
            }
            
            protected static float k(final float a) {
                if (a < 0.0f) {
                    return 0.0f;
                }
                if (a > 1.0f) {
                    return 1.0f;
                }
                return a;
            }
            
            public void k(final int a, final int a, final int a, final int a) {
                this.k(a / 255.0f, a / 255.0f, a / 255.0f, a / 255.0f);
            }
            
            public float k() {
                return this.A;
            }
        };
        int i;
        int n = i = 0;
        int[] array2 = array;
        while (i < array2.length) {
            final int[] array3 = array;
            final int n2 = n;
            final Object object2 = object;
            object2.k(array[n]);
            final Object h = this.H;
            ++n;
            object2.k(h);
            array3[n2] = object.k();
            i = n;
            array2 = array;
        }
        final BufferedImage a3 = new BufferedImage((int)a, height, 2);
        K.k(a3, 0, 0, (int)a, height, array);
        return a3;
    }
    
    @Override
    public boolean k() {
        return this.a() != 1.0f || this.b() != 1.0f || this.k() != 1.0f || this.g() != 1.0f;
    }
}
