package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k7 extends zd0 implements kd0 {
    public final /* synthetic */ vt0 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(vt0 vt0Var) {
        super(1, tm0.class, "localToScreen", "startInput$localToScreen(Landroidx/compose/foundation/text/input/internal/LegacyPlatformTextInputServiceAdapter$LegacyPlatformTextInputNode;[F)V", 0);
        this.m = vt0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        float[] fArr = ((wy0) obj).a;
        lq0 lq0Var = (lq0) this.m.w.getValue();
        if (lq0Var != null) {
            if (!lq0Var.B()) {
                lq0Var = null;
            }
            if (lq0Var != null) {
                lq0Var.D(fArr);
            }
        }
        return nc2.a;
    }
}
