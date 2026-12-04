package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class r8 {
    public static final k40 a = new k40(q5.o, (byte) 0);
    public static final k40 b = new k40(q5.n, (byte) 0);

    /* JADX WARN: Code duplicated, block: B:100:0x0222  */
    /* JADX WARN: Code duplicated, block: B:101:0x0226  */
    /* JADX WARN: Code duplicated, block: B:103:0x024c  */
    /* JADX WARN: Code duplicated, block: B:106:0x0256  */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:26:0x0046  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x0058  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:51:0x0100  */
    /* JADX WARN: Code duplicated, block: B:54:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0112  */
    /* JADX WARN: Code duplicated, block: B:58:0x011a  */
    /* JADX WARN: Code duplicated, block: B:59:0x011c  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134  */
    /* JADX WARN: Code duplicated, block: B:66:0x0150  */
    /* JADX WARN: Code duplicated, block: B:67:0x0152  */
    /* JADX WARN: Code duplicated, block: B:70:0x0158  */
    /* JADX WARN: Code duplicated, block: B:71:0x015a  */
    /* JADX WARN: Code duplicated, block: B:77:0x0176  */
    /* JADX WARN: Code duplicated, block: B:80:0x0195  */
    /* JADX WARN: Code duplicated, block: B:81:0x0197  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:89:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:97:0x01fc  */
    public static final void a(gi1 gi1Var, zc0 zc0Var, hi1 hi1Var, uq uqVar, he0 he0Var, int i, int i2) {
        int i3;
        zc0 zc0Var2;
        hi1 hi1Var2;
        boolean z;
        zc0 zc0Var3;
        el1 el1VarR;
        zc0 zc0Var4;
        View view;
        yz yzVar;
        String str;
        mq0 mq0Var;
        fe0 fe0VarF;
        d31 d31VarQ;
        Object objL;
        Object obj;
        Object obj2;
        UUID uuid;
        boolean zBooleanValue;
        Object objL2;
        int i4;
        String str2;
        boolean z2;
        di1 di1Var;
        int i5;
        boolean z3;
        int i6;
        boolean z4;
        boolean zF;
        Object objL3;
        boolean z5;
        boolean z6;
        boolean zF2;
        Object objL4;
        boolean z7;
        boolean z8;
        Object obj3;
        boolean zH;
        Object obj4;
        boolean zH2;
        Object obj5;
        boolean zH3;
        Object obj6;
        zc0 zc0Var5;
        int i7;
        int i8;
        gi1 gi1Var2 = gi1Var;
        he0Var.X(-1772091631);
        if ((i & 6) == 0) {
            i3 = (he0Var.f(gi1Var2) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i9 = i2 & 2;
        if (i9 == 0) {
            if ((i & 48) == 0) {
                zc0Var2 = zc0Var;
                i3 |= he0Var.h(zc0Var2) ? 32 : 16;
            }
            if ((i & 384) == 0) {
                hi1Var2 = hi1Var;
                if (he0Var.f(hi1Var2)) {
                    i8 = 256;
                } else {
                    i8 = 128;
                }
                i3 |= i8;
            } else {
                hi1Var2 = hi1Var;
            }
            if ((i & 3072) == 0) {
                if (he0Var.h(uqVar)) {
                    i7 = 2048;
                } else {
                    i7 = 1024;
                }
                i3 |= i7;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (he0Var.O(i3 & 1, z)) {
                if (i9 != 0) {
                    zc0Var4 = null;
                } else {
                    zc0Var4 = zc0Var2;
                }
                view = (View) he0Var.j(r5.f);
                yzVar = (yz) he0Var.j(xs.h);
                str = (String) he0Var.j(a);
                mq0Var = (mq0) he0Var.j(xs.n);
                fe0VarF = sm.F(he0Var);
                d31VarQ = u71.q(uqVar, he0Var);
                Object[] objArr = new Object[0];
                objL = he0Var.L();
                obj = fs.a;
                obj2 = objL;
                if (objL == obj) {
                    Object obj7 = q5.p;
                    he0Var.g0(obj7);
                    obj2 = obj7;
                }
                uuid = (UUID) na1.p(Arrays.copyOf(objArr, 0), d91.q, (zc0) obj2, he0Var, 3456);
                zBooleanValue = ((Boolean) he0Var.j(b)).booleanValue();
                objL2 = he0Var.L();
                if (objL2 == obj) {
                    i4 = i3;
                    str2 = str;
                    z2 = true;
                    di1 di1Var2 = new di1(zc0Var4, hi1Var2, str2, view, yzVar, gi1Var2, uuid, zBooleanValue);
                    gi1Var2 = gi1Var2;
                    di1Var2.n(fe0VarF, new uq(-297523940, true, new q8(di1Var2, d31VarQ, true ? 1 : 0)));
                    he0Var.g0(di1Var2);
                    objL2 = di1Var2;
                } else {
                    i4 = i3;
                    str2 = str;
                    z2 = true;
                }
                di1Var = (di1) objL2;
                boolean zH4 = he0Var.h(di1Var);
                i5 = i4 & 112;
                if (i5 == 32) {
                    z3 = z2;
                } else {
                    z3 = false;
                }
                boolean z9 = zH4 | z3;
                i6 = i4 & 896;
                if (i6 == 256) {
                    z4 = z2;
                } else {
                    z4 = false;
                }
                zF = z9 | z4 | he0Var.f(str2) | he0Var.d(mq0Var.ordinal());
                objL3 = he0Var.L();
                if (zF || objL3 == obj) {
                    Object k8Var = new k8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                    he0Var.g0(k8Var);
                    objL3 = k8Var;
                }
                qk.c(di1Var, (kd0) objL3, he0Var);
                boolean zH5 = he0Var.h(di1Var);
                if (i5 == 32) {
                    z5 = z2;
                } else {
                    z5 = false;
                }
                boolean z10 = zH5 | z5;
                if (i6 == 256) {
                    z6 = z2;
                } else {
                    z6 = false;
                }
                zF2 = z10 | z6 | he0Var.f(str2) | he0Var.d(mq0Var.ordinal());
                objL4 = he0Var.L();
                if (zF2 || objL4 == obj) {
                    Object l8Var = new l8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                    he0Var.g0(l8Var);
                    objL4 = l8Var;
                }
                qk.j((zc0) objL4, he0Var);
                boolean zH6 = he0Var.h(di1Var);
                if ((i4 & 14) == 4) {
                    z7 = z2;
                } else {
                    z7 = false;
                }
                z8 = zH6 | z7;
                Object objL5 = he0Var.L();
                obj3 = objL5;
                if (z8 == 0 || objL5 == obj) {
                    Object h8Var = new h8(di1Var, gi1Var2, (byte) 2);
                    he0Var.g0(h8Var);
                    obj3 = h8Var;
                }
                qk.c(gi1Var2, (kd0) obj3, he0Var);
                zH = he0Var.h(di1Var);
                Object objL6 = he0Var.L();
                obj4 = objL6;
                if (zH || objL6 == obj) {
                    Object iVar = new i(di1Var, null, (byte) 3);
                    he0Var.g0(iVar);
                    obj4 = iVar;
                }
                qk.e((od0) obj4, he0Var, di1Var);
                zH2 = he0Var.h(di1Var);
                Object objL7 = he0Var.L();
                obj5 = objL7;
                if (zH2 || objL7 == obj) {
                    Object n8Var = new n8(di1Var, (byte) 0);
                    he0Var.g0(n8Var);
                    obj5 = n8Var;
                }
                p01 p01VarY = wi2.y(m01.a, (kd0) obj5);
                zH3 = he0Var.h(di1Var) | he0Var.d(mq0Var.ordinal());
                Object objL8 = he0Var.L();
                obj6 = objL8;
                if (zH3 || objL8 == obj) {
                    Object o8Var = new o8(di1Var, mq0Var);
                    he0Var.g0(o8Var);
                    obj6 = o8Var;
                }
                cz0 cz0Var = (cz0) obj6;
                int iHashCode = Long.hashCode(he0Var.T);
                xe1 xe1VarL = he0Var.l();
                p01 p01VarI = to1.I(he0Var, p01VarY);
                zr.d.getClass();
                zc0Var5 = yr.b;
                he0Var.Z();
                if (he0Var.S) {
                    he0Var.k(zc0Var5);
                } else {
                    he0Var.j0();
                }
                dw1.z(yr.e, he0Var, cz0Var);
                dw1.z(yr.d, he0Var, xe1VarL);
                dw1.z(yr.f, he0Var, Integer.valueOf(iHashCode));
                dw1.w(he0Var, yr.g);
                dw1.z(yr.c, he0Var, p01VarI);
                he0Var.p(z2);
                zc0Var3 = zc0Var4;
            } else {
                he0Var.R();
                zc0Var3 = zc0Var2;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new p8(gi1Var2, zc0Var3, hi1Var, uqVar, i, i2);
            }
        }
        i3 |= 48;
        zc0Var2 = zc0Var;
        if ((i & 384) == 0) {
            hi1Var2 = hi1Var;
            if (he0Var.f(hi1Var2)) {
                i8 = 256;
            } else {
                i8 = 128;
            }
            i3 |= i8;
        } else {
            hi1Var2 = hi1Var;
        }
        if ((i & 3072) == 0) {
            if (he0Var.h(uqVar)) {
                i7 = 2048;
            } else {
                i7 = 1024;
            }
            i3 |= i7;
        }
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (he0Var.O(i3 & 1, z)) {
            if (i9 != 0) {
                zc0Var4 = null;
            } else {
                zc0Var4 = zc0Var2;
            }
            view = (View) he0Var.j(r5.f);
            yzVar = (yz) he0Var.j(xs.h);
            str = (String) he0Var.j(a);
            mq0Var = (mq0) he0Var.j(xs.n);
            fe0VarF = sm.F(he0Var);
            d31VarQ = u71.q(uqVar, he0Var);
            Object[] objArr2 = new Object[0];
            objL = he0Var.L();
            obj = fs.a;
            obj2 = objL;
            if (objL == obj) {
                Object obj8 = q5.p;
                he0Var.g0(obj8);
                obj2 = obj8;
            }
            uuid = (UUID) na1.p(Arrays.copyOf(objArr2, 0), d91.q, (zc0) obj2, he0Var, 3456);
            zBooleanValue = ((Boolean) he0Var.j(b)).booleanValue();
            objL2 = he0Var.L();
            if (objL2 == obj) {
                i4 = i3;
                str2 = str;
                z2 = true;
                di1 di1Var3 = new di1(zc0Var4, hi1Var2, str2, view, yzVar, gi1Var2, uuid, zBooleanValue);
                gi1Var2 = gi1Var2;
                di1Var3.n(fe0VarF, new uq(-297523940, true, new q8(di1Var3, d31VarQ, true ? 1 : 0)));
                he0Var.g0(di1Var3);
                objL2 = di1Var3;
            } else {
                i4 = i3;
                str2 = str;
                z2 = true;
            }
            di1Var = (di1) objL2;
            boolean zH7 = he0Var.h(di1Var);
            i5 = i4 & 112;
            if (i5 == 32) {
                z3 = z2;
            } else {
                z3 = false;
            }
            boolean z11 = zH7 | z3;
            i6 = i4 & 896;
            if (i6 == 256) {
                z4 = z2;
            } else {
                z4 = false;
            }
            zF = z11 | z4 | he0Var.f(str2) | he0Var.d(mq0Var.ordinal());
            objL3 = he0Var.L();
            if (zF) {
                Object k8Var2 = new k8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                he0Var.g0(k8Var2);
                objL3 = k8Var2;
            } else {
                Object k8Var3 = new k8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                he0Var.g0(k8Var3);
                objL3 = k8Var3;
            }
            qk.c(di1Var, (kd0) objL3, he0Var);
            boolean zH8 = he0Var.h(di1Var);
            if (i5 == 32) {
                z5 = z2;
            } else {
                z5 = false;
            }
            boolean z12 = zH8 | z5;
            if (i6 == 256) {
                z6 = z2;
            } else {
                z6 = false;
            }
            zF2 = z12 | z6 | he0Var.f(str2) | he0Var.d(mq0Var.ordinal());
            objL4 = he0Var.L();
            if (zF2) {
                Object l8Var2 = new l8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                he0Var.g0(l8Var2);
                objL4 = l8Var2;
            } else {
                Object l8Var3 = new l8(di1Var, zc0Var4, hi1Var, str2, mq0Var);
                he0Var.g0(l8Var3);
                objL4 = l8Var3;
            }
            qk.j((zc0) objL4, he0Var);
            boolean zH9 = he0Var.h(di1Var);
            if ((i4 & 14) == 4) {
                z7 = z2;
            } else {
                z7 = false;
            }
            z8 = zH9 | z7;
            Object objL9 = he0Var.L();
            obj3 = objL9;
            if (z8 == 0) {
                Object h8Var2 = new h8(di1Var, gi1Var2, (byte) 2);
                he0Var.g0(h8Var2);
                obj3 = h8Var2;
            } else {
                Object h8Var3 = new h8(di1Var, gi1Var2, (byte) 2);
                he0Var.g0(h8Var3);
                obj3 = h8Var3;
            }
            qk.c(gi1Var2, (kd0) obj3, he0Var);
            zH = he0Var.h(di1Var);
            Object objL10 = he0Var.L();
            obj4 = objL10;
            if (zH) {
                Object iVar2 = new i(di1Var, null, (byte) 3);
                he0Var.g0(iVar2);
                obj4 = iVar2;
            } else {
                Object iVar3 = new i(di1Var, null, (byte) 3);
                he0Var.g0(iVar3);
                obj4 = iVar3;
            }
            qk.e((od0) obj4, he0Var, di1Var);
            zH2 = he0Var.h(di1Var);
            Object objL11 = he0Var.L();
            obj5 = objL11;
            if (zH2) {
                Object n8Var2 = new n8(di1Var, (byte) 0);
                he0Var.g0(n8Var2);
                obj5 = n8Var2;
            } else {
                Object n8Var3 = new n8(di1Var, (byte) 0);
                he0Var.g0(n8Var3);
                obj5 = n8Var3;
            }
            p01 p01VarY2 = wi2.y(m01.a, (kd0) obj5);
            zH3 = he0Var.h(di1Var) | he0Var.d(mq0Var.ordinal());
            Object objL12 = he0Var.L();
            obj6 = objL12;
            if (zH3) {
                Object o8Var2 = new o8(di1Var, mq0Var);
                he0Var.g0(o8Var2);
                obj6 = o8Var2;
            } else {
                Object o8Var3 = new o8(di1Var, mq0Var);
                he0Var.g0(o8Var3);
                obj6 = o8Var3;
            }
            cz0 cz0Var2 = (cz0) obj6;
            int iHashCode2 = Long.hashCode(he0Var.T);
            xe1 xe1VarL2 = he0Var.l();
            p01 p01VarI2 = to1.I(he0Var, p01VarY2);
            zr.d.getClass();
            zc0Var5 = yr.b;
            he0Var.Z();
            if (he0Var.S) {
                he0Var.k(zc0Var5);
            } else {
                he0Var.j0();
            }
            dw1.z(yr.e, he0Var, cz0Var2);
            dw1.z(yr.d, he0Var, xe1VarL2);
            dw1.z(yr.f, he0Var, Integer.valueOf(iHashCode2));
            dw1.w(he0Var, yr.g);
            dw1.z(yr.c, he0Var, p01VarI2);
            he0Var.p(z2);
            zc0Var3 = zc0Var4;
        } else {
            he0Var.R();
            zc0Var3 = zc0Var2;
        }
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new p8(gi1Var2, zc0Var3, hi1Var, uqVar, i, i2);
        }
    }

    public static final boolean b(View view) {
        ViewGroup.LayoutParams layoutParams = view.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        return (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
    }
}
