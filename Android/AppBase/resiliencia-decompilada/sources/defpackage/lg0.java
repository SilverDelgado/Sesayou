package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lg0 {
    public final lq0 a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final q21 f = new q21();
    public final y61 g = new y61();
    public final i21 h = new i21(10);

    public lg0(lq0 lq0Var) {
        this.a = lq0Var;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    public final void a(long j, List list, boolean z) {
        i21 i21Var;
        long[] jArr;
        l61 l61Var;
        Object objD;
        Object obj;
        int size = list.size();
        y61 y61Var = this.g;
        y61 y61Var2 = y61Var;
        boolean z2 = true;
        int i = 0;
        while (true) {
            i21Var = this.h;
            if (i >= size) {
                break;
            }
            o01 o01Var = (o01) list.get(i);
            if (o01Var.s) {
                o01Var.r = new s4(this, o01Var, (byte) 5);
                if (z2) {
                    f31 f31Var = y61Var2.a;
                    Object[] objArr = f31Var.f;
                    int i2 = f31Var.h;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= i2) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i3];
                        if (((l61) obj).c.equals(o01Var)) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    l61Var = (l61) obj;
                    if (l61Var != null) {
                        l61Var.i = true;
                        l61Var.d.a(j);
                        if (z) {
                            Object objD2 = i21Var.d(j);
                            if (objD2 == null) {
                                objD2 = new q21();
                                i21Var.f(j, objD2);
                            }
                            ((q21) objD2).a(l61Var);
                        }
                    } else {
                        z2 = false;
                        l61Var = new l61(o01Var);
                        l61Var.d.a(j);
                        if (z) {
                            objD = i21Var.d(j);
                            if (objD == null) {
                                objD = new q21();
                                i21Var.f(j, objD);
                            }
                            ((q21) objD).a(l61Var);
                        }
                        y61Var2.a.b(l61Var);
                    }
                } else {
                    l61Var = new l61(o01Var);
                    l61Var.d.a(j);
                    if (z) {
                        objD = i21Var.d(j);
                        if (objD == null) {
                            objD = new q21();
                            i21Var.f(j, objD);
                        }
                        ((q21) objD).a(l61Var);
                    }
                    y61Var2.a.b(l61Var);
                }
                y61Var2 = l61Var;
            }
            i++;
        }
        if (z) {
            long[] jArr2 = i21Var.b;
            Object[] objArr2 = i21Var.c;
            long[] jArr3 = i21Var.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr3[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = 0;
                        while (i7 < i6) {
                            if ((255 & j2) < 128) {
                                int i8 = (i4 << 3) + i7;
                                long j3 = jArr2[i8];
                                q21 q21Var = (q21) objArr2[i8];
                                f31 f31Var2 = y61Var.a;
                                Object[] objArr3 = f31Var2.f;
                                int i9 = f31Var2.h;
                                for (int i10 = 0; i10 < i9; i10++) {
                                    ((l61) objArr3[i10]).f(j3, q21Var);
                                }
                            }
                            j2 >>= i5;
                            i7++;
                            i5 = i5;
                            jArr2 = jArr2;
                        }
                        jArr = jArr2;
                        if (i6 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr2;
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    jArr2 = jArr;
                }
            }
        }
        i21Var.a();
    }

    public final boolean b(sk0 sk0Var, boolean z) {
        y61 y61Var = this.g;
        f31 f31Var = y61Var.a;
        if (!y61Var.a((kx0) sk0Var.g, this.a, sk0Var, z)) {
            return false;
        }
        boolean z2 = true;
        this.b = true;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        boolean z3 = false;
        for (int i2 = 0; i2 < i; i2++) {
            z3 = ((l61) objArr[i2]).e(sk0Var, z) || z3;
        }
        Object[] objArr2 = f31Var.f;
        int i3 = f31Var.h;
        boolean z4 = false;
        for (int i4 = 0; i4 < i3; i4++) {
            z4 = ((l61) objArr2[i4]).d(sk0Var) || z4;
        }
        y61Var.b(sk0Var);
        if (!z4 && !z3) {
            z2 = false;
        }
        this.b = false;
        if (this.e) {
            this.e = false;
            q21 q21Var = this.f;
            int i5 = q21Var.b;
            for (int i6 = 0; i6 < i5; i6++) {
                d((o01) q21Var.f(i6));
            }
            q21Var.d();
        }
        if (this.c) {
            this.c = false;
            c();
        }
        if (this.d) {
            this.d = false;
            y61Var.a.g();
        }
        return z2;
    }

    public final void c() {
        if (this.b) {
            this.c = true;
            return;
        }
        y61 y61Var = this.g;
        f31 f31Var = y61Var.a;
        Object[] objArr = f31Var.f;
        int i = f31Var.h;
        for (int i2 = 0; i2 < i; i2++) {
            ((l61) objArr[i2]).c();
        }
        if (this.d) {
            this.d = true;
        } else {
            y61Var.a.g();
        }
    }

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
    public final void d(o01 o01Var) {
        if (this.b) {
            this.e = true;
            this.f.a(o01Var);
            return;
        }
        y61 y61Var = this.g;
        q21 q21Var = y61Var.b;
        q21Var.d();
        q21Var.a(y61Var);
        while (q21Var.i()) {
            y61 y61Var2 = (y61) q21Var.k(q21Var.b - 1);
            int i = 0;
            while (true) {
                f31 f31Var = y61Var2.a;
                if (i < f31Var.h) {
                    l61 l61Var = (l61) f31Var.f[i];
                    if (l61Var.c.equals(o01Var)) {
                        y61Var2.a.j(l61Var);
                        l61Var.c();
                    } else {
                        q21Var.a(l61Var);
                        i++;
                    }
                }
            }
        }
    }
}
