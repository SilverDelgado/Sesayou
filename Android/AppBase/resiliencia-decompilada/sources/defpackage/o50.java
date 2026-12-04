package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o50 implements aj0 {
    public final boolean f;

    public o50(boolean z) {
        this.f = z;
    }

    @Override // defpackage.aj0
    public final boolean b() {
        return this.f;
    }

    @Override // defpackage.aj0
    public final v61 d() {
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Empty{");
        sb.append(this.f ? "Active" : "New");
        sb.append('}');
        return sb.toString();
    }
}
