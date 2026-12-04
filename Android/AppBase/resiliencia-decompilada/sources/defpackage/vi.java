package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vi extends oz implements ru1 {
    public ri v;
    public float w;
    public xy1 x;
    public jw1 y;
    public final gl z;

    public vi(float f, xy1 xy1Var, jw1 jw1Var) {
        this.w = f;
        this.x = xy1Var;
        this.y = jw1Var;
        gl glVar = new gl(new hl(), new q(this, (byte) 5));
        E0(glVar);
        this.z = glVar;
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        zu1.c(bv1Var, this.y);
    }

    @Override // defpackage.ru1
    public final boolean i() {
        return false;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }
}
