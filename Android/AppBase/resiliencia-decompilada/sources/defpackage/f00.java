package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f00 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ f00(pf1[] pf1VarArr, hp1 hp1Var, int i, int[] iArr) {
        this.f = (byte) 2;
        this.h = pf1VarArr;
        this.i = hp1Var;
        this.g = i;
        this.j = iArr;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        int i = 0;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.j;
        int i2 = this.g;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                cm0 cm0Var = (cm0) obj3;
                m21 m21Var = (m21) obj2;
                if (obj == ((h00) obj4)) {
                    dk.t("A derived state calculation cannot read itself");
                    return null;
                }
                if (obj instanceof c02) {
                    int i3 = cm0Var.a - i2;
                    int iD = m21Var.d(obj);
                    m21Var.g(Math.min(i3, iD >= 0 ? m21Var.c[iD] : Integer.MAX_VALUE), obj);
                }
                return nc2Var;
            case 1:
                tg0 tg0Var = (tg0) obj4;
                ez0 ez0Var = (ez0) obj3;
                pf1 pf1Var = (pf1) obj2;
                of1 of1Var = (of1) obj;
                int i4 = tg0Var.b;
                r52 r52Var = tg0Var.a;
                h92 h92Var = tg0Var.c;
                x62 x62Var = (x62) tg0Var.d.a();
                r52Var.a(ua1.g, u71.l(of1Var, i4, h92Var, x62Var != null ? x62Var.a : null, ez0Var.getLayoutDirection() == mq0.g, pf1Var.f), i2, pf1Var.f);
                of1.j(of1Var, pf1Var, Math.round(-r52Var.a.g()), 0);
                return nc2Var;
            default:
                pf1[] pf1VarArr = (pf1[]) obj4;
                hp1 hp1Var = (hp1) obj3;
                int[] iArr = (int[]) obj2;
                of1 of1Var2 = (of1) obj;
                int length = pf1VarArr.length;
                int i5 = 0;
                while (i < length) {
                    pf1 pf1Var2 = pf1VarArr[i];
                    pf1Var2.getClass();
                    pf1Var2.j();
                    of1.h(of1Var2, pf1Var2, iArr[i5], hp1Var.b.a(pf1Var2.g, i2));
                    i++;
                    i5++;
                }
                return nc2Var;
        }
    }

    public /* synthetic */ f00(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.f = b;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
        this.g = i;
    }
}
