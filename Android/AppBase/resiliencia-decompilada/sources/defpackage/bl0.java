package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl0 extends o01 implements aa2 {
    public og2 t;
    public og2 u;

    public bl0() {
        a80 a80Var = wi2.r;
        this.t = a80Var;
        this.u = a80Var;
    }

    public abstract og2 E0(og2 og2Var);

    public void F0() {
        this.u = E0(this.t);
        qa1.n(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new al0(this, (byte) 0));
    }

    @Override // defpackage.aa2
    public final Object p() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    @Override // defpackage.o01
    public final void w0() {
        qa1.l(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new al0(this, (byte) 1));
        F0();
    }

    @Override // defpackage.o01
    public final void x0() {
        this.u = this.t;
        qa1.n(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new al0(this, (byte) 0));
    }

    @Override // defpackage.o01
    public final void y0() {
        this.t = wi2.r;
    }
}
