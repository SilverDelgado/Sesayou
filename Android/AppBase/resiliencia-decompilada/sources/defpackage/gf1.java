package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gf1 extends q0 implements Set, Collection, cp0 {
    public static final gf1 i;
    public final Object f;
    public final Object g;
    public final ye1 h;

    static {
        o3 o3Var = o3.Q;
        i = new gf1(o3Var, o3Var, ye1.h);
    }

    public gf1(Object obj, Object obj2, ye1 ye1Var) {
        this.f = obj;
        this.g = obj2;
        this.h = ye1Var;
    }

    @Override // defpackage.r
    public final int a() {
        return this.h.g;
    }

    @Override // defpackage.r, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.h.containsKey(obj);
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new oe0(this.f, this.h);
    }
}
