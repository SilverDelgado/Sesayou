package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vk extends m22 implements od0 {
    public byte j;
    public final /* synthetic */ la k;
    public final /* synthetic */ float l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ wk n;
    public final /* synthetic */ im0 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk(la laVar, float f, boolean z, wk wkVar, im0 im0Var, gv gvVar) {
        super(2, gvVar);
        this.k = laVar;
        this.l = f;
        this.m = z;
        this.n = wkVar;
        this.o = im0Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        return ((vk) p((gv) obj2, (rw) obj)).s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        return new vk(this.k, this.l, this.m, this.n, this.o, gvVar);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0 A[RETURN] */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        Object e90Var;
        Object objE;
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        sa2 sa2Var = null;
        if (b == 0) {
            oa1.s(obj);
            la laVar = this.k;
            float f = ((h20) laVar.e.getValue()).f;
            float f2 = this.l;
            if (!h20.b(f, f2)) {
                boolean z = this.m;
                sw swVar = sw.f;
                if (z) {
                    float f3 = ((h20) laVar.e.getValue()).f;
                    if (h20.b(f3, 0.0f)) {
                        e90Var = new yi1(0L);
                    } else if (h20.b(f3, this.n.a)) {
                        e90Var = new xg0();
                    } else {
                        e90Var = h20.b(f3, 0.0f) ? new e90() : null;
                    }
                    this.j = (byte) 2;
                    sa2 sa2Var2 = y40.b;
                    sa2 sa2Var3 = y40.a;
                    im0 im0Var = this.o;
                    if (im0Var != null) {
                        if ((im0Var instanceof yi1) || (im0Var instanceof m30) || (im0Var instanceof xg0) || (im0Var instanceof e90)) {
                            sa2Var = sa2Var3;
                        }
                    } else if (e90Var != null) {
                        if ((e90Var instanceof yi1) || (e90Var instanceof m30)) {
                            sa2Var = sa2Var2;
                        } else if (e90Var instanceof xg0) {
                            sa2Var = y40.c;
                        } else if (e90Var instanceof e90) {
                            sa2Var = sa2Var2;
                        }
                    }
                    if (sa2Var == null ? (objE = laVar.e(this, new h20(f2))) != swVar : (objE = la.a(laVar, new h20(f2), sa2Var, this)) != swVar) {
                        objE = nc2Var;
                    }
                    if (objE == swVar) {
                        return swVar;
                    }
                } else {
                    h20 h20Var = new h20(f2);
                    this.j = (byte) 1;
                    if (laVar.e(this, h20Var) == swVar) {
                        return swVar;
                    }
                }
            }
        } else {
            if (b != 1 && b != 2) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(obj);
        }
        return nc2Var;
    }
}
