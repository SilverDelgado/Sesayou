package defpackage;

import android.os.Handler;
import android.view.ViewGroup;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rr0 implements nr {
    public final dr0 f;
    public ns g;
    public m12 h;
    public int i;
    public int j;
    public final x21 k;
    public final x21 l;
    public final lr0 m;
    public final ir0 n;
    public final x21 o;
    public final l12 p;
    public final x21 q;
    public final f31 r;
    public int s;
    public int t;
    public final String u;

    public rr0(dr0 dr0Var, m12 m12Var) {
        this.f = dr0Var;
        this.h = m12Var;
        long[] jArr = ir1.a;
        this.k = new x21();
        this.l = new x21();
        this.m = new lr0(this);
        this.n = new ir0(this);
        this.o = new x21();
        this.p = new l12();
        this.q = new x21();
        this.r = new f31(new Object[16]);
        this.u = "Asking for intrinsic measurements of SubcomposeLayout layouts is not supported. This includes components that are built on top of SubcomposeLayout, such as lazy lists, BoxWithConstraints, TabRow, etc. To mitigate this:\n- if intrinsic measurements are used to achieve 'match parent' sizing, consider replacing the parent of the component with a custom layout which controls the order in which children are measured, making intrinsic measurement not needed\n- adding a size modifier to the component, in order to fast return the queried intrinsic measurement.";
    }

    public static void d(jr0 jr0Var) {
        y21 y21Var;
        se1 se1Var = jr0Var.f;
        if (se1Var != null) {
            se1Var.h.set(ue1.g);
            im1 im1Var = se1Var.k;
            if (im1Var.d.h()) {
                y21Var = im1Var.d;
                y21 y21Var2 = jr1.a;
                im1Var.d = new y21();
                im1Var.c.g();
            } else {
                y21Var = null;
            }
            im1Var.b();
            ss ssVar = se1Var.a;
            ssVar.v = null;
            if (y21Var != null) {
                ssVar.z.k = y21Var;
                ssVar.B = (byte) 2;
            }
            jr0Var.f = null;
            ss ssVar2 = jr0Var.c;
            if (ssVar2 != null) {
                ssVar2.m();
            }
            jr0Var.c = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:17:0x004f A[LOOP:0: B:5:0x0014->B:17:0x004f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:21:0x0052 A[EDGE_INSN: B:21:0x0052->B:18:0x0052 BREAK  A[LOOP:0: B:5:0x0014->B:17:0x004f], SYNTHETIC] */
    @Override // defpackage.nr
    public final void a() {
        ss ssVar;
        dr0 dr0Var = this.f;
        dr0Var.u = true;
        x21 x21Var = this.k;
        Object[] objArr = x21Var.c;
        long[] jArr = x21Var.a;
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
                        if ((255 & j) < 128 && (ssVar = ((jr0) objArr[(i << 3) + i3]).c) != null) {
                            ssVar.m();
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
        dr0Var.P();
        dr0Var.u = false;
        x21Var.a();
        this.l.a();
        this.t = 0;
        this.s = 0;
        this.o.a();
        h();
    }

    @Override // defpackage.nr
    public final void b() {
        i(true);
    }

    public final void c(jr0 jr0Var, boolean z) {
        se1 se1Var = jr0Var.f;
        if (se1Var != null) {
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                dr0 dr0Var = this.f;
                dr0Var.u = true;
                if (z) {
                    while (!se1Var.c()) {
                        try {
                            se1Var.e(new dk((byte) 23));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                se1Var.a();
                jr0Var.f = null;
                dr0Var.u = false;
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            } catch (Throwable th2) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                throw th2;
            }
        }
    }

    public final h12 e(Object obj) {
        return !this.f.H() ? new or0() : new pr0(this, obj);
    }

    public final void f(int i) {
        boolean z;
        boolean z2 = false;
        this.s = 0;
        List listO = this.f.o();
        o21 o21Var = (o21) listO;
        int i2 = (((f31) o21Var.g).h - this.t) - 1;
        if (i <= i2) {
            this.p.clear();
            if (i <= i2) {
                int i3 = i;
                while (true) {
                    Object objG = this.k.g((dr0) o21Var.get(i3));
                    objG.getClass();
                    ((r21) this.p.g).a(((jr0) objG).a);
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.h.f(this.p);
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            z = false;
            while (i2 >= i) {
                try {
                    dr0 dr0Var = (dr0) ((o21) listO).get(i2);
                    Object objG2 = this.k.g(dr0Var);
                    objG2.getClass();
                    jr0 jr0Var = (jr0) objG2;
                    Object obj = jr0Var.a;
                    if (((r21) this.p.g).c(obj)) {
                        this.s++;
                        if (((Boolean) jr0Var.g.getValue()).booleanValue()) {
                            hr0 hr0Var = dr0Var.K;
                            bz0 bz0Var = hr0Var.p;
                            br0 br0Var = br0.h;
                            bz0Var.q = br0Var;
                            ux0 ux0Var = hr0Var.q;
                            if (ux0Var != null) {
                                ux0Var.o = br0Var;
                            }
                            l(jr0Var, false);
                            if (jr0Var.h) {
                                z = true;
                            }
                        }
                    } else {
                        dr0 dr0Var2 = this.f;
                        dr0Var2.u = true;
                        this.k.l(dr0Var);
                        ss ssVar = jr0Var.c;
                        if (ssVar != null) {
                            ssVar.m();
                        }
                        this.f.Q(i2, 1);
                        dr0Var2.u = false;
                    }
                    this.l.l(obj);
                    i2--;
                } catch (Throwable th) {
                    ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                    throw th;
                }
            }
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
        } else {
            z = false;
        }
        if (z) {
            synchronized (dy1.c) {
                y21 y21Var = dy1.j.h;
                if (y21Var != null && y21Var.h()) {
                    z2 = true;
                }
            }
            if (z2) {
                dy1.c();
            }
        }
        h();
    }

    public final void g(Object obj) {
        h();
        dr0 dr0Var = (dr0) this.o.l(obj);
        dr0 dr0Var2 = this.f;
        if (dr0Var != null) {
            if (this.t <= 0) {
                kk0.b("No pre-composed items to dispose");
            }
            int i = ((f31) ((o21) dr0Var2.o()).g).i(dr0Var);
            if (i < ((f31) ((o21) dr0Var2.o()).g).h - this.t) {
                kk0.b("Item is not in pre-composed item range");
            }
            this.s++;
            this.t--;
            jr0 jr0Var = (jr0) this.k.g(dr0Var);
            if (jr0Var != null) {
                d(jr0Var);
            }
            int i2 = (((f31) ((o21) dr0Var2.o()).g).h - this.t) - this.s;
            j(i, i2);
            f(i2);
        }
        if (this.r.h(obj)) {
            dr0.V(dr0Var2, true, 6);
        }
    }

    public final void h() {
        int i = ((f31) ((o21) this.f.o()).g).h;
        x21 x21Var = this.k;
        if (x21Var.e != i) {
            kk0.a("Inconsistency between the count of nodes tracked by the state (" + x21Var.e + ") and the children count on the SubcomposeLayout (" + i + "). Are you trying to use the state of the disposed SubcomposeLayout?");
        }
        if ((i - this.s) - this.t < 0) {
            StringBuilder sbQ = hz1.q(i, "Incorrect state. Total children ", ". Reusable children ");
            sbQ.append(this.s);
            sbQ.append(". Precomposed children ");
            sbQ.append(this.t);
            kk0.a(sbQ.toString());
        }
        x21 x21Var2 = this.o;
        if (x21Var2.e == this.t) {
            return;
        }
        kk0.a("Incorrect state. Precomposed children " + this.t + ". Map size " + x21Var2.e);
    }

    public final void i(boolean z) {
        this.t = 0;
        this.o.a();
        List listO = this.f.o();
        int i = ((f31) ((o21) listO).g).h;
        if (this.s != i) {
            this.s = i;
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            for (int i2 = 0; i2 < i; i2++) {
                try {
                    dr0 dr0Var = (dr0) ((o21) listO).get(i2);
                    jr0 jr0Var = (jr0) this.k.g(dr0Var);
                    if (jr0Var != null && ((Boolean) jr0Var.g.getValue()).booleanValue()) {
                        hr0 hr0Var = dr0Var.K;
                        bz0 bz0Var = hr0Var.p;
                        br0 br0Var = br0.h;
                        bz0Var.q = br0Var;
                        ux0 ux0Var = hr0Var.q;
                        if (ux0Var != null) {
                            ux0Var.o = br0Var;
                        }
                        l(jr0Var, z);
                        jr0Var.a = to1.l;
                    }
                } catch (Throwable th) {
                    ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                    throw th;
                }
            }
            ib1.s(ux1VarJ, ux1VarL, kd0VarE);
            this.l.a();
        }
        h();
    }

    public final void j(int i, int i2) {
        dr0 dr0Var = this.f;
        dr0Var.u = true;
        dr0Var.L(i, i2, 1);
        dr0Var.u = false;
    }

    public final void k(Object obj, od0 od0Var, boolean z) {
        dr0 dr0Var = this.f;
        if (dr0Var.H()) {
            h();
            if (this.l.c(obj)) {
                return;
            }
            this.q.l(obj);
            x21 x21Var = this.o;
            Object objG = x21Var.g(obj);
            if (objG == null) {
                objG = n(obj);
                if (objG != null) {
                    j(((f31) ((o21) dr0Var.o()).g).i(objG), ((f31) ((o21) dr0Var.o()).g).h);
                    this.t++;
                } else {
                    int i = ((f31) ((o21) dr0Var.o()).g).h;
                    dr0 dr0Var2 = new dr0(2);
                    dr0Var.u = true;
                    dr0Var.B(i, dr0Var2);
                    dr0Var.u = false;
                    this.t++;
                    objG = dr0Var2;
                }
                x21Var.n(obj, objG);
            }
            m((dr0) objG, obj, z, od0Var);
        }
    }

    public final void l(jr0 jr0Var, boolean z) {
        ss ssVar;
        if (z || !jr0Var.h) {
            jr0Var.g = u71.m(Boolean.FALSE);
        } else {
            jr0Var.g.setValue(Boolean.FALSE);
        }
        if (jr0Var.f != null) {
            d(jr0Var);
            return;
        }
        if (z) {
            ss ssVar2 = jr0Var.c;
            if (ssVar2 != null) {
                ssVar2.l();
                return;
            }
            return;
        }
        va1 va1VarM8getOutOfFrameExecutor = ((b5) gr0.a(this.f)).m8getOutOfFrameExecutor();
        if (va1VarM8getOutOfFrameExecutor == null) {
            if (jr0Var.h || (ssVar = jr0Var.c) == null) {
                return;
            }
            ssVar.l();
            return;
        }
        g8 g8Var = new g8(jr0Var, (byte) 9);
        b5 b5Var = (b5) va1VarM8getOutOfFrameExecutor;
        ze zeVar = b5Var.n;
        boolean zIsEmpty = zeVar.isEmpty();
        zeVar.addLast(g8Var);
        if (zIsEmpty) {
            Handler handler = b5Var.getHandler();
            if (handler != null) {
                handler.postAtFrontOfQueue(b5Var.o);
            } else {
                dk.i("schedule is called when outOfFrameExecutor is not available (view is detached)");
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0092 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d3, B:66:0x00d7, B:72:0x010b, B:67:0x00e4, B:68:0x00ef, B:70:0x00f3, B:71:0x0108, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:75:0x0115, B:76:0x011f), top: B:79:0x0076 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a0 A[Catch: all -> 0x008d, TryCatch #0 {all -> 0x008d, blocks: (B:44:0x0076, B:47:0x0082, B:59:0x00ad, B:61:0x00bf, B:64:0x00d3, B:66:0x00d7, B:72:0x010b, B:67:0x00e4, B:68:0x00ef, B:70:0x00f3, B:71:0x0108, B:62:0x00c2, B:56:0x0092, B:58:0x00a0, B:75:0x0115, B:76:0x011f), top: B:79:0x0076 }] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void m(dr0 dr0Var, Object obj, boolean z, od0 od0Var) {
        boolean z2;
        ss ssVar;
        x21 x21Var = this.k;
        Object objG = x21Var.g(dr0Var);
        Object obj2 = objG;
        if (objG == null) {
            uq uqVar = fr.a;
            jr0 jr0Var = new jr0();
            jr0Var.a = obj;
            jr0Var.b = uqVar;
            jr0Var.c = null;
            jr0Var.g = u71.m(Boolean.TRUE);
            x21Var.n(dr0Var, jr0Var);
            obj2 = jr0Var;
        }
        jr0 jr0Var2 = (jr0) obj2;
        byte b = 1;
        boolean z3 = jr0Var2.b != od0Var;
        if (jr0Var2.f != null) {
            if (z3) {
                d(jr0Var2);
            } else if (z) {
                return;
            } else {
                c(jr0Var2, true);
            }
        }
        ss ssVar2 = jr0Var2.c;
        if (ssVar2 != null) {
            synchronized (ssVar2.i) {
                z2 = ssVar2.s.e > 0;
            }
        } else {
            z2 = true;
        }
        if (z3 || z2 || jr0Var2.d) {
            jr0Var2.b = od0Var;
            if (jr0Var2.f != null) {
                kk0.a("new subcompose call while paused composition is still active");
            }
            ux1 ux1VarJ = ib1.j();
            kd0 kd0VarE = ux1VarJ != null ? ux1VarJ.e() : null;
            ux1 ux1VarL = ib1.l(ux1VarJ);
            try {
                dr0 dr0Var2 = this.f;
                dr0Var2.u = true;
                ss ssVar3 = jr0Var2.c;
                ns nsVar = this.g;
                if (nsVar == null) {
                    kk0.c("parent composition reference not set");
                    throw new aq();
                }
                if (ssVar3 == null) {
                    if (z) {
                        ViewGroup.LayoutParams layoutParams = ti2.a;
                        ssVar = new ss(nsVar, new ic2(dr0Var));
                    } else {
                        ViewGroup.LayoutParams layoutParams2 = ti2.a;
                        ssVar = new ss(nsVar, new ic2(dr0Var));
                    }
                    ssVar3 = ssVar;
                } else {
                    if (ssVar3.B == 3) {
                        if (z) {
                            ViewGroup.LayoutParams layoutParams3 = ti2.a;
                            ssVar = new ss(nsVar, new ic2(dr0Var));
                        } else {
                            ViewGroup.LayoutParams layoutParams4 = ti2.a;
                            ssVar = new ss(nsVar, new ic2(dr0Var));
                        }
                        ssVar3 = ssVar;
                    }
                }
                jr0Var2.c = ssVar3;
                od0 uqVar2 = jr0Var2.b;
                if (((b5) gr0.a(this.f)).m8getOutOfFrameExecutor() != null) {
                    jr0Var2.h = false;
                } else {
                    jr0Var2.h = true;
                    uqVar2 = new uq(1524156494, true, new w5(jr0Var2, uqVar2, b));
                }
                if (z) {
                    if (jr0Var2.e) {
                        ssVar3.i();
                        ssVar3.q();
                        jr0Var2.f = ssVar3.k(true, uqVar2);
                    } else {
                        jr0Var2.f = ssVar3.k(ssVar3.i(), uqVar2);
                    }
                } else if (jr0Var2.e) {
                    ssVar3.i();
                    ssVar3.q();
                    he0 he0Var = ssVar3.A;
                    he0Var.z = 0;
                    he0Var.y = true;
                    ssVar3.f.a(ssVar3, uqVar2);
                    he0Var.s();
                } else {
                    ssVar3.A(uqVar2);
                }
                jr0Var2.e = false;
                dr0Var2.u = false;
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                jr0Var2.d = false;
            } catch (Throwable th) {
                ib1.s(ux1VarJ, ux1VarL, kd0VarE);
                throw th;
            }
        }
    }

    public final dr0 n(Object obj) {
        x21 x21Var;
        int i;
        if (this.s == 0) {
            return null;
        }
        o21 o21Var = (o21) this.f.o();
        int i2 = ((f31) o21Var.g).h - this.t;
        int i3 = i2 - this.s;
        int i4 = i2 - 1;
        int i5 = i4;
        while (true) {
            x21Var = this.k;
            if (i5 < i3) {
                i = -1;
                break;
            }
            Object objG = x21Var.g((dr0) o21Var.get(i5));
            objG.getClass();
            if (((jr0) objG).a.equals(obj)) {
                i = i5;
                break;
            }
            i5--;
        }
        if (i == -1) {
            while (true) {
                if (i4 < i3) {
                    i5 = i4;
                    break;
                }
                Object objG2 = x21Var.g((dr0) o21Var.get(i4));
                objG2.getClass();
                jr0 jr0Var = (jr0) objG2;
                Object obj2 = jr0Var.a;
                if (obj2 == to1.l || this.h.k(obj, obj2)) {
                    jr0Var.a = obj;
                    i5 = i4;
                    i = i5;
                    break;
                }
                i4--;
            }
        }
        if (i == -1) {
            return null;
        }
        if (i5 != i3) {
            j(i5, i3);
        }
        this.s--;
        dr0 dr0Var = (dr0) o21Var.get(i3);
        Object objG3 = x21Var.g(dr0Var);
        objG3.getClass();
        jr0 jr0Var2 = (jr0) objG3;
        jr0Var2.g = u71.m(Boolean.TRUE);
        jr0Var2.e = true;
        jr0Var2.d = true;
        return dr0Var;
    }
}
