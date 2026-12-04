package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dl1 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    public /* synthetic */ dl1(ne2 ne2Var, pf1 pf1Var, int i) {
        this.f = (byte) 2;
        this.h = ne2Var;
        this.i = pf1Var;
        this.g = i;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        ms msVar;
        nc2 nc2Var;
        ms msVar2;
        nc2 nc2Var2;
        int i;
        byte b = this.f;
        nc2 nc2Var3 = nc2.a;
        int i2 = 0;
        int i3 = this.g;
        Object obj2 = this.i;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                el1 el1Var = (el1) obj3;
                m21 m21Var = (m21) obj2;
                ms msVar3 = (ms) obj;
                if (el1Var.e == i3 && sm.d(m21Var, el1Var.f) && (msVar3 instanceof ss)) {
                    long[] jArr = m21Var.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i4 = 0;
                        while (true) {
                            long j = jArr[i4];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i5 = 8;
                                int i6 = 8 - ((~(i4 - length)) >>> 31);
                                int i7 = i2;
                                while (i7 < i6) {
                                    if ((255 & j) < 128) {
                                        int i8 = (i4 << 3) + i7;
                                        Object obj4 = m21Var.b[i8];
                                        boolean z = m21Var.c[i8] != i3;
                                        if (z) {
                                            i = i5;
                                            ss ssVar = (ss) msVar3;
                                            msVar2 = msVar3;
                                            x21 x21Var = ssVar.l;
                                            ec1.q(x21Var, obj4, el1Var);
                                            nc2Var2 = nc2Var3;
                                            if (obj4 instanceof h00) {
                                                h00 h00Var = (h00) obj4;
                                                if (!x21Var.c(h00Var)) {
                                                    ec1.s(ssVar.o, h00Var);
                                                }
                                                x21 x21Var2 = el1Var.g;
                                                if (x21Var2 != null) {
                                                    x21Var2.l(obj4);
                                                }
                                            }
                                        } else {
                                            msVar2 = msVar3;
                                            nc2Var2 = nc2Var3;
                                            i = i5;
                                        }
                                        if (z) {
                                            m21Var.f(i8);
                                        }
                                    } else {
                                        msVar2 = msVar3;
                                        nc2Var2 = nc2Var3;
                                        i = i5;
                                    }
                                    j >>= i;
                                    i7++;
                                    i5 = i;
                                    msVar3 = msVar2;
                                    nc2Var3 = nc2Var2;
                                }
                                msVar = msVar3;
                                nc2Var = nc2Var3;
                                if (i6 != i5) {
                                    return nc2Var;
                                }
                            } else {
                                msVar = msVar3;
                                nc2Var = nc2Var3;
                            }
                            if (i4 == length) {
                                return nc2Var;
                            }
                            i4++;
                            msVar3 = msVar;
                            nc2Var3 = nc2Var;
                            i2 = 0;
                        }
                    }
                }
                return nc2Var3;
            case 1:
                ur1 ur1Var = (ur1) obj3;
                pf1 pf1Var = (pf1) obj2;
                of1 of1Var = (of1) obj;
                int iG = ur1Var.t.a.g();
                if (iG < 0) {
                    iG = 0;
                }
                if (iG <= i3) {
                    i3 = iG;
                }
                int i9 = -i3;
                boolean z2 = ur1Var.u;
                int i10 = z2 ? 0 : i9;
                if (!z2) {
                    i9 = 0;
                }
                of1Var.f = true;
                of1.k(of1Var, pf1Var, i10, i9);
                of1Var.f = false;
                return nc2Var3;
            default:
                ne2 ne2Var = (ne2) obj3;
                pf1 pf1Var2 = (pf1) obj2;
                of1 of1Var2 = (of1) obj;
                int i11 = ne2Var.b;
                r52 r52Var = ne2Var.a;
                h92 h92Var = ne2Var.c;
                x62 x62Var = (x62) ne2Var.d.a();
                r52Var.a(ua1.f, u71.l(of1Var2, i11, h92Var, x62Var != null ? x62Var.a : null, false, pf1Var2.f), i3, pf1Var2.g);
                of1.j(of1Var2, pf1Var2, 0, Math.round(-r52Var.a.g()));
                return nc2Var3;
        }
    }

    public /* synthetic */ dl1(byte b, int i, Object obj, Object obj2) {
        this.f = b;
        this.h = obj;
        this.g = i;
        this.i = obj2;
    }
}
