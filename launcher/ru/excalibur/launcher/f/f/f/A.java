// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.image.WritableRaster;
import java.awt.image.ColorModel;
import java.util.Hashtable;
import java.awt.image.BufferedImage;
import ru.excalibur.launcher.f.f.B;

public class A extends K
{
    private B H;
    
    public A k(final B a) {
        if (this.H != a) {
            this.H = a;
            this.k();
        }
        return this;
    }
    
    @Override
    public boolean k() {
        return this.H != null;
    }
    
    public B k() {
        return this.H;
    }
    
    @Override
    protected BufferedImage k(final BufferedImage a) {
        final int width = a.getWidth();
        final int height = a.getHeight();
        final int k = this.H.k();
        final int a2 = this.H.a();
        final int[] array = new int[width * height];
        K.k(a, 0, 0, width, height, array);
        final int[] a3 = new int[k * a2];
        K.k(this.H.k(), 0, 0, k, a2, a3);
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
        final Object object2 = new Object() {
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
            final Object object3 = object;
            final int[] array3 = array;
            final int n2 = n;
            object3.k(array3[n2]);
            final int n3 = n2 % width;
            final int n4 = n / width;
            Object object5;
            Object a5;
            if (n3 >= k || n4 >= a2) {
                final Object object4 = object2;
                final int a4 = 0;
                final int n5 = 0;
                object4.k(n5, n5, a4, n5);
                object5 = object;
                a5 = object2;
            }
            else {
                object2.k(a3[n3 + n4 * k]);
                object5 = object;
                a5 = object2;
            }
            object5.k(a5);
            array[n++] = object.k();
            i = n;
            array2 = array;
        }
        final ColorModel colorModel = a.getColorModel();
        final WritableRaster compatibleWritableRaster = colorModel.createCompatibleWritableRaster(a.getWidth(), a.getHeight());
        final ColorModel colorModel2 = colorModel;
        final BufferedImage a6 = new BufferedImage(colorModel2, compatibleWritableRaster, colorModel2.isAlphaPremultiplied(), null);
        K.k(a6, 0, 0, width, height, array);
        return a6;
    }
}
