// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import com.google.gson.JsonArray;
import java.util.Iterator;
import c.h.f;
import ru.excalibur.launcher.k.L;
import c.M;
import java.util.Map;
import com.google.gson.JsonElement;

final class a extends g<JsonElement>
{
    @Override
    public G k(final JsonElement a, G a) {
        if (a == null) {
            a = new G();
        }
        this.k(a, a.k());
        return a;
    }
    
    private /* synthetic */ void k(final JsonElement a, final j a) {
        if (a.isJsonObject()) {
            final Iterator<Map.Entry<String, JsonElement>> iterator2;
            Iterator<Map.Entry<String, JsonElement>> iterator = iterator2 = a.getAsJsonObject().entrySet().iterator();
            while (iterator.hasNext()) {
                final Map.Entry entry = iterator2.next();
                this.k((JsonElement)entry.getValue(), a.a(((String)entry.getKey()).toUpperCase()));
                iterator = iterator2;
            }
        }
        else if (a.isJsonArray()) {
            final JsonArray asJsonArray = a.getAsJsonArray();
            int j;
            int i = j = 0;
            JsonArray jsonArray = asJsonArray;
            while (i < jsonArray.size()) {
                this.k(asJsonArray.get(j), a.a(f.g(L.k(M.b(a.l.k("\u007f")))) + j));
                i = ++j;
                jsonArray = asJsonArray;
            }
        }
        else if (a.isJsonPrimitive()) {
            a.k(a.getAsString());
        }
    }
}
