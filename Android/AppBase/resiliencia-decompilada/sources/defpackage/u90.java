package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.Comparator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class u90 implements Comparator {
    public static final u90 b = new u90(0);
    public static final u90 c = new u90(1);
    public static final u90 d = new u90(2);
    public static final u90 e = new u90(3);
    public static final u90 f = new u90(4);
    public final /* synthetic */ byte a;

    public /* synthetic */ u90(byte b2) {
        this.a = b2;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                t90 t90Var = (t90) obj;
                t90 t90Var2 = (t90) obj2;
                if (tx.c0(t90Var) && tx.c0(t90Var2)) {
                    dr0 dr0VarQ = to1.Q(t90Var);
                    dr0 dr0VarQ2 = to1.Q(t90Var2);
                    if (!sm.d(dr0VarQ, dr0VarQ2)) {
                        Object[] objArr = new dr0[16];
                        int i = 0;
                        while (dr0VarQ != null) {
                            int i2 = i + 1;
                            if (objArr.length < i2) {
                                int length = objArr.length;
                                Object[] objArr2 = new Object[Math.max(i2, length * 2)];
                                System.arraycopy(objArr, 0, objArr2, 0, length);
                                objArr = objArr2;
                            }
                            if (i != 0) {
                                System.arraycopy(objArr, 0, objArr, 0 + 1, i + 0);
                            }
                            objArr[0] = dr0VarQ;
                            i++;
                            dr0VarQ = dr0VarQ.u();
                        }
                        Object[] objArr3 = new dr0[16];
                        int i3 = 0;
                        while (dr0VarQ2 != null) {
                            int i4 = i3 + 1;
                            if (objArr3.length < i4) {
                                int length2 = objArr3.length;
                                Object[] objArr4 = new Object[Math.max(i4, length2 * 2)];
                                System.arraycopy(objArr3, 0, objArr4, 0, length2);
                                objArr3 = objArr4;
                            }
                            if (i3 != 0) {
                                System.arraycopy(objArr3, 0, objArr3, 0 + 1, i3 + 0);
                            }
                            objArr3[0] = dr0VarQ2;
                            i3++;
                            dr0VarQ2 = dr0VarQ2.u();
                        }
                        int iMin = Math.min(i - 1, i3 - 1);
                        if (iMin >= 0) {
                            int i5 = 0;
                            while (sm.d(objArr[i5], objArr3[i5])) {
                                if (i5 != iMin) {
                                    i5++;
                                }
                            }
                            return sm.j(((dr0) objArr[i5]).v(), ((dr0) objArr3[i5]).v());
                        }
                        dk.t("Could not find a common ancestor between the two FocusModifiers.");
                    }
                } else {
                    if (tx.c0(t90Var)) {
                        return -1;
                    }
                    if (tx.c0(t90Var2)) {
                        return 1;
                    }
                }
                return 0;
            case 1:
                rl1 rl1VarH = ((tu1) obj).h();
                rl1 rl1VarH2 = ((tu1) obj2).h();
                int iCompare = Float.compare(rl1VarH.a, rl1VarH2.a);
                if (iCompare != 0) {
                    return iCompare;
                }
                int iCompare2 = Float.compare(rl1VarH.b, rl1VarH2.b);
                if (iCompare2 != 0) {
                    return iCompare2;
                }
                int iCompare3 = Float.compare(rl1VarH.d, rl1VarH2.d);
                return iCompare3 != 0 ? iCompare3 : Float.compare(rl1VarH.c, rl1VarH2.c);
            case 2:
                dr0 dr0Var = (dr0) obj;
                dr0 dr0Var2 = (dr0) obj2;
                int iJ = sm.j(dr0Var2.t, dr0Var.t);
                return iJ != 0 ? iJ : sm.j(dr0Var.hashCode(), dr0Var2.hashCode());
            case 3:
                rl1 rl1VarH3 = ((tu1) obj).h();
                rl1 rl1VarH4 = ((tu1) obj2).h();
                int iCompare4 = Float.compare(rl1VarH4.c, rl1VarH3.c);
                if (iCompare4 != 0) {
                    return iCompare4;
                }
                int iCompare5 = Float.compare(rl1VarH3.b, rl1VarH4.b);
                if (iCompare5 != 0) {
                    return iCompare5;
                }
                int iCompare6 = Float.compare(rl1VarH3.d, rl1VarH4.d);
                return iCompare6 != 0 ? iCompare6 : Float.compare(rl1VarH4.a, rl1VarH3.a);
            case 4:
                ic1 ic1Var = (ic1) obj;
                ic1 ic1Var2 = (ic1) obj2;
                int iCompare7 = Float.compare(((rl1) ic1Var.f).b, ((rl1) ic1Var2.f).b);
                return iCompare7 != 0 ? iCompare7 : Float.compare(((rl1) ic1Var.f).d, ((rl1) ic1Var2.f).d);
            case 5:
                return qk.u(Integer.valueOf(((wb) obj).b), Integer.valueOf(((wb) obj2).b));
            case 6:
                return qk.u(Integer.valueOf(((wb) obj).b), Integer.valueOf(((wb) obj2).b));
            case 7:
                String str = (String) obj;
                String str2 = (String) obj2;
                str.getClass();
                str2.getClass();
                int iMin2 = Math.min(str.length(), str2.length());
                for (int i6 = 4; i6 < iMin2; i6++) {
                    char cCharAt = str.charAt(i6);
                    char cCharAt2 = str2.charAt(i6);
                    if (cCharAt != cCharAt2) {
                        if (sm.j(cCharAt, cCharAt2) >= 0) {
                            return 1;
                        }
                        return -1;
                    }
                }
                int length3 = str.length();
                int length4 = str2.length();
                if (length3 == length4) {
                    return 0;
                }
                if (length3 >= length4) {
                    return 1;
                }
                return -1;
            case EstadoUi.Error.$stable /* 8 */:
                dr0 dr0Var3 = (dr0) obj;
                dr0 dr0Var4 = (dr0) obj2;
                int iJ2 = sm.j(dr0Var3.t, dr0Var4.t);
                return iJ2 != 0 ? iJ2 : sm.j(dr0Var3.hashCode(), dr0Var4.hashCode());
            case 9:
                return qk.u((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 10:
                return qk.u((Integer) ((Map.Entry) obj).getKey(), (Integer) ((Map.Entry) obj2).getKey());
            case 11:
                return qk.u(((y22) obj).a, ((y22) obj2).a);
            default:
                return qk.u(((a32) obj).a, ((a32) obj2).a);
        }
    }
}
