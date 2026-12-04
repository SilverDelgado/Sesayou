package defpackage;

import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ao extends oz implements ih1, qp0, ru1, aa2, ts, t71, uj0 {
    public static final v01 P = new v01((byte) 21);
    public zc0 A;
    public final x90 B;
    public jj0 C;
    public nz D;
    public yi1 E;
    public xg0 F;
    public final i21 G;
    public long H;
    public yi1 I;
    public f21 J;
    public boolean K;
    public sk0 L;
    public pz1 M;
    public final v01 N;
    public eh1 O;
    public f21 v;
    public jj0 w;
    public boolean x;
    public String y;
    public boolean z;

    public ao(f21 f21Var, jj0 jj0Var, boolean z, boolean z2, String str, zc0 zc0Var) {
        this.v = f21Var;
        this.w = jj0Var;
        this.x = z;
        this.y = str;
        this.z = z2;
        this.A = zc0Var;
        this.B = new x90(f21Var, 0, new j(1, this, ao.class, "onFocusChange", "onFocusChange(Z)V", 0, (byte) 0));
        int i = ax0.a;
        this.G = new i21(6);
        this.H = 0L;
        f21 f21Var2 = this.v;
        this.J = f21Var2;
        this.K = f21Var2 == null;
        this.N = P;
    }

    @Override // defpackage.uj0
    public final void A() {
        sk0 sk0Var = this.L;
        if (sk0Var != null) {
            sk0Var.M();
        }
    }

    @Override // defpackage.uj0
    public final void D(e7 e7Var, yg1 yg1Var) {
        ArrayList arrayList = (ArrayList) e7Var.c;
        L0();
        if (this.z) {
            sk0 sk0Var = this.L;
            if (sk0Var == null) {
                sk0Var = new sk0(this, (byte) 2);
                this.L = sk0Var;
            }
            zc0 zc0Var = this.A;
            ao aoVar = (ao) sk0Var.g;
            int i = 0;
            if (yg1Var != yg1.g) {
                if (yg1Var != yg1.h || ((lj0) sk0Var.h) == null) {
                    return;
                }
                int size = arrayList.size();
                while (i < size) {
                    lj0 lj0Var = (lj0) arrayList.get(i);
                    if (lj0Var.i && lj0Var != ((lj0) sk0Var.h)) {
                        sk0Var.M();
                        return;
                    }
                    i++;
                }
                return;
            }
            lj0 lj0Var2 = (lj0) sk0Var.h;
            if (lj0Var2 == null) {
                int size2 = arrayList.size();
                for (int i2 = 0; i2 < size2; i2++) {
                    lj0 lj0Var3 = (lj0) arrayList.get(i2);
                    if (!lj0Var3.h && lj0Var3.d) {
                        lj0 lj0Var4 = (lj0) arrayList.get(0);
                        sk0Var.h = lj0Var4;
                        aoVar.K0(lj0Var4.c, true);
                        lj0Var4.i = true;
                        return;
                    }
                }
                return;
            }
            long j = lj0Var2.c;
            int size3 = arrayList.size();
            for (int i3 = 0; i3 < size3; i3++) {
                lj0 lj0Var5 = (lj0) arrayList.get(i3);
                if (lj0Var5.h && lj0Var5.d) {
                    if (Math.abs(x71.c(x71.d(((lj0) arrayList.get(0)).c, j))) > ((ye2) wa2.i(aoVar, xs.t)).d()) {
                        sk0Var.M();
                        return;
                    }
                    return;
                }
            }
            int size4 = arrayList.size();
            for (int i4 = 0; i4 < size4; i4++) {
                lj0 lj0Var6 = (lj0) arrayList.get(i4);
                if (lj0Var6.i || !lj0Var6.h || lj0Var6.d) {
                    int size5 = arrayList.size();
                    while (i < size5) {
                        if (((lj0) arrayList.get(i)).i) {
                            sk0Var.M();
                            return;
                        }
                        i++;
                    }
                    return;
                }
            }
            ((lj0) arrayList.get(0)).i = true;
            aoVar.J0(j, true);
            zc0Var.a();
            sk0Var.h = null;
        }
    }

    @Override // defpackage.ih1
    public final void H(xg1 xg1Var, yg1 yg1Var, long j) {
        long j2 = ((j >> 33) << 32) | (((j << 32) >> 33) & 4294967295L);
        this.H = (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L);
        L0();
        boolean z = this.z;
        yg1 yg1Var2 = yg1.g;
        gv gvVar = null;
        byte b = 1;
        byte b2 = 0;
        if (z && yg1Var == yg1Var2) {
            int i = xg1Var.f;
            if (i == 4) {
                wi2.v(s0(), null, new p(this, gvVar, b2), 3);
            } else if (i == 5) {
                wi2.v(s0(), null, new p(this, gvVar, b), 3);
            }
        }
        if (yg1Var != yg1Var2) {
            if (yg1Var != yg1.h || this.O == null) {
                return;
            }
            List list = xg1Var.a;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                eh1 eh1Var = (eh1) list.get(i2);
                if (eh1Var.b() && eh1Var != this.O) {
                    this.O = null;
                    I0(false);
                    return;
                }
            }
            return;
        }
        eh1 eh1Var2 = this.O;
        if (eh1Var2 == null) {
            if (m32.c(xg1Var, true)) {
                eh1 eh1Var3 = (eh1) xg1Var.a.get(0);
                eh1Var3.a();
                this.O = eh1Var3;
                if (this.z) {
                    K0(eh1Var3.c, false);
                    return;
                }
                return;
            }
            return;
        }
        List list2 = xg1Var.a;
        int size2 = list2.size();
        for (int i3 = 0; i3 < size2; i3++) {
            if (!za1.i((eh1) list2.get(i3))) {
                long jY = to1.Q(this).C.Y(((ye2) wa2.i(this, xs.t)).g());
                float fMax = Math.max(0.0f, Float.intBitsToFloat((int) (jY >> 32)) - ((int) (j >> 32))) / 2.0f;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Math.max(0.0f, Float.intBitsToFloat((int) (jY & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f)) & 4294967295L) | (Float.floatToRawIntBits(fMax) << 32);
                int size3 = list2.size();
                for (int i4 = 0; i4 < size3; i4++) {
                    eh1 eh1Var4 = (eh1) list2.get(i4);
                    if (eh1Var4.b() || za1.D(eh1Var4, j, jFloatToRawIntBits)) {
                        this.O = null;
                        I0(false);
                        return;
                    }
                }
                return;
            }
        }
        ((eh1) list2.get(0)).a();
        if (this.z) {
            J0(eh1Var2.c, false);
            this.A.a();
        }
        this.O = null;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0073 A[LOOP:0: B:16:0x0037->B:26:0x0073, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0076 A[EDGE_INSN: B:30:0x0076->B:27:0x0076 BREAK  A[LOOP:0: B:16:0x0037->B:26:0x0073], SYNTHETIC] */
    public final void H0() {
        f21 f21Var = this.v;
        i21 i21Var = this.G;
        if (f21Var != null) {
            yi1 yi1Var = this.E;
            if (yi1Var != null) {
                f21Var.b(new xi1(yi1Var));
            }
            yi1 yi1Var2 = this.I;
            if (yi1Var2 != null) {
                f21Var.b(new xi1(yi1Var2));
            }
            xg0 xg0Var = this.F;
            if (xg0Var != null) {
                f21Var.b(new yg0(xg0Var));
            }
            Object[] objArr = i21Var.c;
            long[] jArr = i21Var.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i != length) {
                            break;
                            break;
                        }
                        i++;
                    } else {
                        int i2 = 8 - ((~(i - length)) >>> 31);
                        for (int i3 = 0; i3 < i2; i3++) {
                            if ((255 & j) < 128) {
                                f21Var.b(new xi1((yi1) objArr[(i << 3) + i3]));
                            }
                            j >>= 8;
                        }
                        if (i2 != 8) {
                            break;
                        } else if (i != length) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
            }
        }
        this.E = null;
        this.I = null;
        this.F = null;
        i21Var.a();
    }

    public final void I0(boolean z) {
        f21 f21Var = this.v;
        if (f21Var != null) {
            pz1 pz1Var = this.M;
            gv gvVar = null;
            if (pz1Var == null || !pz1Var.b()) {
                yi1 yi1Var = z ? this.I : this.E;
                if (yi1Var != null) {
                    xi1 xi1Var = new xi1(yi1Var);
                    mn0 mn0Var = (mn0) ((ev) s0()).f.u(o3.V);
                    wi2.v(s0(), null, new k(f21Var, xi1Var, mn0Var != null ? mn0Var.D(new h((Object) f21Var, (Object) xi1Var, (byte) 0)) : null, gvVar, (byte) 0), 3);
                }
            } else {
                pz1 pz1Var2 = this.M;
                if (pz1Var2 != null) {
                    pz1Var2.d(null);
                }
            }
            if (z) {
                this.I = null;
            } else {
                this.E = null;
            }
        }
    }

    @Override // defpackage.t71
    public final void J() {
        if (this.x) {
            u71.n(this, new g(this, (byte) 0));
        }
    }

    public final void J0(long j, boolean z) {
        f21 f21Var = this.v;
        if (f21Var != null) {
            pz1 pz1Var = this.M;
            if (pz1Var == null || !pz1Var.b()) {
                yi1 yi1Var = z ? this.I : this.E;
                if (yi1Var != null) {
                    wi2.v(s0(), null, new m(yi1Var, f21Var, (gv) null), 3);
                }
            } else {
                pz1Var.d(null);
                wi2.v(s0(), null, new l((Object) pz1Var, j, f21Var, (gv) null, (byte) 0), 3);
            }
            if (z) {
                this.I = null;
            } else {
                this.E = null;
            }
        }
    }

    public final void K0(long j, boolean z) {
        f21 f21Var = this.v;
        if (f21Var != null) {
            yi1 yi1Var = new yi1(j);
            ul1 ul1Var = new ul1();
            qa1.l(this, bs1.u, new q(ul1Var, (byte) 6));
            if (!ul1Var.f) {
                int i = bo.b;
                ViewParent parent = wa2.A(this).getParent();
                while (parent != null && (parent instanceof ViewGroup)) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (!viewGroup.shouldDelayChildPressedState()) {
                        parent = viewGroup.getParent();
                    }
                }
                if (z) {
                    this.I = yi1Var;
                } else {
                    this.E = yi1Var;
                }
                wi2.v(s0(), null, new m(f21Var, yi1Var, (gv) null), 3);
                return;
            }
            this.M = wi2.v(s0(), null, new n(f21Var, yi1Var, z, this, null), 3);
        }
    }

    public final void L0() {
        if (this.D != null) {
            return;
        }
        jj0 jj0Var = this.x ? this.C : this.w;
        if (jj0Var != null) {
            f21 f21Var = this.v;
            if (f21Var == null) {
                f21Var = new f21();
                this.v = f21Var;
            }
            this.B.J0(f21Var);
            f21 f21Var2 = this.v;
            f21Var2.getClass();
            nz nzVarA = jj0Var.a(f21Var2);
            E0(nzVarA);
            this.D = nzVarA;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.qp0
    public final boolean S(KeyEvent keyEvent) {
        boolean z;
        int iNumberOfTrailingZeros;
        Object obj;
        L0();
        long jT = np0.t(keyEvent);
        boolean z2 = this.z;
        i21 i21Var = this.G;
        int i = 1;
        if (z2 && np0.y(keyEvent) == 2 && vy0.H(keyEvent)) {
            if (!i21Var.b(jT)) {
                yi1 yi1Var = new yi1(this.H);
                i21Var.f(jT, yi1Var);
                if (this.v == null) {
                    return true;
                }
                wi2.v(s0(), null, new o(this, yi1Var, null, (byte) 2), 3);
                return true;
            }
        } else if (this.z && np0.y(keyEvent) == 1 && vy0.H(keyEvent)) {
            i21Var.getClass();
            int iHashCode = Long.hashCode(jT) * (-862048943);
            int i2 = iHashCode ^ (iHashCode << 16);
            int i3 = i2 & 127;
            int i4 = i21Var.d;
            int i5 = (i2 >>> 7) & i4;
            int i6 = 0;
            loop0: while (true) {
                long[] jArr = i21Var.a;
                int i7 = i5 >> 3;
                int i8 = (i5 & 7) << 3;
                z = i;
                long j = (((-i8) >> 63) & (jArr[i7 + i] << (64 - i8))) | (jArr[i7] >>> i8);
                long j2 = (((long) i3) * 72340172838076673L) ^ j;
                long j3 = -9187201950435737472L;
                long j4 = (~j2) & (j2 - 72340172838076673L) & (-9187201950435737472L);
                while (j4 != 0) {
                    iNumberOfTrailingZeros = (i5 + (Long.numberOfTrailingZeros(j4) >> 3)) & i4;
                    long j5 = j3;
                    if (i21Var.b[iNumberOfTrailingZeros] == jT) {
                        break loop0;
                    }
                    j4 &= j4 - 1;
                    j3 = j5;
                }
                if ((j & ((~j) << 6) & j3) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i6 += 8;
                i5 = (i5 + i6) & i4;
                i = z ? 1 : 0;
            }
            if (iNumberOfTrailingZeros >= 0) {
                i21Var.e--;
                long[] jArr2 = i21Var.a;
                int i9 = i21Var.d;
                int i10 = iNumberOfTrailingZeros >> 3;
                int i11 = (iNumberOfTrailingZeros & 7) << 3;
                long j6 = (jArr2[i10] & (~(255 << i11))) | (254 << i11);
                jArr2[i10] = j6;
                jArr2[(((iNumberOfTrailingZeros - 7) & i9) + (i9 & 7)) >> 3] = j6;
                Object[] objArr = i21Var.c;
                obj = objArr[iNumberOfTrailingZeros];
                objArr[iNumberOfTrailingZeros] = null;
            } else {
                obj = null;
            }
            yi1 yi1Var2 = (yi1) obj;
            if (yi1Var2 != null) {
                if (this.v != null) {
                    wi2.v(s0(), null, new o(this, yi1Var2, null, (byte) 3), 3);
                }
                this.A.a();
            }
            if (yi1Var2 != null) {
                return z;
            }
            return false;
        }
        return false;
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
        String str = this.y;
        g gVar = new g(this, (byte) 1);
        hp0[] hp0VarArr = zu1.a;
        bv1Var.a(ou1.b, new t0(str, gVar));
        if (this.z) {
            this.B.e0(bv1Var);
        } else {
            bv1Var.a(xu1.j, nc2.a);
        }
    }

    @Override // defpackage.ih1
    public final void f0() {
        xg0 xg0Var;
        f21 f21Var = this.v;
        if (f21Var != null && (xg0Var = this.F) != null) {
            f21Var.b(new yg0(xg0Var));
        }
        this.F = null;
        if (this.O != null) {
            this.O = null;
            I0(false);
        }
    }

    @Override // defpackage.ru1
    public final boolean h0() {
        return true;
    }

    @Override // defpackage.qp0
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.aa2
    public final Object p() {
        return this.N;
    }

    @Override // defpackage.o01
    public final boolean t0() {
        return false;
    }

    @Override // defpackage.o01
    public final void w0() {
        J();
        if (!this.K) {
            L0();
        }
        if (this.z) {
            E0(this.B);
        }
    }

    @Override // defpackage.o01
    public final void x0() {
        H0();
        if (this.J == null) {
            this.v = null;
        }
        nz nzVar = this.D;
        if (nzVar != null) {
            F0(nzVar);
        }
        this.D = null;
    }
}
