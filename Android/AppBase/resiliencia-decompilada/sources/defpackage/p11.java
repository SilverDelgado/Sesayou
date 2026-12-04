package defpackage;

import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p11 {
    public final mg a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;
    public final ArrayList h;

    public p11(mg mgVar, long j, int i, int i2) {
        boolean z;
        int i3;
        int iG;
        int i4;
        this.a = mgVar;
        this.b = i;
        if (du.j(j) != 0 || du.i(j) != 0) {
            lk0.a("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) mgVar.e;
        int size = arrayList2.size();
        float f = 0.0f;
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= size) {
                z = false;
                break;
            }
            pc1 pc1Var = (pc1) arrayList2.get(i5);
            z7 z7Var = pc1Var.a;
            int iH = du.h(j);
            if (du.c(j)) {
                i3 = i5;
                iG = du.g(j) - ((int) Math.ceil(f));
                if (iG < 0) {
                    iG = 0;
                }
            } else {
                i3 = i5;
                iG = du.g(j);
            }
            v7 v7Var = new v7(z7Var, this.b - i6, i2, eu.b(iH, iG, 5));
            float fB = v7Var.b() + f;
            u62 u62Var = v7Var.d;
            int i7 = i6 + u62Var.g;
            arrayList.add(new oc1(v7Var, pc1Var.b, pc1Var.c, i6, i7, f, fB));
            if (!u62Var.d) {
                if (i7 == this.b) {
                    i4 = i3;
                    if (i4 != d91.z((ArrayList) this.a.e)) {
                    }
                } else {
                    i4 = i3;
                }
                i5 = i4 + 1;
                i6 = i7;
                f = fB;
            }
            z = true;
            i6 = i7;
            f = fB;
            break;
        }
        this.e = f;
        this.f = i6;
        this.c = z;
        this.h = arrayList;
        this.d = du.h(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i8 = 0; i8 < size2; i8++) {
            oc1 oc1Var = (oc1) arrayList.get(i8);
            List list = oc1Var.a.f;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i9 = 0; i9 < size3; i9++) {
                rl1 rl1Var = (rl1) list.get(i9);
                arrayList4.add(rl1Var != null ? oc1Var.a(rl1Var) : null);
            }
            to.Z(arrayList4, arrayList3);
        }
        if (arrayList3.size() < ((List) this.a.b).size()) {
            int size4 = ((List) this.a.b).size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i10 = 0; i10 < size4; i10++) {
                arrayList5.add(null);
            }
            arrayList3 = oo.q0(arrayList3, arrayList5);
        }
        this.g = arrayList3;
    }

    public static void i(p11 p11Var, fm fmVar, ak akVar, float f, gw1 gw1Var, r42 r42Var, x30 x30Var) {
        fmVar.l();
        ArrayList arrayList = p11Var.h;
        if (arrayList.size() <= 1 || (akVar instanceof xy1)) {
            vy0.o(p11Var, fmVar, akVar, f, gw1Var, r42Var, x30Var);
        } else {
            if (!(akVar instanceof bk)) {
                dk.n();
                return;
            }
            int size = arrayList.size();
            float fMax = 0.0f;
            float fB = 0.0f;
            for (int i = 0; i < size; i++) {
                oc1 oc1Var = (oc1) arrayList.get(i);
                fB += oc1Var.a.b();
                fMax = Math.max(fMax, oc1Var.a.d());
            }
            Float.floatToRawIntBits(fMax);
            Float.floatToRawIntBits(fB);
            Shader shader = ((bk) akVar).c;
            Matrix matrix = new Matrix();
            shader.getLocalMatrix(matrix);
            int size2 = arrayList.size();
            for (int i2 = 0; i2 < size2; i2++) {
                v7 v7Var = ((oc1) arrayList.get(i2)).a;
                v7Var.g(fmVar, new bk(shader), f, gw1Var, r42Var, x30Var);
                fmVar.g(0.0f, v7Var.b());
                matrix.setTranslate(0.0f, -v7Var.b());
                shader.setLocalMatrix(matrix);
            }
        }
        fmVar.i();
    }

    public final void a(long j, float[] fArr) {
        j(d72.f(j));
        k(d72.e(j));
        wl1 wl1Var = new wl1();
        wl1Var.f = 0;
        wa2.o(this.h, j, new ui(j, fArr, wl1Var, new vl1()));
    }

    public final float b(int i) {
        l(i);
        ArrayList arrayList = this.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        return v7Var.d.e(i - oc1Var.d) + oc1Var.f;
    }

    public final int c(int i, boolean z) {
        int iF;
        l(i);
        ArrayList arrayList = this.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        int i2 = i - oc1Var.d;
        u62 u62Var = v7Var.d;
        if (z) {
            Layout layout = u62Var.f;
            ThreadLocal threadLocal = y62.a;
            if (layout.getEllipsisCount(i2) <= 0 || u62Var.b != TextUtils.TruncateAt.END) {
                mg mgVarC = u62Var.c();
                Layout layout2 = (Layout) mgVarC.a;
                iF = mgVarC.r(layout2.getLineEnd(i2), layout2.getLineStart(i2));
            } else {
                iF = layout.getEllipsisStart(i2) + layout.getLineStart(i2);
            }
        } else {
            iF = u62Var.f(i2);
        }
        return iF + oc1Var.b;
    }

    public final int d(int i) {
        int iL;
        int length = ((xb) this.a.a).g.length();
        ArrayList arrayList = this.h;
        if (i >= length) {
            iL = arrayList.size() - 1;
        } else {
            iL = i < 0 ? 0 : wa2.l(i, arrayList);
        }
        oc1 oc1Var = (oc1) arrayList.get(iL);
        return oc1Var.a.d.f.getLineForOffset(oc1Var.d(i)) + oc1Var.d;
    }

    public final int e(float f) {
        ArrayList arrayList = this.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.n(arrayList, f));
        int i = oc1Var.c - oc1Var.b;
        int i2 = oc1Var.d;
        if (i == 0) {
            return i2;
        }
        v7 v7Var = oc1Var.a;
        float f2 = f - oc1Var.f;
        u62 u62Var = v7Var.d;
        return u62Var.f.getLineForVertical(((int) f2) - u62Var.h) + i2;
    }

    public final float f(int i) {
        l(i);
        ArrayList arrayList = this.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        return v7Var.d.g(i - oc1Var.d) + oc1Var.f;
    }

    public final int g(long j) {
        int i = (int) (j & 4294967295L);
        float fIntBitsToFloat = Float.intBitsToFloat(i);
        ArrayList arrayList = this.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.n(arrayList, fIntBitsToFloat));
        int i2 = oc1Var.c;
        int i3 = oc1Var.b;
        if (i2 - i3 == 0) {
            return i3;
        }
        v7 v7Var = oc1Var.a;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat3 = Float.intBitsToFloat(i) - oc1Var.f;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L);
        u62 u62Var = v7Var.d;
        int lineForVertical = u62Var.f.getLineForVertical(((int) Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits))) - u62Var.h);
        return u62Var.f.getOffsetForHorizontal(lineForVertical, (u62Var.b(lineForVertical) * (-1.0f)) + Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32))) + i3;
    }

    public final long h(rl1 rl1Var, int i, h81 h81Var) {
        long jB;
        long j;
        float f = rl1Var.b;
        ArrayList arrayList = this.h;
        int iN = wa2.n(arrayList, f);
        float f2 = ((oc1) arrayList.get(iN)).g;
        float f3 = rl1Var.d;
        if (f2 >= f3 || iN == arrayList.size() - 1) {
            oc1 oc1Var = (oc1) arrayList.get(iN);
            return oc1Var.b(oc1Var.a.c(oc1Var.c(rl1Var), i, h81Var), true);
        }
        int iN2 = wa2.n(arrayList, f3);
        long jB2 = d72.b;
        while (true) {
            jB = d72.b;
            if (!d72.b(jB2, jB) || iN > iN2) {
                break;
            }
            oc1 oc1Var2 = (oc1) arrayList.get(iN);
            jB2 = oc1Var2.b(oc1Var2.a.c(oc1Var2.c(rl1Var), i, h81Var), true);
            iN++;
        }
        if (d72.b(jB2, jB)) {
            return jB;
        }
        while (true) {
            j = d72.b;
            if (!d72.b(jB, j) || iN > iN2) {
                break;
            }
            oc1 oc1Var3 = (oc1) arrayList.get(iN2);
            jB = oc1Var3.b(oc1Var3.a.c(oc1Var3.c(rl1Var), i, h81Var), true);
            iN2--;
        }
        return d72.b(jB, j) ? jB2 : qa1.c((int) (jB2 >> 32), (int) (4294967295L & jB));
    }

    public final void j(int i) {
        xb xbVar = (xb) this.a.a;
        if (i < 0 || i >= xbVar.g.length()) {
            StringBuilder sbQ = hz1.q(i, "offset(", ") is out of bounds [0, ");
            sbQ.append(xbVar.g.length());
            sbQ.append(')');
            lk0.a(sbQ.toString());
        }
    }

    public final void k(int i) {
        xb xbVar = (xb) this.a.a;
        if (i < 0 || i > xbVar.g.length()) {
            StringBuilder sbQ = hz1.q(i, "offset(", ") is out of bounds [0, ");
            sbQ.append(xbVar.g.length());
            sbQ.append(']');
            lk0.a(sbQ.toString());
        }
    }

    public final void l(int i) {
        boolean z = false;
        int i2 = this.f;
        if (i >= 0 && i < i2) {
            z = true;
        }
        if (z) {
            return;
        }
        lk0.a("lineIndex(" + i + ") is out of bounds [0, " + i2 + ')');
    }
}
