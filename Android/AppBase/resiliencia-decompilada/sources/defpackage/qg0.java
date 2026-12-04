package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qg0 {
    public int a;
    public float b;
    public final Object c;

    public qg0(u62 u62Var) {
        this.c = u62Var;
        this.a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001d  */
    public float a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        u62 u62Var = (u62) this.c;
        int i2 = 1;
        if (z) {
            int iA = yi.A(u62Var.f, i, z);
            int lineStart = u62Var.f.getLineStart(iA);
            int iF = u62Var.f(iA);
            if (i == lineStart || i == iF) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i * 4;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.a == i4) {
            return this.b;
        }
        float fH = z3 ? u62Var.h(i, z) : u62Var.i(i, z);
        if (z2) {
            this.a = i4;
            this.b = fH;
        }
        return fH;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object b(float f, hv hvVar) {
        hm1 hm1Var;
        if (hvVar instanceof hm1) {
            hm1Var = (hm1) hvVar;
            int i = hm1Var.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                hm1Var.k = i - Integer.MIN_VALUE;
            } else {
                hm1Var = new hm1(this, hvVar);
            }
        } else {
            hm1Var = new hm1(this, hvVar);
        }
        Object objG = hm1Var.i;
        int i2 = hm1Var.k;
        if (i2 == 0) {
            oa1.s(objG);
            sr srVar = (sr) this.c;
            Float f2 = new Float(f);
            hm1Var.k = 1;
            objG = srVar.g(f2, hm1Var);
            sw swVar = sw.f;
            if (objG == swVar) {
                return swVar;
            }
        } else {
            if (i2 != 1) {
                dk.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            oa1.s(objG);
        }
        this.b += ((Number) objG).floatValue();
        return nc2.a;
    }

    public qg0(int i, sr srVar) {
        this.a = i;
        this.c = srVar;
    }
}
