package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fl0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ int i;

    public /* synthetic */ fl0(int i, pf1 pf1Var, int i2) {
        this.f = (byte) 1;
        this.g = i;
        this.h = pf1Var;
        this.i = i2;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        int i = this.i;
        int i2 = this.g;
        Object obj2 = this.h;
        switch (b) {
            case 0:
                of1.h((of1) obj, (pf1) obj2, i2, i);
                break;
            case 1:
                pf1 pf1Var = (pf1) obj2;
                of1.h((of1) obj, pf1Var, vy0.P((i2 - pf1Var.f) / 2.0f), vy0.P((i - pf1Var.g) / 2.0f));
                break;
            case 2:
                of1.h((of1) obj, (pf1) obj2, i2, i);
                break;
            default:
                a8 a8Var = (a8) obj2;
                oc1 oc1Var = (oc1) obj;
                v7 v7Var = oc1Var.a;
                int iD = oc1Var.d(i2);
                int iD2 = oc1Var.d(i);
                CharSequence charSequence = v7Var.e;
                if (iD < 0 || iD > iD2 || iD2 > charSequence.length()) {
                    lk0.a("start(" + iD + ") or end(" + iD2 + ") is out of range [0.." + charSequence.length() + "], or start > end!");
                }
                Path path = new Path();
                u62 u62Var = v7Var.d;
                u62Var.f.getSelectionPath(iD, iD2, path);
                int i3 = u62Var.h;
                if (i3 != 0 && !path.isEmpty()) {
                    path.offset(0.0f, i3);
                }
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(oc1Var.f)) & 4294967295L);
                Matrix matrix = new Matrix();
                matrix.setTranslate(Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32)), Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L)));
                path.transform(matrix);
                a8Var.a.addPath(path, Float.intBitsToFloat(0), Float.intBitsToFloat(0));
                break;
        }
        return nc2Var;
    }

    public /* synthetic */ fl0(Object obj, int i, int i2, byte b) {
        this.f = b;
        this.h = obj;
        this.g = i;
        this.i = i2;
    }
}
