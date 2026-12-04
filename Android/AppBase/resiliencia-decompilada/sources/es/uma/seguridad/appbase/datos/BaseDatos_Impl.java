package es.uma.seguridad.appbase.datos;

import defpackage.bm1;
import defpackage.dn0;
import defpackage.t50;
import defpackage.u22;
import defpackage.uo1;
import defpackage.v8;
import defpackage.w40;
import defpackage.xg;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class BaseDatos_Impl extends BaseDatos {
    public final u22 m = new u22(new v8((Object) this, (byte) 4));

    @Override // defpackage.so1
    public final List a(LinkedHashMap linkedHashMap) {
        return new ArrayList();
    }

    @Override // defpackage.so1
    public final dn0 b() {
        return new dn0(this, new LinkedHashMap(), new LinkedHashMap(), "elementos");
    }

    @Override // defpackage.so1
    public final uo1 c() {
        return new xg(this);
    }

    @Override // defpackage.so1
    public final Set e() {
        return new LinkedHashSet();
    }

    @Override // defpackage.so1
    public final LinkedHashMap f() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(bm1.a(w40.class), t50.f);
        return linkedHashMap;
    }

    @Override // es.uma.seguridad.appbase.datos.BaseDatos
    public final w40 k() {
        return (w40) this.m.getValue();
    }
}
