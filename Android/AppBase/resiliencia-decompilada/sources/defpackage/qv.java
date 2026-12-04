package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class qv implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ qv(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
        this.i = obj3;
        this.j = obj4;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0074  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        switch (b) {
            case 0:
                bu0 bu0Var = (bu0) obj5;
                n62 n62Var = (n62) obj4;
                i62 i62Var = (i62) obj3;
                wi0 wi0Var = (wi0) obj2;
                if (bu0Var.b()) {
                    sk0 sk0Var = bu0Var.d;
                    rv rvVar = bu0Var.v;
                    rv rvVar2 = bu0Var.w;
                    yl1 yl1Var = new yl1();
                    ia iaVar = new ia((Object) sk0Var, (Object) rvVar, (Object) yl1Var, (byte) 11);
                    sg1 sg1Var = n62Var.a;
                    sg1Var.b(i62Var, wi0Var, iaVar, rvVar2);
                    r62 r62Var = new r62(n62Var, sg1Var);
                    n62Var.b.set(r62Var);
                    yl1Var.f = r62Var;
                    bu0Var.e = r62Var;
                }
                return new m8((byte) 1);
            case 1:
                vl1 vl1Var = (vl1) obj5;
                jy jyVar = (jy) obj2;
                lb lbVar = (lb) obj;
                float fFloatValue = ((Number) lbVar.e.getValue()).floatValue() - vl1Var.f;
                float fA = ((qs1) obj4).a(fFloatValue);
                vl1Var.f = ((Number) lbVar.e.getValue()).floatValue();
                ((vl1) obj3).f = ((Number) lbVar.a.b.k(lbVar.f)).floatValue();
                if (Math.abs(fFloatValue - fA) > 0.5f) {
                    lbVar.i.setValue(Boolean.FALSE);
                    lbVar.d.a();
                }
                jyVar.getClass();
                return nc2Var;
            case 2:
                ak0 ak0Var = (ak0) obj4;
                vl1 vl1Var2 = (vl1) obj3;
                rw rwVar = (rw) obj2;
                long jLongValue = ((Long) obj).longValue();
                wz1 wz1Var = (wz1) ((d31) obj5).getValue();
                long jLongValue2 = wz1Var != null ? ((Number) wz1Var.getValue()).longValue() : jLongValue;
                long j = ak0Var.c;
                f31 f31Var = ak0Var.a;
                if (j == Long.MIN_VALUE || vl1Var2.f != dw1.n(rwVar.k())) {
                    ak0Var.c = jLongValue;
                    Object[] objArr = f31Var.f;
                    int i = f31Var.h;
                    for (int i2 = 0; i2 < i; i2++) {
                        ((yj0) objArr[i2]).k = true;
                    }
                    vl1Var2.f = dw1.n(rwVar.k());
                }
                float f = vl1Var2.f;
                if (f == 0.0f) {
                    Object[] objArr2 = f31Var.f;
                    int i3 = f31Var.h;
                    for (int i4 = 0; i4 < i3; i4++) {
                        yj0 yj0Var = (yj0) objArr2[i4];
                        yj0Var.h.setValue(yj0Var.i.c);
                        yj0Var.k = true;
                    }
                } else {
                    long j2 = (long) ((jLongValue2 - ak0Var.c) / f);
                    Object[] objArr3 = f31Var.f;
                    int i5 = f31Var.h;
                    boolean z = true;
                    for (int i6 = 0; i6 < i5; i6++) {
                        yj0 yj0Var2 = (yj0) objArr3[i6];
                        boolean zG = yj0Var2.j;
                        if (!zG) {
                            yj0Var2.m.b.setValue(Boolean.FALSE);
                            if (yj0Var2.k) {
                                yj0Var2.k = false;
                                yj0Var2.l = j2;
                            }
                            long j3 = j2 - yj0Var2.l;
                            yj0Var2.h.setValue(yj0Var2.i.b(j3));
                            zG = yj0Var2.i.g(j3);
                            yj0Var2.j = zG;
                        }
                        if (!zG) {
                            z = false;
                        }
                    }
                    ak0Var.d.setValue(Boolean.valueOf(!z));
                }
                return nc2Var;
            case 3:
                qs0 qs0Var = (qs0) obj5;
                qs0Var.c = new gq0((gs0) obj4, (j12) obj3, (ri1) obj2);
                return new g6(qs0Var, (byte) 7);
            case 4:
                vl1 vl1Var3 = (vl1) obj5;
                j00 j00Var = (j00) obj4;
                ss1 ss1Var = (ss1) obj3;
                h7 h7Var = (h7) obj2;
                lb lbVar2 = (lb) obj;
                jd1 jd1Var = lbVar2.e;
                zc0 zc0Var = lbVar2.d;
                jd1 jd1Var2 = lbVar2.i;
                float fFloatValue2 = ((Number) jd1Var.getValue()).floatValue() - vl1Var3.f;
                if (to1.D(fFloatValue2)) {
                    if (((Boolean) h7Var.k(Float.valueOf(vl1Var3.f))).booleanValue()) {
                        jd1Var2.setValue(Boolean.FALSE);
                        zc0Var.a();
                    }
                } else if (to1.D(fFloatValue2 - j00Var.a(ss1Var, fFloatValue2))) {
                    vl1Var3.f += fFloatValue2;
                    if (((Boolean) h7Var.k(Float.valueOf(vl1Var3.f))).booleanValue()) {
                        jd1Var2.setValue(Boolean.FALSE);
                        zc0Var.a();
                    }
                } else {
                    jd1Var2.setValue(Boolean.FALSE);
                    zc0Var.a();
                }
                return nc2Var;
            default:
                w31 w31Var = (w31) obj;
                w31Var.getClass();
                ((ul1) obj5).f = true;
                ((e41) obj4).a((k41) obj3, (Bundle) obj2, w31Var, t50.f);
                return nc2Var;
        }
    }
}
