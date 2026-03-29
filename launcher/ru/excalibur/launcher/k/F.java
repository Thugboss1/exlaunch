// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.HttpEntity;

enum F
{
    F(final String a, final int a2) {
    }
    
    @Override
    public HttpGet k(final String a, final HttpEntity a) {
        return new HttpGet(a);
    }
}
