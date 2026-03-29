// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.HttpEntity;

enum C
{
    @Override
    public HttpPost k(final String a, final HttpEntity a) {
        final HttpPost httpPost = new HttpPost(a);
        httpPost.setEntity(a);
        return httpPost;
    }
    
    C(final String a, final int a2) {
    }
}
