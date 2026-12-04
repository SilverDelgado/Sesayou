package defpackage;

import android.text.Layout;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ui implements kd0 {
    public final /* synthetic */ byte f = 1;
    public final /* synthetic */ long g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Serializable i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ui(long j, float[] fArr, wl1 wl1Var, vl1 vl1Var) {
        this.g = j;
        this.h = fArr;
        this.i = wl1Var;
        this.j = vl1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        long j;
        nc2 nc2Var;
        float[] fArr;
        int i;
        float fA;
        float fA2;
        byte b = this.f;
        nc2 nc2Var2 = nc2.a;
        Object obj2 = this.j;
        Serializable serializable = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                rl1 rl1Var = (rl1) obj3;
                yl1 yl1Var = (yl1) serializable;
                long j2 = this.g;
                ii iiVar = (ii) obj2;
                fr0 fr0Var = (fr0) obj;
                fr0Var.a();
                float f = rl1Var.a;
                float f2 = rl1Var.b;
                hm hmVar = fr0Var.f;
                ((p1) hmVar.g.g).B(f, f2);
                try {
                    w30.R(fr0Var, (d7) yl1Var.f, j2, 0L, 0.0f, iiVar, 0, 890);
                    return nc2Var2;
                } finally {
                    ((p1) hmVar.g.g).B(-f, -f2);
                }
            default:
                float[] fArr2 = (float[]) obj3;
                wl1 wl1Var = (wl1) serializable;
                vl1 vl1Var = (vl1) obj2;
                oc1 oc1Var = (oc1) obj;
                int i2 = oc1Var.b;
                v7 v7Var = oc1Var.a;
                int iE = oc1Var.c;
                long j3 = this.g;
                int iF = i2 > d72.f(j3) ? oc1Var.b : d72.f(j3);
                if (iE >= d72.e(j3)) {
                    iE = d72.e(j3);
                }
                long jC = qa1.c(oc1Var.d(iF), oc1Var.d(iE));
                int i3 = wl1Var.f;
                u62 u62Var = v7Var.d;
                int iF2 = d72.f(jC);
                int iE2 = d72.e(jC);
                Layout layout = u62Var.f;
                int length = layout.getText().length();
                if (iF2 < 0) {
                    lk0.a("startOffset must be > 0");
                }
                if (iF2 >= length) {
                    lk0.a("startOffset must be less than text length");
                }
                if (iE2 <= iF2) {
                    lk0.a("endOffset must be greater than startOffset");
                }
                if (iE2 > length) {
                    lk0.a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i3 < (iE2 - iF2) * 4) {
                    lk0.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int lineForOffset = layout.getLineForOffset(iF2);
                int lineForOffset2 = layout.getLineForOffset(iE2 - 1);
                qg0 qg0Var = new qg0(u62Var);
                if (lineForOffset <= lineForOffset2) {
                    while (true) {
                        int lineStart = layout.getLineStart(lineForOffset);
                        j = jC;
                        int iF3 = u62Var.f(lineForOffset);
                        int iMax = Math.max(iF2, lineStart);
                        int iMin = Math.min(iE2, iF3);
                        float fG = u62Var.g(lineForOffset);
                        float fE = u62Var.e(lineForOffset);
                        nc2Var = nc2Var2;
                        fArr = fArr2;
                        boolean z = false;
                        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
                        int i4 = i3;
                        int i5 = iMax;
                        while (i5 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i5);
                            if (!z2 || zIsRtlCharAt) {
                                if (z2 && zIsRtlCharAt) {
                                    z = false;
                                    float fA3 = qg0Var.a(i5, false, false, false);
                                    i = iMin;
                                    fA = qg0Var.a(i5 + 1, true, true, false);
                                    fA2 = fA3;
                                } else {
                                    i = iMin;
                                    z = false;
                                    if (z2 || !zIsRtlCharAt) {
                                        fA = qg0Var.a(i5, false, false, false);
                                        fA2 = qg0Var.a(i5 + 1, true, true, false);
                                    } else {
                                        fA2 = qg0Var.a(i5, false, false, true);
                                        fA = qg0Var.a(i5 + 1, true, true, true);
                                    }
                                }
                                fArr[i4] = fA;
                                fArr[i4 + 1] = fG;
                                fArr[i4 + 2] = fA2;
                                fArr[i4 + 3] = fE;
                                i4 += 4;
                                i5++;
                                iMin = i;
                            } else {
                                fA = qg0Var.a(i5, z, z, true);
                                i = iMin;
                                fA2 = qg0Var.a(i5 + 1, true, true, true);
                            }
                            z = false;
                            fArr[i4] = fA;
                            fArr[i4 + 1] = fG;
                            fArr[i4 + 2] = fA2;
                            fArr[i4 + 3] = fE;
                            i4 += 4;
                            i5++;
                            iMin = i;
                        }
                        if (lineForOffset != lineForOffset2) {
                            lineForOffset++;
                            jC = j;
                            i3 = i4;
                            nc2Var2 = nc2Var;
                            fArr2 = fArr;
                        }
                    }
                } else {
                    j = jC;
                    nc2Var = nc2Var2;
                    fArr = fArr2;
                }
                int iD = (d72.d(j) * 4) + wl1Var.f;
                for (int i6 = wl1Var.f; i6 < iD; i6 += 4) {
                    int i7 = i6 + 1;
                    float f3 = fArr[i7];
                    float f4 = vl1Var.f;
                    fArr[i7] = f3 + f4;
                    int i8 = i6 + 3;
                    fArr[i8] = fArr[i8] + f4;
                }
                wl1Var.f = iD;
                vl1Var.f = v7Var.b() + vl1Var.f;
                return nc2Var;
        }
    }

    public /* synthetic */ ui(rl1 rl1Var, yl1 yl1Var, long j, ii iiVar) {
        this.h = rl1Var;
        this.i = yl1Var;
        this.g = j;
        this.j = iiVar;
    }
}
