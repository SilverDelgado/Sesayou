package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class t82 extends u71 {
    public boolean b = false;
    public final /* synthetic */ byte c;
    public final /* synthetic */ u82 d;

    /* JADX WARN: Multi-variable type inference failed */
    public t82(u82 u82Var, int i) {
        this.d = u82Var;
        this.c = i;
    }

    @Override // defpackage.sf2
    public final void a() {
        if (this.b) {
            return;
        }
        this.d.a.setVisibility(this.c);
    }

    @Override // defpackage.u71, defpackage.sf2
    public final void b() {
        this.b = true;
    }

    @Override // defpackage.u71, defpackage.sf2
    public final void c() {
        this.d.a.setVisibility(0);
    }
}
