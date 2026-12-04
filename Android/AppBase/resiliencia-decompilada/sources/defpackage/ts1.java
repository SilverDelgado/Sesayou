package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ts1 extends m22 implements od0 {
    public long j;
    public byte k;
    public /* synthetic */ long l;
    public final /* synthetic */ us1 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts1(us1 us1Var, gv gvVar) {
        super(2, gvVar);
        this.m = us1Var;
    }

    @Override // defpackage.od0
    public final Object g(Object obj, Object obj2) {
        long j = ((ce2) obj).a;
        ts1 ts1Var = new ts1(this.m, (gv) obj2);
        ts1Var.l = j;
        return ts1Var.s(nc2.a);
    }

    @Override // defpackage.vg
    public final gv p(gv gvVar, Object obj) {
        ts1 ts1Var = new ts1(this.m, gvVar);
        ts1Var.l = ((ce2) obj).a;
        return ts1Var;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x006e  */
    @Override // defpackage.vg
    public final Object s(Object obj) {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        byte b = this.k;
        us1 us1Var = this.m;
        sw swVar = sw.f;
        if (b == 0) {
            oa1.s(obj);
            j = this.l;
            a4 a4Var = us1Var.f;
            this.l = j;
            this.k = (byte) 1;
            obj = a4Var.i(j, this);
            if (obj != swVar) {
            }
            return swVar;
        }
        if (b == 1) {
            j = this.l;
            oa1.s(obj);
        } else {
            if (b == 2) {
                j2 = this.j;
                j = this.l;
                oa1.s(obj);
                j3 = ((ce2) obj).a;
                a4 a4Var2 = us1Var.f;
                long jD = ce2.d(j2, j3);
                this.l = j;
                this.j = j3;
                this.k = (byte) 3;
                obj = a4Var2.h(jD, j3, this);
                if (obj != swVar) {
                    j4 = j;
                    j5 = j3;
                }
                return swVar;
            }
            if (b != 3) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j5 = this.j;
            j4 = this.l;
            oa1.s(obj);
        }
        return new ce2(ce2.d(j4, ce2.d(j5, ((ce2) obj).a)));
        long jD2 = ce2.d(j, ((ce2) obj).a);
        this.l = j;
        this.j = jD2;
        this.k = (byte) 2;
        obj = us1Var.a(jD2, this);
        if (obj != swVar) {
            j2 = jD2;
            j3 = ((ce2) obj).a;
            a4 a4Var3 = us1Var.f;
            long jD3 = ce2.d(j2, j3);
            this.l = j;
            this.j = j3;
            this.k = (byte) 3;
            obj = a4Var3.h(jD3, j3, this);
            if (obj != swVar) {
                j4 = j;
                j5 = j3;
                return new ce2(ce2.d(j4, ce2.d(j5, ((ce2) obj).a)));
            }
        }
        return swVar;
    }
}
