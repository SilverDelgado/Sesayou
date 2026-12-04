package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua0 {
    public static final float[] a = {8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f};
    public static volatile ez1 b = new ez1(0);
    public static final Object[] c;

    static {
        Object[] objArr = new Object[0];
        c = objArr;
        synchronized (objArr) {
            b.e(115, new va0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{9.2f, 11.5f, 13.8f, 16.4f, 19.8f, 21.8f, 25.2f, 30.0f, 100.0f}));
            b.e(130, new va0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{10.4f, 13.0f, 15.6f, 18.8f, 21.6f, 23.6f, 26.4f, 30.0f, 100.0f}));
            b.e(150, new va0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{12.0f, 15.0f, 18.0f, 22.0f, 24.0f, 26.0f, 28.0f, 30.0f, 100.0f}));
            b.e(180, new va0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{14.4f, 18.0f, 21.6f, 24.4f, 27.6f, 30.8f, 32.8f, 34.8f, 100.0f}));
            b.e(200, new va0(new float[]{8.0f, 10.0f, 12.0f, 14.0f, 18.0f, 20.0f, 24.0f, 30.0f, 100.0f}, new float[]{16.0f, 20.0f, 24.0f, 26.0f, 30.0f, 34.0f, 36.0f, 38.0f, 100.0f}));
        }
        if ((b.c(0) / 100.0f) - 0.01f > 1.03f) {
            return;
        }
        mk0.b("You should only apply non-linear scaling to font scales > 1");
    }

    public static ta0 a(float f) {
        float fC;
        ta0 va0Var;
        float[] fArr = a;
        if (f < 1.03f) {
            return null;
        }
        ez1 ez1Var = b;
        int i = (int) (f * 100.0f);
        ez1Var.getClass();
        ta0 ta0Var = (ta0) np0.m(ez1Var, i);
        if (ta0Var != null) {
            return ta0Var;
        }
        ez1 ez1Var2 = b;
        if (ez1Var2.f) {
            np0.r(ez1Var2);
        }
        int iG = sm.g(ez1Var2.i, i, ez1Var2.g);
        if (iG >= 0) {
            return (ta0) b.g(iG);
        }
        int i2 = -(iG + 1);
        int i3 = i2 - 1;
        if (i2 >= b.f()) {
            va0 va0Var2 = new va0(new float[]{1.0f}, new float[]{f});
            b(f, va0Var2);
            return va0Var2;
        }
        if (i3 < 0) {
            va0Var = new va0(fArr, fArr);
            fC = 1.0f;
        } else {
            fC = b.c(i3) / 100.0f;
            va0Var = (ta0) b.g(i3);
        }
        float fC2 = b.c(i2) / 100.0f;
        float fMax = (Math.max(0.0f, Math.min(1.0f, fC == fC2 ? 0.0f : (f - fC) / (fC2 - fC))) * 1.0f) + 0.0f;
        ta0 ta0Var2 = (ta0) b.g(i2);
        float[] fArr2 = new float[9];
        for (int i4 = 0; i4 < 9; i4++) {
            float f2 = fArr[i4];
            float fB = va0Var.b(f2);
            fArr2[i4] = ((ta0Var2.b(f2) - fB) * fMax) + fB;
        }
        va0 va0Var3 = new va0(fArr, fArr2);
        b(f, va0Var3);
        return va0Var3;
    }

    public static void b(float f, va0 va0Var) {
        synchronized (c) {
            ez1 ez1VarClone = b.clone();
            ez1VarClone.e((int) (f * 100.0f), va0Var);
            b = ez1VarClone;
        }
    }
}
