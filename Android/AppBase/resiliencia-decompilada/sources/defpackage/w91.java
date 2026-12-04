package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class w91 extends la1 {
    public static final w91 c = new w91(1, 0, 2);

    @Override // defpackage.la1
    public final void a(ce0 ce0Var, ne neVar, sx1 sx1Var, im1 im1Var, ma1 ma1Var) {
        int[] iArr;
        be0 be0Var;
        int iC;
        int iC2 = ce0Var.c(0);
        if (sx1Var.n != 0) {
            ks.a("Cannot move a group while inserting");
        }
        if (iC2 < 0) {
            ks.a("Parameter offset is out of bounds");
        }
        if (iC2 == 0) {
            return;
        }
        int i = sx1Var.t;
        int i2 = sx1Var.v;
        int i3 = sx1Var.u;
        int i4 = i;
        while (true) {
            iArr = sx1Var.b;
            if (iC2 <= 0) {
                break;
            }
            i4 += iArr[(sx1Var.q(i4) * 5) + 3];
            if (i4 > i3) {
                ks.a("Parameter offset is out of bounds");
            }
            iC2--;
        }
        int i5 = iArr[(sx1Var.q(i4) * 5) + 3];
        int iF = sx1Var.f(sx1Var.b, sx1Var.q(sx1Var.t));
        int iF2 = sx1Var.f(sx1Var.b, sx1Var.q(i4));
        int i6 = i4 + i5;
        int iF3 = sx1Var.f(sx1Var.b, sx1Var.q(i6));
        int i7 = iF3 - iF2;
        sx1Var.w(i7, Math.max(sx1Var.t - 1, 0));
        sx1Var.v(i5);
        int[] iArr2 = sx1Var.b;
        int iQ = sx1Var.q(i6) * 5;
        kf.Z(sx1Var.q(i) * 5, iQ, (i5 * 5) + iQ, iArr2, iArr2);
        if (i7 > 0) {
            Object[] objArr = sx1Var.c;
            int iG = sx1Var.g(iF2 + i7);
            System.arraycopy(objArr, iG, objArr, iF, sx1Var.g(iF3 + i7) - iG);
        }
        int i8 = iF2 + i7;
        int i9 = i8 - iF;
        int i10 = sx1Var.k;
        int i11 = sx1Var.l;
        int length = sx1Var.c.length;
        int i12 = sx1Var.m;
        int i13 = i + i5;
        int i14 = i;
        while (i14 < i13) {
            int iQ2 = sx1Var.q(i14);
            int i15 = i9;
            int[] iArr3 = iArr2;
            iArr3[(iQ2 * 5) + 4] = sx1.h(sx1.h(sx1Var.f(iArr2, iQ2) - i15, i12 < iQ2 ? 0 : i10, i11, length), sx1Var.k, sx1Var.l, sx1Var.c.length);
            i14++;
            i9 = i15;
            iArr2 = iArr3;
            i10 = i10;
        }
        int i16 = i6 + i5;
        int iO = sx1Var.o();
        int iB = rx1.b(sx1Var.d, i6, iO);
        ArrayList arrayList = new ArrayList();
        if (iB >= 0) {
            while (iB < sx1Var.d.size() && (iC = sx1Var.c((be0Var = (be0) sx1Var.d.get(iB)))) >= i6 && iC < i16) {
                arrayList.add(be0Var);
            }
        }
        int i17 = i - i6;
        int size = arrayList.size();
        for (int i18 = 0; i18 < size; i18++) {
            be0 be0Var2 = (be0) arrayList.get(i18);
            int iC3 = sx1Var.c(be0Var2) + i17;
            if (iC3 >= sx1Var.g) {
                be0Var2.a = -(iO - iC3);
            } else {
                be0Var2.a = iC3;
            }
            sx1Var.d.add(rx1.b(sx1Var.d, iC3, iO), be0Var2);
        }
        if (sx1Var.H(i6, i5)) {
            ks.a("Unexpectedly removed anchors");
        }
        sx1Var.l(i2, sx1Var.u, i);
        if (i7 > 0) {
            sx1Var.I(i8, i7, i6 - 1);
        }
    }
}
