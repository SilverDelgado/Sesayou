package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ow1 {
    public static final k40 a = new k40(new v31((byte) 10), (byte) 1);

    public static final jw1 a(lw1 lw1Var, he0 he0Var) {
        nw1 nw1Var = (nw1) he0Var.j(a);
        switch (lw1Var.ordinal()) {
            case 0:
                return nw1Var.h;
            case 1:
                return nw1Var.e;
            case 2:
                return nw1Var.g;
            case 3:
                return b(nw1Var.e);
            case 4:
                return nw1Var.a;
            case 5:
                return b(nw1Var.a);
            case 6:
                return bp1.a;
            case 7:
                return nw1Var.d;
            case EstadoUi.Error.$stable /* 8 */:
                ap1 ap1Var = nw1Var.d;
                i20 i20Var = kw1.i;
                return ap1.b(ap1Var, i20Var, null, null, i20Var, 6);
            case 9:
                return nw1Var.f;
            case 10:
                ap1 ap1Var2 = nw1Var.d;
                i20 i20Var2 = kw1.i;
                return ap1.b(ap1Var2, null, i20Var2, i20Var2, null, 9);
            case 11:
                return b(nw1Var.d);
            case 12:
                return nw1Var.c;
            case 13:
                return sm.j;
            case 14:
                return nw1Var.b;
            default:
                dk.n();
                return null;
        }
    }

    public static ap1 b(ap1 ap1Var) {
        i20 i20Var = kw1.i;
        return ap1.b(ap1Var, null, null, i20Var, i20Var, 3);
    }
}
