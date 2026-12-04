package defpackage;

import es.uma.seguridad.appbase.datos.BaseDatos_Impl;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dn0 {
    public final BaseDatos_Impl a;
    public final oa2 b;
    public final LinkedHashMap c;
    public final ReentrantLock d;
    public final z2 e;
    public final z2 f;
    public final Object g;

    public dn0(BaseDatos_Impl baseDatos_Impl, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, String... strArr) {
        this.a = baseDatos_Impl;
        oa2 oa2Var = new oa2(baseDatos_Impl, linkedHashMap, linkedHashMap2, strArr, baseDatos_Impl.j, new j(1, this, dn0.class, "notifyInvalidatedObservers", "notifyInvalidatedObservers(Ljava/util/Set;)V", 0, (byte) 1));
        this.b = oa2Var;
        this.c = new LinkedHashMap();
        this.d = new ReentrantLock();
        new AtomicInteger(0);
        this.e = new z2(this, (byte) 16);
        this.f = new z2(this, (byte) 17);
        Collections.newSetFromMap(new IdentityHashMap()).getClass();
        this.g = new Object();
        oa2Var.j = new v8((Object) this, (byte) 13);
    }
}
