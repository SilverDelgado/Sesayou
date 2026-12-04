package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class h32 extends m22 implements od0 {
    public final /* synthetic */ byte j;
    public final /* synthetic */ wi1 k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h32(wi1 wi1Var, gv gvVar, byte b) {
        super(2, gvVar);
        this.j = b;
        this.k = wi1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        rw rwVar = (rw) obj;
        gv gvVar = (gv) obj2;
        switch (b) {
            case 0:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 1:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 2:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 3:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 4:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 5:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            case 6:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
            default:
                ((h32) p(gvVar, rwVar)).s(nc2Var);
                break;
        }
        return nc2Var;
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        byte b = this.j;
        wi1 wi1Var = this.k;
        switch (b) {
            case 0:
                return new h32(wi1Var, gvVar, (byte) 0);
            case 1:
                return new h32(wi1Var, gvVar, (byte) 1);
            case 2:
                return new h32(wi1Var, gvVar, (byte) 2);
            case 3:
                return new h32(wi1Var, gvVar, (byte) 3);
            case 4:
                return new h32(wi1Var, gvVar, (byte) 4);
            case 5:
                return new h32(wi1Var, gvVar, (byte) 5);
            case 6:
                return new h32(wi1Var, gvVar, (byte) 6);
            default:
                return new h32(wi1Var, gvVar, (byte) 7);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        wi1 wi1Var = this.k;
        switch (b) {
            case 0:
                oa1.s(obj);
                wi1Var.a();
                break;
            case 1:
                oa1.s(obj);
                wi1Var.c();
                break;
            case 2:
                oa1.s(obj);
                wi1Var.c();
                break;
            case 3:
                oa1.s(obj);
                wi1Var.a();
                break;
            case 4:
                oa1.s(obj);
                wi1Var.c();
                break;
            case 5:
                oa1.s(obj);
                wi1Var.c();
                break;
            case 6:
                oa1.s(obj);
                wi1Var.a();
                break;
            default:
                oa1.s(obj);
                wi1Var.c();
                break;
        }
        return nc2Var;
    }
}
