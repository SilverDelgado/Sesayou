package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class no0 extends xo0 {
    public final boolean f;
    public final String g;

    public no0(String str, boolean z) {
        str.getClass();
        this.f = z;
        this.g = str.toString();
    }

    @Override // defpackage.xo0
    public final String a() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || no0.class != obj.getClass()) {
            return false;
        }
        no0 no0Var = (no0) obj;
        return this.f == no0Var.f && sm.d(this.g, no0Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + (Boolean.hashCode(this.f) * 31);
    }

    @Override // defpackage.xo0
    public final String toString() {
        boolean z = this.f;
        String str = this.g;
        if (!z) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        n02.a(sb, str);
        return sb.toString();
    }
}
