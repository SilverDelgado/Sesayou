package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ua2 extends fq0 implements kd0 {
    public final /* synthetic */ t90 g;
    public final /* synthetic */ t90 h;
    public final /* synthetic */ rl1 i;
    public final /* synthetic */ int j;
    public final /* synthetic */ qa k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ua2(t90 t90Var, t90 t90Var2, rl1 rl1Var, int i, qa qaVar) {
        super(1);
        this.g = t90Var;
        this.h = t90Var2;
        this.i = rl1Var;
        this.j = i;
        this.k = qaVar;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        lh lhVar = (lh) obj;
        t90 t90Var = this.h;
        if (this.g != ((m90) ((b5) to1.R(t90Var)).getFocusOwner()).f()) {
            return Boolean.TRUE;
        }
        boolean zI = za1.I(this.j, this.k, t90Var, this.i);
        Boolean boolValueOf = Boolean.valueOf(zI);
        if (zI || !lhVar.a()) {
            return boolValueOf;
        }
        return null;
    }
}
