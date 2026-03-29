// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher;

import org.apache.logging.log4j.core.config.builder.api.AppenderComponentBuilder;
import org.apache.logging.log4j.core.config.builder.impl.BuiltConfiguration;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilder;
import org.apache.log4j.LogManager;
import org.apache.logging.log4j.core.config.Configurator;
import org.apache.logging.log4j.core.config.Configuration;
import org.apache.logging.log4j.core.config.builder.api.LoggerComponentBuilder;
import org.apache.logging.log4j.core.config.builder.api.RootLoggerComponentBuilder;
import org.apache.logging.log4j.Level;
import org.apache.logging.log4j.core.config.builder.api.LayoutComponentBuilder;
import org.apache.logging.log4j.core.config.builder.api.ConfigurationBuilderFactory;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import java.util.regex.Pattern;
import org.reflections.Reflections;
import org.reflections.scanners.ResourcesScanner;
import org.reflections.scanners.Scanner;
import com.google.common.base.Splitter;
import ru.excalibur.launcher.k.l;
import java.awt.Image;
import ru.excalibur.launcher.f.f.i;
import ru.excalibur.launcher.h.j;
import java.io.File;
import ru.excalibur.launcher.k.d;
import c.f.Yc;
import c.f.La;
import ru.excalibur.launcher.k.a;
import c.f.Sa;
import java.awt.Toolkit;
import java.awt.AWTEvent;
import java.awt.EventQueue;
import java.util.List;
import ru.excalibur.launcher.a.L;
import ru.excalibur.launcher.j.B;
import ru.excalibur.launcher.f.c.f;
import ru.excalibur.launcher.p.g;
import org.apache.log4j.Logger;
import ru.excalibur.launcher.h.G;

public class Launcher
{
    private final G k = a;
    private static final Logger G;
    private final g J;
    private final f l;
    private static Launcher A;
    private final B H;
    
