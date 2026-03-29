// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import java.io.IOException;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.HttpResponse;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import java.nio.charset.StandardCharsets;
import org.apache.http.NameValuePair;
import java.util.List;
import com.google.gson.JsonElement;
import org.apache.http.entity.StringEntity;
import org.apache.http.entity.ContentType;
import org.apache.http.HttpEntity;

public class a
{
    private HttpEntity l;
    private String A;
    private G H = G.A;
    
    public a a(final String a) {
        return this.k(new StringEntity(a, ContentType.TEXT_HTML));
    }
    
    public static a k() {
        return new a();
    }
    
    public a k(final JsonElement a) {
        return this.k(new StringEntity(a.toString(), ContentType.APPLICATION_JSON));
    }
    
    public a k(final G a) {
        if (a != null) {
            this.H = a;
        }
        return this;
    }
    
    public a k(final HttpEntity a) {
        this.l = a;
        return this;
    }
    
    public static String b(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 5 << 1;
        final int n2 = 2 << 3 ^ 0x2;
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
    
    public a k(final List<NameValuePair> a) {
        return this.k(new UrlEncodedFormEntity(a, StandardCharsets.UTF_8));
    }
    
    public a k(final String a) {
        if (a != null && !a.isEmpty()) {
            this.A = a;
        }
        return this;
    }
    
    public HttpResponse k() throws IOException {
        return HttpClientBuilder.create().setDefaultRequestConfig(RequestConfig.custom().setConnectTimeout(10000).setConnectionRequestTimeout(10000).setSocketTimeout(10000).build()).build().execute(this.H.k(this.A, this.l));
    }
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 2 << 1;
        final int n3 = 5 << 3 ^ 0x4;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n;
        final int n3 = 5 << 4 ^ 2 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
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
    
    public static String k(final String a) {
        final int n = 1 << 3;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 5 << 1;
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
}
