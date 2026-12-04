package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gs1 {
    public static final xq1 a = new xq1(4);
    public static final ds1 b = new ds1();
    public static final f10 c = new f10((byte) 1);
    public static final es1 d = new es1();

    public static p01 a(q52 q52Var, ua1 ua1Var, boolean z, boolean z2, f21 f21Var) {
        return new cs1(q52Var, ua1Var, z, z2, f21Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(us1 us1Var, long j, hv hvVar) {
        fs1 fs1Var;
        vl1 vl1Var;
        us1 us1Var2;
        if (hvVar instanceof fs1) {
            fs1Var = (fs1) hvVar;
            int i = fs1Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                fs1Var.l = i - Integer.MIN_VALUE;
            } else {
                fs1Var = new fs1(hvVar);
            }
        } else {
            fs1Var = new fs1(hvVar);
        }
        Object obj = fs1Var.k;
        int i2 = fs1Var.l;
        if (i2 == 0) {
            oa1.s(obj);
            vl1Var = new vl1();
            kg1 kg1Var = new kg1(us1Var, j, vl1Var, (gv) null);
            fs1Var.i = us1Var;
            fs1Var.j = vl1Var;
            fs1Var.l = 1;
            Object objF = us1Var.f(i31.f, kg1Var, fs1Var);
            sw swVar = sw.f;
            if (objF == swVar) {
                return swVar;
            }
            us1Var2 = us1Var;
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            vl1 vl1Var2 = fs1Var.j;
            us1 us1Var3 = fs1Var.i;
            oa1.s(obj);
            vl1Var = vl1Var2;
            us1Var2 = us1Var3;
        }
        return new x71(us1Var2.h(vl1Var.f));
    }
}
