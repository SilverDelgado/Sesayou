package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v11 {
    public final x21 a;

    public static final Object a(x21 x21Var) {
        Object objG = x21Var.g(null);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof q21)) {
            x21Var.l(null);
            return objG;
        }
        q21 q21Var = (q21) objG;
        if (q21Var.h()) {
            h81.h("List is empty.");
            return null;
        }
        int i = q21Var.b - 1;
        Object objF = q21Var.f(i);
        q21Var.k(i);
        objF.getClass();
        if (q21Var.h()) {
            x21Var.l(null);
        }
        if (q21Var.b == 1) {
            x21Var.n(null, q21Var.e());
        }
        return objF;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final q21 b(x21 x21Var) {
        if (x21Var.i()) {
            q21 q21Var = n71.b;
            q21Var.getClass();
            return q21Var;
        }
        q21 q21Var2 = new q21();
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
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof q21) {
                                q21Var2.b((q21) obj);
                            } else {
                                obj.getClass();
                                q21Var2.a(obj);
                            }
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
        return q21Var2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v11) {
            return this.a.equals(((v11) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + ')';
    }
}
