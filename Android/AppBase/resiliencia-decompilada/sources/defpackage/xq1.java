package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xq1 implements kd0 {
    public final /* synthetic */ byte f;

    public /* synthetic */ xq1(byte b) {
        this.f = b;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x019f  */
    @Override // defpackage.kd0
    public final Object k(Object obj) {
        int iOffsetByCodePoints;
        byte b = this.f;
        nc2 nc2Var = nc2.a;
        boolean z = false;
        switch (b) {
            case 0:
                obj.getClass();
                return new av0(((Integer) obj).intValue());
            case 1:
                obj.getClass();
                List list = (List) obj;
                Object obj2 = list.get(0);
                a72 a72Var = (sm.d(obj2, Boolean.FALSE) || obj2 == null) ? null : (a72) ((kd0) to1.k.h).k(obj2);
                a72Var.getClass();
                int i = a72Var.a;
                Object obj3 = list.get(1);
                Boolean bool = obj3 != null ? (Boolean) obj3 : null;
                bool.getClass();
                return new b72(i, bool.booleanValue());
            case 2:
                obj.getClass();
                return new a72(((Integer) obj).intValue());
            case 3:
                return new yr1(((Integer) obj).intValue());
            case 4:
                lh1 lh1Var = (lh1) obj;
                if (lh1Var != null && lh1Var.a == 2) {
                    z = true;
                }
                return Boolean.valueOf(!z);
            case 5:
                x71 x71Var = (x71) obj;
                long j = x71Var.a;
                return (9223372034707292159L & j) != 9205357640488583168L ? new pb(Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (x71Var.a & 4294967295L))) : mu1.a;
            case 6:
                pb pbVar = (pb) obj;
                return new x71((((long) Float.floatToRawIntBits(pbVar.b)) & 4294967295L) | (((long) Float.floatToRawIntBits(pbVar.a)) << 32));
            case 7:
                return Boolean.valueOf(obj == null);
            case EstadoUi.Error.$stable /* 8 */:
                return nc2Var;
            case 9:
                return nc2Var;
            case 10:
                hp0[] hp0VarArr = zu1.a;
                av1 av1Var = xu1.m;
                hp0 hp0Var = zu1.a[5];
                ((bv1) obj).a(av1Var, Boolean.TRUE);
                return nc2Var;
            case 11:
                return nc2Var;
            case 12:
                k52 k52Var = (k52) obj;
                String str = k52Var.g.g;
                long j2 = k52Var.f;
                int i2 = d72.c;
                int i3 = (int) (j2 & 4294967295L);
                if (i3 > 0) {
                    d50 d50VarJ = rc1.j();
                    if (d50VarJ != null) {
                        int iB = d50VarJ.b(i3 - 1, str);
                        if (iB >= 0) {
                            iOffsetByCodePoints = iB;
                        } else if (i3 <= 0) {
                            iOffsetByCodePoints = -1;
                        } else {
                            iOffsetByCodePoints = Character.offsetByCodePoints(str, i3, -1);
                        }
                    } else if (i3 <= 0) {
                        iOffsetByCodePoints = -1;
                    } else {
                        iOffsetByCodePoints = Character.offsetByCodePoints(str, i3, -1);
                    }
                } else {
                    iOffsetByCodePoints = -1;
                }
                if (iOffsetByCodePoints == -1) {
                    return null;
                }
                return new vz(((int) (k52Var.f & 4294967295L)) - iOffsetByCodePoints, 0);
            case 13:
                k52 k52Var2 = (k52) obj;
                String str2 = k52Var2.g.g;
                long j3 = k52Var2.f;
                int i4 = d72.c;
                int iH = rc1.h(str2, (int) (j3 & 4294967295L));
                if (iH != -1) {
                    return new vz(0, iH - ((int) (k52Var2.f & 4294967295L)));
                }
                return null;
            case 14:
                k52 k52Var3 = (k52) obj;
                Integer numE = k52Var3.e();
                if (numE == null) {
                    return null;
                }
                int iIntValue = numE.intValue();
                long j4 = k52Var3.f;
                int i5 = d72.c;
                return new vz(((int) (j4 & 4294967295L)) - iIntValue, 0);
            case ab1.f /* 15 */:
                k52 k52Var4 = (k52) obj;
                Integer numD = k52Var4.d();
                if (numD == null) {
                    return null;
                }
                int iIntValue2 = numD.intValue();
                long j5 = k52Var4.f;
                int i6 = d72.c;
                return new vz(0, iIntValue2 - ((int) (j5 & 4294967295L)));
            case 16:
                k52 k52Var5 = (k52) obj;
                Integer numC = k52Var5.c();
                if (numC == null) {
                    return null;
                }
                int iIntValue3 = numC.intValue();
                long j6 = k52Var5.f;
                int i7 = d72.c;
                return new vz(((int) (j6 & 4294967295L)) - iIntValue3, 0);
            case 17:
                k52 k52Var6 = (k52) obj;
                Integer numB = k52Var6.b();
                if (numB == null) {
                    return null;
                }
                int iIntValue4 = numB.intValue();
                long j7 = k52Var6.f;
                int i8 = d72.c;
                return new vz(0, iIntValue4 - ((int) (j7 & 4294967295L)));
            case 18:
                List list2 = (List) obj;
                Object obj4 = list2.get(1);
                obj4.getClass();
                ua1 ua1Var = ((Boolean) obj4).booleanValue() ? ua1.f : ua1.g;
                Object obj5 = list2.get(0);
                obj5.getClass();
                return new r52(ua1Var, ((Float) obj5).floatValue());
            case 19:
                return nc2Var;
            case 20:
                mp1 mp1Var = (mp1) obj;
                mp1Var.getClass();
                return Boolean.valueOf(mp1Var.K());
            case 21:
                rt1 rt1Var = (rt1) obj;
                long j8 = rt1Var.f;
                ((ry1) w92.b.getValue()).c(rt1Var, w92.a, rt1Var.g);
                long j9 = rt1Var.f;
                if (j8 != j9) {
                    jt1 jt1Var = rt1Var.n;
                    if (jt1Var != null) {
                        if (jt1Var.a > j9) {
                            rt1Var.n();
                        } else {
                            jt1Var.g = j9;
                            if (jt1Var.b == null) {
                                jt1Var.h = vy0.Q((1.0d - ((double) jt1Var.e.a(0))) * rt1Var.f);
                            }
                        }
                    } else if (j9 != 0) {
                        rt1Var.s();
                    }
                }
                return nc2Var;
            case 22:
                ((zc0) obj).a();
                return nc2Var;
            case 23:
                mp1 mp1Var2 = (mp1) obj;
                mp1Var2.getClass();
                zv1 zv1Var = new zv1();
                while (mp1Var2.K()) {
                    zv1Var.add(Integer.valueOf((int) mp1Var2.getLong(0)));
                }
                return dw1.h(zv1Var);
            case 24:
                return new ob(((Float) obj).floatValue());
            case 25:
                return new ob(((Integer) obj).intValue());
            case 26:
                return Integer.valueOf((int) ((ob) obj).a);
            case 27:
                return new ob(((h20) obj).f);
            case 28:
                return new h20(((ob) obj).a);
            default:
                j20 j20Var = (j20) obj;
                return new pb(Float.intBitsToFloat((int) (j20Var.a >> 32)), Float.intBitsToFloat((int) (j20Var.a & 4294967295L)));
        }
    }
}
