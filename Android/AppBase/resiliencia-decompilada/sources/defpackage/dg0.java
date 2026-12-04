package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dg0 {
    public static final el d;
    public static final el e;
    public static final el f;
    public static final el g;
    public static final el h;
    public static final el i;
    public final el a;
    public final el b;
    public final int c;

    static {
        el elVar = el.i;
        d = wg.f(":");
        e = wg.f(":status");
        f = wg.f(":method");
        g = wg.f(":path");
        h = wg.f(":scheme");
        i = wg.f(":authority");
    }

    public dg0(el elVar, el elVar2) {
        elVar.getClass();
        elVar2.getClass();
        this.a = elVar;
        this.b = elVar2;
        this.c = elVar2.a() + elVar.a() + 32;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dg0)) {
            return false;
        }
        dg0 dg0Var = (dg0) obj;
        return sm.d(this.a, dg0Var.a) && sm.d(this.b, dg0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return this.a.h() + ": " + this.b.h();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dg0(String str, String str2) {
        this(wg.f(str), wg.f(str2));
        str.getClass();
        str2.getClass();
        el elVar = el.i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public dg0(el elVar, String str) {
        this(elVar, wg.f(str));
        elVar.getClass();
        str.getClass();
        el elVar2 = el.i;
    }
}
