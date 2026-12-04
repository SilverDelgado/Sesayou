package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wb {
    public final Object a;
    public final int b;
    public final int c;
    public final String d;

    public wb(int i, int i2, Object obj, String str) {
        this.a = obj;
        this.b = i;
        this.c = i2;
        this.d = str;
        if (i <= i2) {
            return;
        }
        lk0.a("Reversed range is not supported");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wb)) {
            return false;
        }
        wb wbVar = (wb) obj;
        return sm.d(this.a, wbVar.a) && this.b == wbVar.b && this.c == wbVar.c && sm.d(this.d, wbVar.d);
    }

    public final int hashCode() {
        Object obj = this.a;
        return this.d.hashCode() + hz1.c(this.c, hz1.c(this.b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.a + ", start=" + this.b + ", end=" + this.c + ", tag=" + this.d + ')';
    }

    public wb(int i, int i2, Object obj) {
        this(i, i2, obj, "");
    }
}
