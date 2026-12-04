package defpackage;

import android.graphics.RectF;
import android.text.Layout;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w62 {
    public final v62 a;
    public final p11 b;
    public final long c;
    public final float d;
    public final float e;
    public final ArrayList f;

    public w62(v62 v62Var, p11 p11Var, long j) {
        this.a = v62Var;
        this.b = p11Var;
        this.c = j;
        ArrayList arrayList = p11Var.h;
        float fD = 0.0f;
        this.d = arrayList.isEmpty() ? 0.0f : ((oc1) arrayList.get(0)).a.d.d(0);
        if (!arrayList.isEmpty()) {
            oc1 oc1Var = (oc1) oo.m0(arrayList);
            u62 u62Var = oc1Var.a.d;
            fD = u62Var.d(u62Var.g - 1) + oc1Var.f;
        }
        this.e = fD;
        this.f = p11Var.g;
    }

    public final gn1 a(int i) {
        p11 p11Var = this.b;
        p11Var.k(i);
        int length = ((xb) p11Var.a.a).g.length();
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(i == length ? arrayList.size() - 1 : wa2.l(i, arrayList));
        return oc1Var.a.d.f.isRtlCharAt(oc1Var.d(i)) ? gn1.g : gn1.f;
    }

    public final rl1 b(int i) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        p11 p11Var = this.b;
        p11Var.j(i);
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.l(i, arrayList));
        v7 v7Var = oc1Var.a;
        int iD = oc1Var.d(i);
        CharSequence charSequence = v7Var.e;
        if (iD < 0 || iD >= charSequence.length()) {
            StringBuilder sbQ = hz1.q(iD, "offset(", ") is out of bounds [0,");
            sbQ.append(charSequence.length());
            sbQ.append(')');
            lk0.a(sbQ.toString());
        }
        u62 u62Var = v7Var.d;
        Layout layout = u62Var.f;
        int lineForOffset = layout.getLineForOffset(iD);
        float fG = u62Var.g(lineForOffset);
        float fE = u62Var.e(lineForOffset);
        boolean z = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iD);
        if (!z || zIsRtlCharAt) {
            if (z && zIsRtlCharAt) {
                fH = u62Var.i(iD, false);
                fH2 = u62Var.i(iD + 1, true);
            } else if (zIsRtlCharAt) {
                fH = u62Var.h(iD, false);
                fH2 = u62Var.h(iD + 1, true);
            } else {
                fI = u62Var.i(iD, false);
                fI2 = u62Var.i(iD + 1, true);
            }
            float f = fH;
            fI = fH2;
            fI2 = f;
        } else {
            fI = u62Var.h(iD, false);
            fI2 = u62Var.h(iD + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        return oc1Var.a(new rl1(rectF.left, rectF.top, rectF.right, rectF.bottom));
    }

    public final rl1 c(int i) {
        p11 p11Var = this.b;
        p11Var.k(i);
        int length = ((xb) p11Var.a.a).g.length();
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(i == length ? arrayList.size() - 1 : wa2.l(i, arrayList));
        v7 v7Var = oc1Var.a;
        int iD = oc1Var.d(i);
        CharSequence charSequence = v7Var.e;
        u62 u62Var = v7Var.d;
        if (iD < 0 || iD > charSequence.length()) {
            StringBuilder sbQ = hz1.q(iD, "offset(", ") is out of bounds [0,");
            sbQ.append(charSequence.length());
            sbQ.append(']');
            lk0.a(sbQ.toString());
        }
        float fH = u62Var.h(iD, false);
        int lineForOffset = u62Var.f.getLineForOffset(iD);
        return oc1Var.a(new rl1(fH, u62Var.g(lineForOffset), fH, u62Var.e(lineForOffset)));
    }

    public final float d(int i) {
        p11 p11Var = this.b;
        p11Var.l(i);
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        int i2 = i - oc1Var.d;
        u62 u62Var = v7Var.d;
        return u62Var.f.getLineLeft(i2) + (i2 == u62Var.g + (-1) ? u62Var.j : 0.0f);
    }

    public final float e(int i) {
        p11 p11Var = this.b;
        p11Var.l(i);
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        int i2 = i - oc1Var.d;
        u62 u62Var = v7Var.d;
        return u62Var.f.getLineRight(i2) + (i2 == u62Var.g + (-1) ? u62Var.k : 0.0f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof w62) {
            w62 w62Var = (w62) obj;
            if (sm.d(this.a, w62Var.a) && this.b == w62Var.b && fm0.a(this.c, w62Var.c) && this.d == w62Var.d && this.e == w62Var.e && this.f.equals(w62Var.f)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i) {
        p11 p11Var = this.b;
        p11Var.l(i);
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(wa2.m(i, arrayList));
        v7 v7Var = oc1Var.a;
        return v7Var.d.f.getLineStart(i - oc1Var.d) + oc1Var.b;
    }

    public final gn1 g(int i) {
        p11 p11Var = this.b;
        p11Var.k(i);
        int length = ((xb) p11Var.a.a).g.length();
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(i == length ? arrayList.size() - 1 : wa2.l(i, arrayList));
        v7 v7Var = oc1Var.a;
        int iD = oc1Var.d(i);
        u62 u62Var = v7Var.d;
        return u62Var.f.getParagraphDirection(u62Var.f.getLineForOffset(iD)) == 1 ? gn1.f : gn1.g;
    }

    public final a8 h(int i, int i2) {
        p11 p11Var = this.b;
        xb xbVar = (xb) p11Var.a.a;
        if (i < 0 || i > i2 || i2 > xbVar.g.length()) {
            lk0.a("Start(" + i + ") or End(" + i2 + ") is out of range [0.." + xbVar.g.length() + "), or start > end!");
        }
        if (i == i2) {
            return c8.a();
        }
        a8 a8VarA = c8.a();
        wa2.o(p11Var.h, qa1.c(i, i2), new fl0(a8VarA, i, i2, (byte) 3));
        return a8VarA;
    }

    public final int hashCode() {
        return this.f.hashCode() + hz1.b(this.e, hz1.b(this.d, hz1.d((this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31, this.c), 31), 31);
    }

    public final long i(int i) {
        int iL;
        int iJ;
        int iJ2;
        p11 p11Var = this.b;
        p11Var.k(i);
        int length = ((xb) p11Var.a.a).g.length();
        ArrayList arrayList = p11Var.h;
        oc1 oc1Var = (oc1) arrayList.get(i == length ? arrayList.size() - 1 : wa2.l(i, arrayList));
        v7 v7Var = oc1Var.a;
        int iD = oc1Var.d(i);
        ae aeVarJ = v7Var.d.j();
        if (aeVarJ.i(aeVarJ.l(iD))) {
            aeVarJ.b(iD);
            iL = iD;
            while (iL != -1 && (!aeVarJ.i(iL) || aeVarJ.e(iL))) {
                iL = aeVarJ.l(iL);
            }
        } else {
            aeVarJ.b(iD);
            if (aeVarJ.h(iD)) {
                iL = (!aeVarJ.f(iD) || aeVarJ.d(iD)) ? aeVarJ.l(iD) : iD;
            } else {
                iL = aeVarJ.d(iD) ? aeVarJ.l(iD) : -1;
            }
        }
        if (iL == -1) {
            iL = iD;
        }
        if (aeVarJ.e(aeVarJ.j(iD))) {
            aeVarJ.b(iD);
            iJ = iD;
            while (iJ != -1 && (aeVarJ.i(iJ) || !aeVarJ.e(iJ))) {
                iJ = aeVarJ.j(iJ);
            }
        } else {
            aeVarJ.b(iD);
            if (aeVarJ.d(iD)) {
                if (!aeVarJ.f(iD) || aeVarJ.h(iD)) {
                    iJ2 = aeVarJ.j(iD);
                    iJ = iJ2;
                } else {
                    iJ = iD;
                }
            } else if (aeVarJ.h(iD)) {
                iJ2 = aeVarJ.j(iD);
                iJ = iJ2;
            } else {
                iJ = -1;
            }
        }
        if (iJ != -1) {
            iD = iJ;
        }
        return oc1Var.b(qa1.c(iL, iD), false);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.a + ", multiParagraph=" + this.b + ", size=" + ((Object) fm0.b(this.c)) + ", firstBaseline=" + this.d + ", lastBaseline=" + this.e + ", placeholderRects=" + this.f + ')';
    }
}
