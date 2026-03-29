// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import ru.excalibur.launcher.c.k;
import c.T;
import c.f.TA;
import ru.excalibur.launcher.k.f.L;
import c.f.Ua;
import c.M;

public enum i
{
    static final long f = 1L;
    
    E(L.a(ru.excalibur.launcher.k.a.a(Ua.RA.k(M.k("/ 9<")))), 0) {
        @Override
        public long k(final long a, final i a) {
            return a.a(a);
        }
        
        @Override
        public long g(final long a) {
            return a / 1073741824L;
        }
        
        @Override
        public long a(final long a) {
            return a;
        }
        
        @Override
        public long k(final long a) {
            return a / 1024L;
        }
        
        @Override
        public long b(final long a) {
            return a / 1048576L;
        }
        
        @Override
        public long C(final long a) {
            return a / 1099511627776L;
        }
        
        e(final String a, final int a2) {
        }
    };
    
    static final long D = Long.MAX_VALUE;
    
    B(ru.excalibur.launcher.c.k.a(T.a(ru.excalibur.launcher.d.c.L.k(TA.Ca.k("]o]gX\u007fNc")))), 3) {
        @Override
        public long k(final long a) {
            return i.k(a, 1048576L, 8796093022207L);
        }
        
        @Override
        public long a(final long a) {
            return i.k(a, 1073741824L, 8589934591L);
        }
        
        @Override
        public long b(final long a) {
            return i.k(a, 1024L, 9007199254740991L);
        }
        
        @Override
        public long g(final long a) {
            return a;
        }
        
        @Override
        public long C(final long a) {
            return a / 1024L;
        }
        
        g(final String a, final int a2) {
        }
        
        @Override
        public long k(final long a, final i a) {
            return a.g(a);
        }
    }, 
    a(L.a(ru.excalibur.launcher.k.a.a(Ua.RA.k(M.k(" <*8/ 9<")))), 2) {
        @Override
        public long C(final long a) {
            return a / 1048576L;
        }
        
        @Override
        public long k(final long a, final i a) {
            return a.b(a);
        }
        
        K(final String a, final int a2) {
        }
        
        @Override
        public long a(final long a) {
            return i.k(a, 1048576L, 8796093022207L);
        }
        
        @Override
        public long g(final long a) {
            return a / 1024L;
        }
        
        @Override
        public long k(final long a) {
            return i.k(a, 1024L, 9007199254740991L);
        }
        
        @Override
        public long b(final long a) {
            return a;
        }
    };
    
    static final long k = 1024L;
    static final long G = 1099511627776L;
    static final long J = 1073741824L;
    static final long l = 1048576L;
    
    A(ru.excalibur.launcher.c.k.a(T.a(ru.excalibur.launcher.d.c.L.k(TA.Ca.k("QoViX\u007fNc")))), 1) {
        @Override
        public long k(final long a, final i a) {
            return a.k(a);
        }
        
        @Override
        public long C(final long a) {
            return a / 1073741824L;
        }
        
        @Override
        public long g(final long a) {
            return a / 1048576L;
        }
        
        @Override
        public long a(final long a) {
            return i.k(a, 1024L, 9007199254740991L);
        }
        
        @Override
        public long k(final long a) {
            return a;
        }
        
        @Override
        public long b(final long a) {
            return a / 1024L;
        }
        
        H(final String a, final int a2) {
        }
    }, 
    H(L.a(ru.excalibur.launcher.k.a.a(Ua.RA.k(M.k("9<?8/ 9<")))), 4) {
        @Override
        public long b(final long a) {
            return i.k(a, 1048576L, 8796093022207L);
        }
        
        @Override
        public long a(final long a) {
            return i.k(a, 1099511627776L, 8388607L);
        }
        
        @Override
        public long g(final long a) {
            return i.k(a, 1024L, 9007199254740991L);
        }
        
        b(final String a, final int a2) {
        }
        
        @Override
        public long C(final long a) {
            return a;
        }
        
        @Override
        public long k(final long a, final i a) {
            return a.C(a);
        }
        
        @Override
        public long k(final long a) {
            return i.k(a, 1073741824L, 8589934591L);
        }
    };
    
    public abstract long k(final long p0, final i p1);
    
    public abstract long C(final long p0);
    
    public abstract long b(final long p0);
    
    public abstract long g(final long p0);
    
    public abstract long a(final long p0);
    
    public abstract long k(final long p0);
    
    static long k(final long a, final long a, final long a) {
        if (a > a) {
            return Long.MAX_VALUE;
        }
        if (a < -a) {
            return Long.MIN_VALUE;
        }
        return a * a;
    }
}
