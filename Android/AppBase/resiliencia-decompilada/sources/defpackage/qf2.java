package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qf2 extends u71 {
    public boolean b = false;
    public int c = 0;
    public final /* synthetic */ rf2 d;

    public qf2(rf2 rf2Var) {
        this.d = rf2Var;
    }

    @Override // defpackage.sf2
    public final void a() {
        int i = this.c + 1;
        this.c = i;
        rf2 rf2Var = this.d;
        if (i == rf2Var.a.size()) {
            sf2 sf2Var = rf2Var.d;
            if (sf2Var != null) {
                sf2Var.a();
            }
            this.c = 0;
            this.b = false;
            rf2Var.e = false;
        }
    }

    @Override // defpackage.u71, defpackage.sf2
    public final void c() {
        if (this.b) {
            return;
        }
        this.b = true;
        sf2 sf2Var = this.d.d;
        if (sf2Var != null) {
            sf2Var.c();
        }
    }
}
