package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class b60 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ h60 h;
    public final /* synthetic */ d70 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b60(h60 h60Var, d70 d70Var, byte b) {
        super(1);
        this.g = b;
        this.h = h60Var;
        this.i = d70Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        y50 y50Var = y50.h;
        y50 y50Var2 = y50.g;
        y50 y50Var3 = y50.f;
        float f = 1.0f;
        h60 h60Var = this.h;
        d70 d70Var = this.i;
        switch (b) {
            case 0:
                n92 n92Var = (n92) obj;
                if (n92Var.b(y50Var3, y50Var2)) {
                    h70 h70Var = h60Var.a.a;
                    return h70Var != null ? h70Var.a : d60.b;
                }
                if (!n92Var.b(y50Var2, y50Var)) {
                    return d60.b;
                }
                h70 h70Var2 = d70Var.a.a;
                return h70Var2 != null ? h70Var2.a : d60.b;
            case 1:
                int iOrdinal = ((y50) obj).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            dk.n();
                            return null;
                        }
                        if (d70Var.a.a != null) {
                            f = 0.0f;
                        }
                    }
                } else if (h60Var.a.a != null) {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 2:
                n92 n92Var2 = (n92) obj;
                if (n92Var2.b(y50Var3, y50Var2)) {
                    gr1 gr1Var = h60Var.a.b;
                    return gr1Var != null ? gr1Var.c : d60.b;
                }
                if (!n92Var2.b(y50Var2, y50Var)) {
                    return d60.b;
                }
                gr1 gr1Var2 = d70Var.a.b;
                return gr1Var2 != null ? gr1Var2.c : d60.b;
            default:
                int iOrdinal2 = ((y50) obj).ordinal();
                if (iOrdinal2 == 0) {
                    gr1 gr1Var3 = h60Var.a.b;
                    if (gr1Var3 != null) {
                        f = gr1Var3.a;
                    }
                } else if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        dk.n();
                        return null;
                    }
                    gr1 gr1Var4 = d70Var.a.b;
                    if (gr1Var4 != null) {
                        f = gr1Var4.a;
                    }
                }
                return Float.valueOf(f);
        }
    }
}
