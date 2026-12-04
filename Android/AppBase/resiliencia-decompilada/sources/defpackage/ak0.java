package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ak0 {
    public final f31 a = new f31(new yj0[16]);
    public final jd1 b = u71.m(Boolean.FALSE);
    public long c = Long.MIN_VALUE;
    public final jd1 d = u71.m(Boolean.TRUE);

    public final void a(he0 he0Var, int i) {
        he0Var.X(-318043801);
        int i2 = (he0Var.h(this) ? 4 : 2) | i;
        if (he0Var.O(i2 & 1, (i2 & 3) != 2)) {
            Object objL = he0Var.L();
            wg wgVar = fs.a;
            if (objL == wgVar) {
                objL = u71.m(null);
                he0Var.g0(objL);
            }
            d31 d31Var = (d31) objL;
            if (((Boolean) this.d.getValue()).booleanValue() || ((Boolean) this.b.getValue()).booleanValue()) {
                he0Var.W(-144841960);
                boolean zH = he0Var.h(this);
                Object objL2 = he0Var.L();
                if (zH || objL2 == wgVar) {
                    objL2 = new k30(d31Var, this, (gv) null);
                    he0Var.g0(objL2);
                }
                qk.e((od0) objL2, he0Var, this);
            } else {
                he0Var.W(-151918981);
            }
            he0Var.p(false);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new u7(this, i, (byte) 7);
        }
    }
}
