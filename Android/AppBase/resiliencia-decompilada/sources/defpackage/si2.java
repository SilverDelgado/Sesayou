package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class si2 implements tu0, xd0 {
    public final /* synthetic */ ns a;

    public si2(ns nsVar) {
        this.a = nsVar;
    }

    @Override // defpackage.xd0
    public final wd0 b() {
        return new zd0(1, this.a, ns.class, "scheduleFrameEndCallback", "scheduleFrameEndCallback(Lkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/CancellationHandle;", 0);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof tu0) && (obj instanceof xd0)) {
            return b().equals(((xd0) obj).b());
        }
        return false;
    }

    public final int hashCode() {
        return b().hashCode();
    }
}
