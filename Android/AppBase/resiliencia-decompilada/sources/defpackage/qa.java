package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qa extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qa(Object obj, Object obj2, Object obj3, byte b) {
        super(1);
        this.g = b;
        this.h = obj;
        this.i = obj2;
        this.j = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        boolean zBooleanValue = false;
        Object[] objArr = 0;
        g92 g92Var = null;
        Object obj2 = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        switch (b) {
            case 0:
                return new pa((py1) obj4, obj3, (db) obj2, objArr == true ? 1 : 0);
            case 1:
                aa2 aa2Var = (aa2) obj;
                o20 o20Var = (o20) aa2Var;
                if (!((p6) ((b5) to1.R((o20) obj3)).getDragAndDropManager()).b.contains(o20Var) || !sm.l(o20Var, np0.x((p1) obj2))) {
                    return z92.f;
                }
                ((yl1) obj4).f = aa2Var;
                return z92.h;
            case 2:
                yn1 yn1Var = (yn1) obj;
                wz1 wz1Var = (wz1) obj3;
                wz1 wz1Var2 = (wz1) obj4;
                yn1Var.c(wz1Var2 != null ? ((Number) wz1Var2.getValue()).floatValue() : 1.0f);
                yn1Var.h(wz1Var != null ? ((Number) wz1Var.getValue()).floatValue() : 1.0f);
                yn1Var.i(wz1Var != null ? ((Number) wz1Var.getValue()).floatValue() : 1.0f);
                wz1 wz1Var3 = (wz1) obj2;
                yn1Var.n(wz1Var3 != null ? ((g92) wz1Var3.getValue()).a : g92.b);
                return nc2.a;
            case 3:
                s92 s92Var = ((h60) obj3).a;
                d70 d70Var = (d70) obj2;
                int iOrdinal = ((y50) obj).ordinal();
                if (iOrdinal == 0) {
                    gr1 gr1Var = s92Var.b;
                    if (gr1Var != null) {
                        g92Var = new g92(gr1Var.b);
                    } else {
                        gr1 gr1Var2 = d70Var.a.b;
                        if (gr1Var2 != null) {
                            g92Var = new g92(gr1Var2.b);
                        }
                    }
                } else if (iOrdinal == 1) {
                    g92Var = (g92) obj4;
                } else {
                    if (iOrdinal != 2) {
                        dk.n();
                        return null;
                    }
                    gr1 gr1Var3 = d70Var.a.b;
                    if (gr1Var3 != null) {
                        g92Var = new g92(gr1Var3.b);
                    } else {
                        gr1 gr1Var4 = s92Var.b;
                        if (gr1Var4 != null) {
                            g92Var = new g92(gr1Var4.b);
                        }
                    }
                }
                return new g92(g92Var != null ? g92Var.a : g92.b);
            default:
                t90 t90Var = (t90) obj;
                if (!sm.d(t90Var, (t90) obj4)) {
                    if (sm.d(t90Var, ((m90) obj3).c)) {
                        dk.t("Focus search landed at the root.");
                        return null;
                    }
                    zBooleanValue = ((Boolean) ((kd0) obj2).k(t90Var)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
        }
    }
}
