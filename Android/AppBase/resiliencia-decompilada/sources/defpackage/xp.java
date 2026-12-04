package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xp {
    public final Object a;
    public final ul b;
    public final pd0 c;
    public final Object d;
    public final Throwable e;

    public /* synthetic */ xp(Object obj, ul ulVar, pd0 pd0Var, Throwable th, int i) {
        this(obj, (i & 2) != 0 ? null : ulVar, (i & 4) != 0 ? null : pd0Var, (Object) null, (i & 16) != 0 ? null : th);
    }

    public static xp a(xp xpVar, ul ulVar, Throwable th, int i) {
        Object obj = xpVar.a;
        if ((i & 2) != 0) {
            ulVar = xpVar.b;
        }
        ul ulVar2 = ulVar;
        pd0 pd0Var = xpVar.c;
        Object obj2 = xpVar.d;
        if ((i & 16) != 0) {
            th = xpVar.e;
        }
        return new xp(obj, ulVar2, pd0Var, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xp)) {
            return false;
        }
        xp xpVar = (xp) obj;
        return sm.d(this.a, xpVar.a) && sm.d(this.b, xpVar.b) && sm.d(this.c, xpVar.c) && sm.d(this.d, xpVar.d) && sm.d(this.e, xpVar.e);
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        ul ulVar = this.b;
        int iHashCode2 = (iHashCode + (ulVar == null ? 0 : ulVar.hashCode())) * 31;
        pd0 pd0Var = this.c;
        int iHashCode3 = (iHashCode2 + (pd0Var == null ? 0 : pd0Var.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.e + ')';
    }

    public xp(Object obj, ul ulVar, pd0 pd0Var, Object obj2, Throwable th) {
        this.a = obj;
        this.b = ulVar;
        this.c = pd0Var;
        this.d = obj2;
        this.e = th;
    }
}
