package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class rg1 {
    public static final k40 a = new k40(ws.r, (byte) 1);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void a(vt0 vt0Var, m7 m7Var, hv hvVar) {
        pg1 pg1Var;
        if (hvVar instanceof pg1) {
            pg1Var = (pg1) hvVar;
            int i = pg1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                pg1Var.j = i - Integer.MIN_VALUE;
            } else {
                pg1Var = new pg1(hvVar);
            }
        } else {
            pg1Var = new pg1(hvVar);
        }
        Object obj = pg1Var.i;
        int i2 = pg1Var.j;
        if (i2 != 0) {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return;
            } else {
                oa1.s(obj);
                dk.d();
                return;
            }
        }
        oa1.s(obj);
        if (!vt0Var.f.s) {
            dk.i("establishTextInputSession called from an unattached node");
            return;
        }
        pb1 pb1VarR = to1.R(vt0Var);
        xe1 xe1Var = (xe1) to1.Q(vt0Var).F;
        xe1Var.getClass();
        if (p5.T(xe1Var, a) != null) {
            h81.m();
        } else {
            pg1Var.j = 1;
            b(pb1VarR, m7Var, pg1Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final void b(pb1 pb1Var, od0 od0Var, hv hvVar) {
        qg1 qg1Var;
        if (hvVar instanceof qg1) {
            qg1Var = (qg1) hvVar;
            int i = qg1Var.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg1Var.j = i - Integer.MIN_VALUE;
            } else {
                qg1Var = new qg1(hvVar);
            }
        } else {
            qg1Var = new qg1(hvVar);
        }
        Object obj = qg1Var.i;
        int i2 = qg1Var.j;
        if (i2 == 0) {
            oa1.s(obj);
            qg1Var.j = 1;
            ((b5) pb1Var).I(od0Var, qg1Var);
        } else if (i2 == 1) {
            oa1.s(obj);
            dk.d();
        } else if (i2 != 2) {
            dk.t("call to 'resume' before 'invoke' with coroutine");
        } else {
            oa1.s(obj);
            dk.d();
        }
    }
}
