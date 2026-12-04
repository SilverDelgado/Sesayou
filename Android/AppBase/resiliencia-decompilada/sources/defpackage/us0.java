package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class us0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ xs0 g;

    public /* synthetic */ us0(xs0 xs0Var, byte b) {
        this.f = b;
        this.g = xs0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        xs0 xs0Var = this.g;
        switch (b) {
            case 0:
                bt0 bt0Var = (bt0) xs0Var.t.a();
                int iC = bt0Var.c();
                int i = 0;
                while (i < iC) {
                    if (bt0Var.d(i).equals(obj)) {
                        return Integer.valueOf(i);
                    }
                    i++;
                }
                i = -1;
                return Integer.valueOf(i);
            default:
                int iIntValue = ((Integer) obj).intValue();
                bt0 bt0Var2 = (bt0) xs0Var.t.a();
                if (iIntValue < 0 || iIntValue >= bt0Var2.c()) {
                    StringBuilder sbQ = hz1.q(iIntValue, "Can't scroll to index ", ", it is out of bounds [0, ");
                    sbQ.append(bt0Var2.c());
                    sbQ.append(')');
                    nk0.a(sbQ.toString());
                }
                wi2.v(xs0Var.s0(), null, new ws0(xs0Var, iIntValue, null), 3);
                return Boolean.TRUE;
        }
    }
}
