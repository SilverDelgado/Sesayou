package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yu {
    public final py1 a = new py1();

    public static void b(yu yuVar, od0 od0Var, uq uqVar, zc0 zc0Var, int i) {
        if ((i & 8) != 0) {
            uqVar = null;
        }
        yuVar.a.add(new uq(-1789283891, true, new is0(od0Var, yuVar, uqVar, zc0Var)));
    }

    public final void a(xu xuVar, he0 he0Var, int i) {
        he0Var.X(-798501095);
        int i2 = (he0Var.f(xuVar) ? 4 : 2) | i | (he0Var.f(this) ? 32 : 16);
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            py1 py1Var = this.a;
            int size = py1Var.size();
            for (int i3 = 0; i3 < size; i3++) {
                ((pd0) py1Var.get(i3)).d(xuVar, he0Var, Integer.valueOf(i2 & 14));
            }
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 1, i, this, xuVar);
        }
    }
}
