package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class pu1 implements bv1, Iterable, cp0 {
    public final x21 f;
    public py0 g;
    public boolean h;
    public boolean i;

    public pu1() {
        long[] jArr = ir1.a;
        this.f = new x21();
    }

    @Override // defpackage.bv1
    public final void a(av1 av1Var, Object obj) {
        boolean z = obj instanceof t0;
        x21 x21Var = this.f;
        if (z && x21Var.c(av1Var)) {
            Object objG = x21Var.g(av1Var);
            objG.getClass();
            t0 t0Var = (t0) objG;
            t0 t0Var2 = (t0) obj;
            String str = t0Var2.a;
            if (str == null) {
                str = t0Var.a;
            }
            wd0 wd0Var = t0Var2.b;
            if (wd0Var == null) {
                wd0Var = t0Var.b;
            }
            x21Var.n(av1Var, new t0(str, wd0Var));
        } else {
            x21Var.n(av1Var, obj);
        }
        av1Var.getClass();
    }

    public final Object b(av1 av1Var) {
        Object objG = this.f.g(av1Var);
        if (objG != null) {
            return objG;
        }
        dk.g(av1Var, " - consider getOrElse or getOrNull", "Key not present: ");
        return null;
    }

    public final void c(pu1 pu1Var) {
        x21 x21Var = pu1Var.f;
        Object[] objArr = x21Var.b;
        Object[] objArr2 = x21Var.c;
        long[] jArr = x21Var.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        int i4 = (i << 3) + i3;
                        Object obj = objArr[i4];
                        Object obj2 = objArr2[i4];
                        av1 av1Var = (av1) obj;
                        x21 x21Var2 = this.f;
                        Object objG = x21Var2.g(av1Var);
                        av1Var.getClass();
                        Object objG2 = av1Var.b.g(objG, obj2);
                        if (objG2 != null) {
                            x21Var2.n(av1Var, objG2);
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return;
                }
            }
            if (i == length) {
                return;
            } else {
                i++;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu1)) {
            return false;
        }
        pu1 pu1Var = (pu1) obj;
        return this.f.equals(pu1Var.f) && this.h == pu1Var.h && this.i == pu1Var.i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.i) + hz1.g(this.f.hashCode() * 31, 31, this.h);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        py0 py0Var = this.g;
        if (py0Var == null) {
            py0Var = new py0(this.f);
            this.g = py0Var;
        }
        return ((j60) py0Var.entrySet()).iterator();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0078 A[DONT_INVERT, PHI: r2
  0x0078: PHI (r2v6 java.lang.String) = (r2v5 java.lang.String), (r2v7 java.lang.String) binds: [B:13:0x003f, B:20:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a A[LOOP:0: B:12:0x0031->B:22:0x007a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:26:0x007d A[EDGE_INSN: B:26:0x007d->B:23:0x007d BREAK  A[LOOP:0: B:12:0x0031->B:22:0x007a], SYNTHETIC] */
    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        if (this.h) {
            sb.append("mergeDescendants=true");
            str = ", ";
        } else {
            str = "";
        }
        if (this.i) {
            sb.append(str);
            sb.append("isClearingSemantics=true");
            str = ", ";
        }
        x21 x21Var = this.f;
        Object[] objArr = x21Var.b;
        Object[] objArr2 = x21Var.c;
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
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            Object obj = objArr[i4];
                            Object obj2 = objArr2[i4];
                            sb.append(str);
                            sb.append(((av1) obj).a);
                            sb.append(" : ");
                            sb.append(obj2);
                            str = ", ";
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return sm.I(this) + "{ " + ((Object) sb) + " }";
    }
}
