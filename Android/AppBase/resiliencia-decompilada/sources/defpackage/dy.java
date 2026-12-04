package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class dy extends o01 implements v30 {
    public final f21 t;
    public boolean u;
    public boolean v;
    public boolean w;

    public dy(f21 f21Var) {
        this.t = f21Var;
    }

    @Override // defpackage.v30
    public final void M(fr0 fr0Var) {
        fr0Var.a();
        hm hmVar = fr0Var.f;
        if (this.u) {
            w30.E(fr0Var, vo.b(0.3f, vo.b), hmVar.d(), 122);
        } else if (this.v || this.w) {
            w30.E(fr0Var, vo.b(0.1f, vo.b), hmVar.d(), 122);
        }
    }

    @Override // defpackage.o01
    public final void w0() {
        wi2.v(s0(), null, new cy((Object) this, (gv) null, (byte) 0), 3);
    }
}
