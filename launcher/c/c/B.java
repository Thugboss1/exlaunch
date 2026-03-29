// 
// Decompiled by Procyon v0.6.0
// 

package c.c;

import com.sun.jdi.connect.AttachingConnector;
import java.util.HashMap;
import com.sun.jdi.request.EventRequest;
import com.sun.jdi.request.EventRequestManager;
import java.util.Iterator;
import ru.excalibur.launcher.f.d.f.g;
import ru.excalibur.launcher.k.a;
import com.sun.jdi.Bootstrap;
import com.sun.jdi.connect.Connector;
import com.sun.jdi.connect.IllegalConnectorArgumentsException;
import java.io.IOException;
import c.p.c.i;
import c.p.c.b;
import c.f.aa;
import c.f.Yc;
import com.sun.jdi.event.EventIterator;
import com.sun.jdi.event.EventSet;
import com.sun.jdi.event.MethodEntryEvent;
import java.util.List;
import c.h.m;
import c.f.c.M;
import ru.excalibur.launcher.d.G;
import com.sun.jdi.ReferenceType;
import com.sun.jdi.VirtualMachine;
import java.util.Map;
import com.sun.jdi.request.MethodEntryRequest;

public class B
{
    private L k;
    private MethodEntryRequest G;
    private Map J;
    private static final String l = "localhost";
    private VirtualMachine A;
    private static final String H;
    
    private /* synthetic */ ReferenceType k(final String a) {
        final List classesByName;
        if ((classesByName = this.A.classesByName(a)) == null || classesByName.isEmpty()) {
            throw new RuntimeException(new StringBuilder().insert(0, m.k(M.g(ru.excalibur.launcher.d.G.g(c.f.c.B.C("X\b\u0016\u0014C\u0004^GU\u000bW\u0014E]\u0016"))))).append(a).toString());
        }
        return (ReferenceType)classesByName.get(0);
    }
    
    private /* synthetic */ void a() {
        class i extends Thread
        {
            final /* synthetic */ B H;
            
            @Override
            public void run() {
                EventSet k = null;
                Label_0071: {
                    try {
                        final EventIterator eventIterator = (k = this.H.k()).eventIterator();
                        Block_5: {
                            while (eventIterator.hasNext()) {
                                if (eventIterator.nextEvent() instanceof MethodEntryEvent) {
                                    break Block_5;
                                }
                            }
                            break Label_0071;
                        }
                        final EventSet set = k;
                        this.H.k();
                        break Label_0071;
                    }
                    catch (final Throwable a) {
                        this.k(a);
                    }
                    try {
                        final EventSet set = k;
                        if (set != null) {
                            k.resume();
                        }
                    }
                    catch (final Throwable a2) {
                        this.k(a2);
                    }
                }
            }
            
            private /* synthetic */ void k(final Throwable a) {
                System.err.print(c.p.c.i.k(b.g(aa.a(Yc.m.k("\u000bd-y>h's <'rnh&n+}*<lT!h\u001dk/ll<")))));
                a.printStackTrace(System.err);
            }
            
            i(final B a) {
                this.H = a;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* a */
        //     5: invokespecial   c/c/i.<init>:(Lc/c/B;)V
        //     8: invokevirtual   c/c/i.start:()V
        //    11: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1106)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:129)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    static {
        H = L.class.getName();
    }
    
    public B(final int a) throws IOException, IllegalConnectorArgumentsException {
        this(Integer.toString(a));
    }
    
    private /* synthetic */ Connector k(final String a) throws IOException {
        final Iterator iterator = Bootstrap.virtualMachineManager().allConnectors().iterator();
        while (iterator.hasNext()) {
            final Connector connector;
            if ((connector = (Connector)iterator.next()).name().equals(a)) {
                return connector;
            }
        }
        throw new IOException(new StringBuilder().insert(0, g.g(c.d.i.g(ru.excalibur.launcher.d.G.g(a.k("b\u0001XNJ\u0001Y\u0000HT\f"))))).append(a).toString());
    }
    
    void k() {
        this.A.redefineClasses(this.J);
        this.J = null;
    }
    
    private static /* synthetic */ MethodEntryRequest k(final EventRequestManager a, final String a) {
        final MethodEntryRequest methodEntryRequest = a.createMethodEntryRequest();
        final int suspendPolicy = 1;
        final MethodEntryRequest methodEntryRequest2 = methodEntryRequest;
        methodEntryRequest2.addClassFilter(a);
        methodEntryRequest2.setSuspendPolicy(suspendPolicy);
        return methodEntryRequest2;
    }
    
    public void k(Map a) {
        a = ((Map)a).entrySet().iterator();
        final HashMap a2 = new HashMap();
        String a3 = null;
        Iterator iterator = a;
        while (iterator.hasNext()) {
            final Map.Entry entry;
            a3 = (String)(entry = (Map.Entry)a.next()).getKey();
            iterator = a;
            a2.put(this.k(a3), entry.getValue());
        }
        if (a3 != null) {
            this.k(a2, a3 + g.g(M.g(aa.a(c.f.c.B.C("sp'v}")))));
        }
    }
    
    private /* synthetic */ void k(final Map a, final String a) {
        synchronized (this.k) {
            this.a();
            this.J = a;
            this.G.enable();
            this.k.k();
            this.G.disable();
            if (this.J != null) {
                this.J = null;
                throw new RuntimeException(new StringBuilder().insert(0, m.k(c.d.i.g(aa.a(a.k("z(u%y-<=sin,p&}-&i"))))).append(a).toString());
            }
        }
    }
    
    public B(final String a) throws IOException, IllegalConnectorArgumentsException {
        final String g = c.d.i.g(aa.a(c.f.c.B.C("!//n15,n($+n\u0011/!+'4\u000346!!(")));
        final Map map = null;
        final VirtualMachine a2 = null;
        this.A = a2;
        this.G = (MethodEntryRequest)map;
        this.J = map;
        this.k = new L();
        final AttachingConnector attachingConnector;
        final Map defaultArguments;
        ((Connector.Argument)(defaultArguments = (attachingConnector = (AttachingConnector)this.k(m.k(g))).defaultArguments()).get(ru.excalibur.launcher.f.d.f.g.g(M.g(ru.excalibur.launcher.d.G.g(a.k("X\u001fC\u0004^\u0011]\u0015")))))).setValue("localhost");
        ((Connector.Argument)defaultArguments.get(m.k(c.d.i.g(aa.a(c.f.c.B.C("2/04")))))).setValue(a);
        this.A = attachingConnector.attach(defaultArguments);
        this.G = k(this.A.eventRequestManager(), B.H);
    }
    
    EventSet k() throws InterruptedException {
        return this.A.eventQueue().remove();
    }
    
    public void k(final String a, final byte[] a) {
        final HashMap a2;
        (a2 = new HashMap()).put(this.k(a), a);
        this.k(a2, a);
    }
}
