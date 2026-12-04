package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rb1 extends fq0 implements kd0 {
    public static final rb1 h;
    public static final rb1 i;
    public static final rb1 j;
    public static final rb1 k;
    public static final rb1 l;
    public static final rb1 m;
    public static final rb1 n;
    public static final rb1 o;
    public static final rb1 p;
    public static final rb1 q;
    public static final rb1 r;
    public static final rb1 s;
    public static final rb1 t;
    public final /* synthetic */ byte g;

    static {
        int i2 = 1;
        h = new rb1(i2, (byte) 0);
        i = new rb1(i2, (byte) 1);
        j = new rb1(i2, (byte) 2);
        k = new rb1(i2, (byte) 3);
        l = new rb1(i2, (byte) 4);
        m = new rb1(i2, (byte) 5);
        n = new rb1(i2, (byte) 6);
        o = new rb1(i2, (byte) 7);
        p = new rb1(i2, (byte) 8);
        q = new rb1(i2, (byte) 9);
        r = new rb1(i2, (byte) 10);
        s = new rb1(i2, (byte) 11);
        t = new rb1(i2, (byte) 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb1(int i2) {
        super(1);
        this.g = (byte) 13;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                dr0 dr0Var = (dr0) obj;
                if (dr0Var.H()) {
                    dr0Var.S(false);
                }
                return nc2Var;
            case 1:
                dr0 dr0Var2 = (dr0) obj;
                if (dr0Var2.H()) {
                    dr0.T(dr0Var2, false, 7);
                }
                return nc2Var;
            case 2:
                dr0 dr0Var3 = (dr0) obj;
                if (dr0Var3.H()) {
                    dr0.V(dr0Var3, false, 7);
                }
                return nc2Var;
            case 3:
                dr0 dr0Var4 = (dr0) obj;
                if (dr0Var4.H()) {
                    dr0Var4.F();
                }
                return nc2Var;
            case 4:
                return nc2Var;
            case 5:
                di1 di1Var = (di1) obj;
                if (di1Var.isAttachedToWindow()) {
                    di1Var.r();
                }
                return nc2Var;
            case 6:
                return nc2Var;
            case 7:
                return Integer.valueOf(((pr1) obj).b);
            case EstadoUi.Error.$stable /* 8 */:
                bm0 bm0Var = ((pr1) obj).c;
                return Integer.valueOf(bm0Var.d - bm0Var.b);
            case 9:
                return nc2Var;
            case 10:
                int i2 = ((vi0) obj).a;
                return nc2Var;
            case 11:
                return nc2Var;
            case 12:
                int i3 = ((vi0) obj).a;
                return nc2Var;
            case 13:
                return Boolean.valueOf(((t90) obj).E0());
            case 14:
                ((wg0) obj).getClass();
                return Boolean.TRUE;
            default:
                zu1.b((bv1) obj);
                return nc2Var;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb1(int i2, byte b) {
        super(i2);
        this.g = b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ rb1(Object obj, byte b) {
        super(1);
        this.g = b;
    }
}