    public static void main(final String... a) {
        final class L extends EventQueue
        {
            @Override
            protected void dispatchEvent(final AWTEvent a2) {
                try {
                    super.dispatchEvent(a2);
                }
                catch (final Throwable a2) {
                    Launcher.k().k().k((Throwable)a2);
                }
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: invokevirtual   java/awt/Toolkit.getSystemEventQueue:()Ljava/awt/EventQueue;
        //     6: new             Lru/excalibur/launcher/L;
        //     9: dup            
        //    10: invokespecial   ru/excalibur/launcher/L.<init>:()V
        //    13: invokevirtual   java/awt/EventQueue.push:(Ljava/awt/EventQueue;)V
        //    16: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //    19: ldc             "b\u001doc;Q=D&^(\u0010\nH,Q#Y-E=\u001d\fB.V;\u0010\u0003Q:^,X*Bo\u001db"
        //    21: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //    24: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //    27: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //    30: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //    33: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //    36: invokestatic    ru/excalibur/launcher/Launcher.k:()V
        //    39: invokestatic    ru/excalibur/launcher/Launcher.k:()Lru/excalibur/launcher/h/G;
        //    42: astore_1       
        //    43: new             Lru/excalibur/launcher/Launcher;
        //    46: dup            
        //    47: aload_1        
        //    48: invokespecial   ru/excalibur/launcher/Launcher.<init>:(Lru/excalibur/launcher/h/G;)V
        //    51: putstatic       ru/excalibur/launcher/Launcher.A:Lru/excalibur/launcher/Launcher;
        //    54: iconst_0       
        //    55: iconst_1       
        //    56: dup            
        //    57: pop2           
        //    58: invokestatic    org/apache/logging/log4j/core/LoggerContext.getContext:(Z)Lorg/apache/logging/log4j/core/LoggerContext;
        //    61: astore_2       
        //    62: invokestatic    org/apache/logging/log4j/core/appender/FileAppender.newBuilder:()Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //    65: ldc             "\"Y)"
        //    67: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //    70: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //    73: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //    76: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //    79: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.withName:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/appender/AbstractAppender$Builder;
        //    82: checkcast       Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //    85: iconst_0       
        //    86: iconst_1       
        //    87: dup            
        //    88: pop2           
        //    89: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.withAppend:(Z)Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //    92: aload_1        
        //    93: ldc             "`\u000ed\u0007\u001e\u0003q\u001a~\fx\nba|\u0000w\bu\u001d"
        //    95: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //    98: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   101: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   104: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   107: getstatic       ru/excalibur/launcher/h/j.H:Lru/excalibur/launcher/h/L;
        //   110: invokevirtual   ru/excalibur/launcher/h/G.k:(Ljava/lang/String;Lru/excalibur/launcher/h/L;)Ljava/lang/Object;
        //   113: checkcast       Ljava/io/File;
        //   116: invokevirtual   java/io/File.toString:()Ljava/lang/String;
        //   119: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.withFileName:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //   122: aload_2        
        //   123: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getConfiguration:()Lorg/apache/logging/log4j/core/config/Configuration;
        //   126: ldc             "E:R!C:"
        //   128: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   131: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   134: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   137: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   140: invokeinterface org/apache/logging/log4j/core/config/Configuration.getAppender:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/Appender;
        //   145: invokeinterface org/apache/logging/log4j/core/Appender.getLayout:()Lorg/apache/logging/log4j/core/Layout;
        //   150: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.withLayout:(Lorg/apache/logging/log4j/core/Layout;)Lorg/apache/logging/log4j/core/appender/AbstractAppender$Builder;
        //   153: checkcast       Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //   156: aload_2        
        //   157: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getConfiguration:()Lorg/apache/logging/log4j/core/config/Configuration;
        //   160: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.setConfiguration:(Lorg/apache/logging/log4j/core/config/Configuration;)Lorg/apache/logging/log4j/core/appender/AbstractAppender$Builder;
        //   163: checkcast       Lorg/apache/logging/log4j/core/appender/FileAppender$Builder;
        //   166: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender$Builder.build:()Lorg/apache/logging/log4j/core/appender/FileAppender;
        //   169: dup            
        //   170: astore_3       
        //   171: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender.start:()V
        //   174: ldc_w           "?B S*C<"
        //   177: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   180: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   183: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   186: aload_2        
        //   187: dup_x1         
        //   188: dup_x2         
        //   189: aload_2        
        //   190: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getConfiguration:()Lorg/apache/logging/log4j/core/config/Configuration;
        //   193: aload_3        
        //   194: invokeinterface org/apache/logging/log4j/core/config/Configuration.addAppender:(Lorg/apache/logging/log4j/core/Appender;)V
        //   199: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getRootLogger:()Lorg/apache/logging/log4j/core/Logger;
        //   202: aload_2        
        //   203: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getConfiguration:()Lorg/apache/logging/log4j/core/config/Configuration;
        //   206: aload_3        
        //   207: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender.getName:()Ljava/lang/String;
        //   210: invokeinterface org/apache/logging/log4j/core/config/Configuration.getAppender:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/Appender;
        //   215: invokevirtual   org/apache/logging/log4j/core/Logger.addAppender:(Lorg/apache/logging/log4j/core/Appender;)V
        //   218: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   221: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getLogger:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/Logger;
        //   224: aload_2        
        //   225: invokevirtual   org/apache/logging/log4j/core/LoggerContext.getConfiguration:()Lorg/apache/logging/log4j/core/config/Configuration;
        //   228: aload_3        
        //   229: invokevirtual   org/apache/logging/log4j/core/appender/FileAppender.getName:()Ljava/lang/String;
        //   232: invokeinterface org/apache/logging/log4j/core/config/Configuration.getAppender:(Ljava/lang/String;)Lorg/apache/logging/log4j/core/Appender;
        //   237: invokevirtual   org/apache/logging/log4j/core/Logger.addAppender:(Lorg/apache/logging/log4j/core/Appender;)V
        //   240: invokevirtual   org/apache/logging/log4j/core/LoggerContext.updateLoggers:()V
        //   243: invokestatic    ru/excalibur/launcher/Launcher.k:()Lru/excalibur/launcher/Launcher;
        //   246: invokevirtual   ru/excalibur/launcher/Launcher.k:()Lru/excalibur/launcher/j/B;
        //   249: dup            
        //   250: astore_2       
        //   251: invokevirtual   ru/excalibur/launcher/j/B.k:()V
        //   254: invokestatic    ru/excalibur/launcher/k/d.k:()Lru/excalibur/launcher/k/d;
        //   257: astore_3       
        //   258: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   261: ldc_w           "\u001eZ/B(Y<[t"
        //   264: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   267: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   270: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   273: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   276: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   279: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   282: ldc_w           "\u0010ot&C?\\.Iu"
        //   285: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   288: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   291: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   294: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   297: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   300: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   303: new             Ljava/lang/StringBuilder;
        //   306: dup            
        //   307: invokespecial   java/lang/StringBuilder.<init>:()V
        //   310: iconst_0       
        //   311: ldc_w           "\u0016n\u0016n\u0016nd+E!Z;B'Y \fn"
        //   314: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   317: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   320: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   323: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   326: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   329: invokestatic    ru/excalibur/launcher/j/L.g:()I
        //   332: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   335: ldc_w           "7"
        //   338: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   341: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   344: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   347: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   350: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   353: invokestatic    ru/excalibur/launcher/j/L.a:()I
        //   356: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   359: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   362: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   365: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   368: new             Ljava/lang/StringBuilder;
        //   371: dup            
        //   372: invokespecial   java/lang/StringBuilder.<init>:()V
        //   375: iconst_0       
        //   376: ldc_w           "n\u0016n\u0016n\u0016\u001dU/Z+\fn"
        //   379: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   382: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   385: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   388: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   391: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   394: aload_2        
        //   395: invokevirtual   ru/excalibur/launcher/j/B.a:()I
        //   398: ifne            423
        //   401: ldc_w           "Q:D "
        //   404: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   407: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   410: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   413: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   416: goto            459
        //   419: nop            
        //   420: nop            
        //   421: nop            
        //   422: athrow         
        //   423: new             Ljava/lang/StringBuilder;
        //   426: dup            
        //   427: invokespecial   java/lang/StringBuilder.<init>:()V
        //   430: iconst_0       
        //   431: ldc_w           "6"
        //   434: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   437: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   440: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   443: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   446: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   449: aload_2        
        //   450: invokevirtual   ru/excalibur/launcher/j/B.a:()I
        //   453: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   456: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   459: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   462: ldc_w           "o\u0018\"Y!\noH~\u001co].Hu\u00107"
        //   465: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   468: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   471: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   474: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   477: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   480: aload_2        
        //   481: invokevirtual   ru/excalibur/launcher/j/B.k:()I
        //   484: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   487: ldc_w           "g"
        //   490: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   493: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   496: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   499: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   502: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   505: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   508: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   511: new             Ljava/util/ArrayList;
        //   514: dup            
        //   515: invokespecial   java/util/ArrayList.<init>:()V
        //   518: astore          4
        //   520: aload_2        
        //   521: invokevirtual   ru/excalibur/launcher/j/B.k:()Lru/excalibur/launcher/f/L;
        //   524: astore_2       
        //   525: aload           4
        //   527: aload_2        
        //   528: invokevirtual   ru/excalibur/launcher/f/L.a:()Ljava/lang/String;
        //   531: invokeinterface java/util/List.add:(Ljava/lang/Object;)Z
        //   536: pop            
        //   537: aload_2        
        //   538: instanceof      Lru/excalibur/launcher/f/B;
        //   541: ifeq            561
        //   544: aload_2        
        //   545: checkcast       Lru/excalibur/launcher/f/B;
        //   548: invokevirtual   ru/excalibur/launcher/f/B.k:()Lru/excalibur/launcher/f/L;
        //   551: astore_2       
        //   552: aload           4
        //   554: goto            527
        //   557: nop            
        //   558: nop            
        //   559: nop            
        //   560: athrow         
        //   561: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   564: ldc_w           "o\u0010o\u0010o\u0010\u001cD6\\*Cu"
        //   567: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   570: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   573: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   576: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   579: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   582: aload           4
        //   584: invokeinterface java/util/List.size:()I
        //   589: iconst_1       
        //   590: dup            
        //   591: dup            
        //   592: pop2           
        //   593: isub           
        //   594: dup            
        //   595: istore_2       
        //   596: iflt            673
        //   599: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   602: new             Ljava/lang/StringBuilder;
        //   605: dup            
        //   606: invokespecial   java/lang/StringBuilder.<init>:()V
        //   609: iconst_0       
        //   610: ldc_w           "n\u0016n\u0016n\u0016n\u0016n\u0016c\u0016l"
        //   613: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   616: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   619: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   622: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   625: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   628: aload           4
        //   630: iload_2        
        //   631: invokeinterface java/util/List.get:(I)Ljava/lang/Object;
        //   636: checkcast       Ljava/lang/String;
        //   639: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   642: iinc            2, -1
        //   645: ldc_w           "m"
        //   648: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   651: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   654: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   657: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   660: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   663: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   666: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   669: iload_2        
        //   670: goto            596
        //   673: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   676: new             Ljava/lang/StringBuilder;
        //   679: dup            
        //   680: invokespecial   java/lang/StringBuilder.<init>:()V
        //   683: iconst_0       
        //   684: ldc_w           "\u0016ny\u001d\fn"
        //   687: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   690: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   693: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   696: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   699: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   702: aload_3        
        //   703: invokevirtual   ru/excalibur/launcher/k/d.k:()Lru/excalibur/launcher/k/f;
        //   706: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   709: ldc_w           "\u0010g"
        //   712: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   715: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   718: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   721: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   724: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   727: ldc_w           "!E`X/[+"
        //   730: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   733: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   736: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   739: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   742: invokestatic    java/lang/System.getProperty:(Ljava/lang/String;)Ljava/lang/String;
        //   745: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   748: ldc_w           "f"
        //   751: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   754: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   757: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   760: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   763: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   766: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   769: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   772: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   775: new             Ljava/lang/StringBuilder;
        //   778: dup            
        //   779: invokespecial   java/lang/StringBuilder.<init>:()V
        //   782: iconst_0       
        //   783: ldc_w           "\u0016nw<U&\fn"
        //   786: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   789: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   792: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   795: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   798: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   801: aload_3        
        //   802: invokevirtual   ru/excalibur/launcher/k/d.k:()Lru/excalibur/launcher/k/M;
        //   805: invokevirtual   ru/excalibur/launcher/k/M.name:()Ljava/lang/String;
        //   808: invokevirtual   java/lang/String.toLowerCase:()Ljava/lang/String;
        //   811: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   814: ldc_w           "\u0010g"
        //   817: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   820: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   823: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   826: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   829: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   832: ldc_w           "!E`W<U&"
        //   835: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   838: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   841: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   844: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   847: invokestatic    java/lang/System.getProperty:(Ljava/lang/String;)Ljava/lang/String;
        //   850: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   853: ldc_w           "f"
        //   856: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   859: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   862: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   865: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   868: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   871: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   874: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   877: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   880: new             Ljava/lang/StringBuilder;
        //   883: dup            
        //   884: invokespecial   java/lang/StringBuilder.<init>:()V
        //   887: iconst_0       
        //   888: ldc_w           "\u0016nb!B/Zn[+[!D7\fn"
        //   891: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   894: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   897: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   900: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   903: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   906: aload_3        
        //   907: invokevirtual   ru/excalibur/launcher/k/d.a:()I
        //   910: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   913: ldc_w           "]-"
        //   916: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   919: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   922: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   925: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   928: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   931: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   934: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   937: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   940: new             Ljava/lang/StringBuilder;
        //   943: dup            
        //   944: invokespecial   java/lang/StringBuilder.<init>:()V
        //   947: iconst_0       
        //   948: ldc_w           "\u0016nw\"Z!A+Rn[+[!D7\fn"
        //   951: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   954: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   957: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   960: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   963: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   966: aload_3        
        //   967: invokevirtual   ru/excalibur/launcher/k/d.k:()I
        //   970: invokevirtual   java/lang/StringBuilder.append:(I)Ljava/lang/StringBuilder;
        //   973: ldc_w           "]-"
        //   976: invokestatic    ru/excalibur/launcher/f/c/c/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   979: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   982: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   985: invokestatic    c/f/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   988: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   991: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   994: invokevirtual   org/apache/log4j/Logger.info:(Ljava/lang/Object;)V
        //   997: new             Lru/excalibur/launcher/f/h/f/f/C;
        //  1000: dup            
        //  1001: invokespecial   ru/excalibur/launcher/f/h/f/f/C.<init>:()V
        //  1004: astore_2       
        //  1005: invokestatic    ru/excalibur/launcher/c/G.a:()Lru/excalibur/launcher/c/G;
        //  1008: invokestatic    ru/excalibur/launcher/c/f/h.k:(Lru/excalibur/launcher/c/G;)Lru/excalibur/launcher/c/G;
        //  1011: aload_2        
        //  1012: invokevirtual   ru/excalibur/launcher/f/h/f/f/C.k:()Lru/excalibur/launcher/f/h/f/f/i;
        //  1015: invokevirtual   ru/excalibur/launcher/c/G.k:(Lru/excalibur/launcher/c/l;)Lru/excalibur/launcher/c/G;
        //  1018: invokevirtual   ru/excalibur/launcher/c/G.k:()V
        //  1021: getstatic       ru/excalibur/launcher/Launcher.A:Lru/excalibur/launcher/Launcher;
        //  1024: invokevirtual   ru/excalibur/launcher/Launcher.k:()Lru/excalibur/launcher/f/c/f;
        //  1027: aload_2        
        //  1028: iconst_1       
        //  1029: dup            
        //  1030: dup            
        //  1031: pop2           
        //  1032: invokestatic    ru/excalibur/launcher/f/c/t.k:(Ljavax/swing/JFrame;Ljava/awt/Container;Z)Lru/excalibur/launcher/f/c/t;
        //  1035: astore_2       
        //  1036: iconst_1       
        //  1037: aload_2        
        //  1038: dup_x1         
        //  1039: new             Ljava/awt/Rectangle;
        //  1042: aload_2        
        //  1043: dup            
        //  1044: pop2           
        //  1045: dup            
        //  1046: iconst_0       
        //  1047: iconst_1       
        //  1048: dup            
        //  1049: pop2           
        //  1050: iconst_0       
        //  1051: iconst_1       
        //  1052: dup            
        //  1053: pop2           
        //  1054: invokestatic    ru/excalibur/launcher/j/L.g:()I
        //  1057: invokestatic    ru/excalibur/launcher/j/L.a:()I
        //  1060: invokespecial   java/awt/Rectangle.<init>:(IIII)V
        //  1063: aload_2        
        //  1064: invokevirtual   ru/excalibur/launcher/f/c/t.getBounds:()Ljava/awt/Rectangle;
        //  1067: invokestatic    ru/excalibur/launcher/f/c/f.k:(Ljava/awt/Rectangle;Ljava/awt/Rectangle;)Ljava/awt/Rectangle;
        //  1070: invokevirtual   ru/excalibur/launcher/f/c/t.setBounds:(Ljava/awt/Rectangle;)V
        //  1073: iconst_1       
        //  1074: dup            
        //  1075: pop2           
        //  1076: invokevirtual   ru/excalibur/launcher/f/c/t.setVisible:(Z)V
        //  1079: return         
        //  1080: astore_1       
        //  1081: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //  1084: ldc_w           "w>F\"_-W:_!XnQ+BnC ^/X*Z+RnS6U+F:_!Xt"
        //  1087: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //  1090: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //  1093: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //  1096: invokestatic    ru/excalibur/launcher/f/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //  1099: aload_1        
        //  1100: invokevirtual   org/apache/log4j/Logger.error:(Ljava/lang/Object;Ljava/lang/Throwable;)V
        //  1103: return         
        //    StackMapTable: 00 09 FF 01 A3 00 00 00 01 07 00 33 FF 00 03 00 04 07 01 C5 07 00 D0 07 01 1D 07 00 1C 00 02 07 00 A1 07 01 27 FF 00 23 00 04 07 01 C5 07 00 D0 07 01 1D 07 00 1C 00 03 07 00 A1 07 01 27 07 00 67 FF 00 43 00 05 07 01 C5 07 00 D0 07 00 10 07 00 1C 07 01 4D 00 01 07 01 4D FF 00 1D 00 00 00 01 07 00 33 FF 00 03 00 05 07 01 C5 07 00 D0 07 00 10 07 00 1C 07 01 4D 00 00 FF 00 22 00 05 07 01 C5 07 00 D0 01 07 00 1C 07 01 4D 00 01 01 FB 00 4C FF 01 96 00 01 07 01 C5 00 01 07 00 31
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  0      419    1080   1104   Ljava/lang/Exception;
        //  423    557    1080   1104   Ljava/lang/Exception;
        //  561    1079   1080   1104   Ljava/lang/Exception;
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
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:479)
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
    
    public G a() {
        return this.k;
    }
    
    public g k() {
        return this.J;
    }
    
    public B k() {
        return this.H;
    }
    
    public static Launcher k() {
        return Launcher.A;
    }
    
    public f k() {
        return this.l;
    }
    
    static {
        System.setProperty(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("=s7\u007fu\u007f5y4~2t<")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("\u000fH\u001c1b")))));
        System.setProperty(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("i.tup5ou\u007f5y4~2t<")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("\u000fH\u001c1b")))));
        System.setProperty(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("j)s(wu{7v4m3s?j2")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("<}6o?")))));
        System.setProperty(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("(o541{-{i~u~+s:m:h>")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("<}6o?")))));
        System.setProperty(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("i.tup:l:(?4.s\by:v>")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("k2j")))));
        final ConfigurationBuilder<BuiltConfiguration> configurationBuilder = ConfigurationBuilderFactory.newConfigurationBuilder();
        final AppenderComponentBuilder appender = configurationBuilder.newAppender(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("i/~4o/")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("\u0019s4o5p?")))));
        final ConfigurationBuilder configurationBuilder2 = configurationBuilder;
        configurationBuilder2.add(appender.add(configurationBuilder2.newLayout(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("\u000b{/n>h5V:c4o/"))))).addAttribute(La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("*}.h?n4")))), ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("\u0000??a\u0013Raw6 (i&G{A~v>l>v\u0006 {?6i<?5")))))));
        final AppenderComponentBuilder appender2 = configurationBuilder.newAppender(La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("*n5\u007f?o)")))), ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("\u0018u5i4v>")))));
        final ConfigurationBuilder configurationBuilder3 = configurationBuilder;
        configurationBuilder3.add(appender2.add(configurationBuilder3.newLayout(La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("\n}.h?n4P;e5i."))))).addAttribute(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("+{/n>h5")))), La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("97o=94")))))));
        final RootLoggerComponentBuilder rootLogger = configurationBuilder.newRootLogger(Level.INFO);
        final ConfigurationBuilder configurationBuilder4 = configurationBuilder;
        configurationBuilder4.add(rootLogger.add(configurationBuilder4.newAppenderRef(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("i/~4o/")))))));
        final LoggerComponentBuilder logger = configurationBuilder.newLogger(La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("*n5\u007f?o)")))), Level.ALL);
        final ConfigurationBuilder configurationBuilder5 = configurationBuilder;
        configurationBuilder5.add(logger.add(configurationBuilder5.newAppenderRef(ru.excalibur.launcher.f.f.L.k(c.La.a(ru.excalibur.launcher.k.f.L.g(Yc.b.k("+h4y>i(")))))).addAttribute(La.k(a.a(Sa.k(ru.excalibur.launcher.f.c.c.L.k("}>x3h3j3h#")))), false));
        Configurator.initialize((Configuration)configurationBuilder.build());
        G = LogManager.getRootLogger();
    }
    
    public static Logger k() {
        return Launcher.G;
    }
}
