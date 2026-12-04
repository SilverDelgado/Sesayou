package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ck implements k62 {
    public final bk a;
    public final float b;

    public ck(bk bkVar, float f) {
        this.a = bkVar;
        this.b = f;
    }

    @Override // defpackage.k62
    public final float a() {
        return this.b;
    }

    @Override // defpackage.k62
    public final long b() {
        int i = vo.h;
        return vo.g;
    }

    @Override // defpackage.k62
    public final ak c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ck) {
            ck ckVar = (ck) obj;
            if (this.a == ckVar.a && Float.compare(this.b, ckVar.b) == 0) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BrushStyle(value=");
        sb.append(this.a);
        sb.append(", alpha=");
        return hz1.n(sb, this.b, ')');
    }
}
