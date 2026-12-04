package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class u9 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ d31 g;

    public /* synthetic */ u9(d31 d31Var, byte b) {
        this.f = b;
        this.g = d31Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        d31 d31Var = this.g;
        switch (b) {
            case 0:
                d31Var.setValue((lq0) obj);
                return nc2Var;
            case 1:
                d31Var.setValue((lq0) obj);
                return nc2Var;
            case 2:
                String str = (String) obj;
                str.getClass();
                d31Var.setValue(str);
                return nc2Var;
            case 3:
                String str2 = (String) obj;
                str2.getClass();
                d31Var.setValue(str2);
                return nc2Var;
            case 4:
                d31Var.setValue((lq0) obj);
                return nc2Var;
            case 5:
                String str3 = (String) obj;
                str3.getClass();
                d31Var.setValue(str3);
                return nc2Var;
            case 6:
                String str4 = (String) obj;
                str4.getClass();
                d31Var.setValue(str4);
                return nc2Var;
            case 7:
                Float f = (Float) obj;
                f.getClass();
                return Float.valueOf(((Number) ((kd0) d31Var.getValue()).k(f)).floatValue());
            default:
                ((kd0) d31Var.getValue()).k((x71) obj);
                return nc2Var;
        }
    }
}
