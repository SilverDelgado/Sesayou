package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class s60 implements Runnable, Comparable, t10 {
    private volatile Object _heap;
    public long f;
    public int g = -1;

    public s60(long j) {
        this.f = j;
    }

    @Override // defpackage.t10
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                l50 l50Var = tm0.o;
                if (obj == l50Var) {
                    return;
                }
                t60 t60Var = obj instanceof t60 ? (t60) obj : null;
                if (t60Var != null) {
                    synchronized (t60Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof y72 ? (y72) obj2 : null) != null) {
                            t60Var.c(this.g);
                        }
                    }
                }
                this._heap = l50Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j, t60 t60Var, u60 u60Var) {
        synchronized (this) {
            if (this._heap == tm0.o) {
                return 2;
            }
            synchronized (t60Var) {
                try {
                    s60[] s60VarArr = t60Var.a;
                    s60 s60Var = s60VarArr != null ? s60VarArr[0] : null;
                    int i = u60.o;
                    if (lf.a.getIntVolatile(u60Var, u60.m) != 0) {
                        return 1;
                    }
                    if (s60Var == null) {
                        t60Var.c = j;
                    } else {
                        long j2 = s60Var.f;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        long j3 = t60Var.c;
                        if (j - j3 > 0) {
                            t60Var.c = j;
                        } else {
                            j = j3;
                        }
                    }
                    if (this.f - j < 0) {
                        this.f = j;
                    }
                    t60Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.f - ((s60) obj).f;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final void d(t60 t60Var) {
        if (this._heap != tm0.o) {
            this._heap = t60Var;
        } else {
            dk.i("Failed requirement.");
        }
    }

    public String toString() {
        return "Delayed[nanos=" + this.f + ']';
    }
}
