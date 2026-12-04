package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class t62 {
    public static final k40 a = new k40(new v31((byte) 14), (byte) 0);

    public static final void a(k72 k72Var, uq uqVar, he0 he0Var, int i) {
        he0Var.X(15327438);
        int i2 = (he0Var.f(k72Var) ? 4 : 2) | i | (he0Var.h(uqVar) ? 32 : 16);
        if (he0Var.O(i2 & 1, (i2 & 19) != 18)) {
            k40 k40Var = a;
            wi2.a(k40Var.a(((k72) he0Var.j(k40Var)).d(k72Var)), uqVar, he0Var, (i2 & 112) | 8);
        } else {
            he0Var.R();
        }
        el1 el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new jm((byte) 20, i, k72Var, uqVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    /* JADX WARN: Code duplicated, block: B:36:0x0077  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x009e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:59:0x014e  */
    /* JADX WARN: Code duplicated, block: B:62:0x0169  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void b(final String str, p01 p01Var, long j, long j2, long j3, long j4, int i, boolean z, int i2, int i3, k72 k72Var, he0 he0Var, final int i4, final int i5) {
        int i6;
        long j5;
        k72 k72Var2;
        boolean z2;
        final p01 p01Var2;
        final long j6;
        final int i7;
        final boolean z3;
        final int i8;
        final int i9;
        final long j7;
        final k72 k72Var3;
        final long j8;
        final long j9;
        el1 el1VarR;
        long j10;
        long j11;
        int i10;
        p01 p01Var3;
        int i11;
        k72 k72Var4;
        long j12;
        int i12;
        boolean z4;
        int i13;
        long j13;
        long jB;
        boolean z5;
        he0Var.X(1809465675);
        if ((i4 & 6) == 0) {
            i6 = (he0Var.f(str) ? 4 : 2) | i4;
        } else {
            i6 = i4;
        }
        int i14 = i6 | 48;
        int i15 = i5 & 4;
        if (i15 != 0) {
            i14 = i6 | 432;
            j5 = j;
        } else {
            j5 = j;
            if ((i4 & 384) == 0) {
                i14 |= he0Var.e(j5) ? 256 : 128;
            }
        }
        int i16 = 920349696 | i14;
        if ((i5 & 131072) == 0) {
            k72Var2 = k72Var;
            char c = he0Var.f(k72Var2) ? (char) 0 : (char) 0;
            boolean z6 = c | 28086;
            if ((306783379 & i16) == 306783378 || (z6 & 4793491) != 4793490) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (he0Var.O(i16 & 1, z2)) {
                he0Var.T();
                if ((i4 & 1) != 0 || he0Var.y()) {
                    if (i15 != 0) {
                        j10 = vo.g;
                    } else {
                        j10 = j5;
                    }
                    j11 = n72.c;
                    i10 = i5 & 131072;
                    p01Var3 = m01.a;
                    i11 = Integer.MAX_VALUE;
                    if (i10 != 0) {
                        k72Var4 = (k72) he0Var.j(a);
                    } else {
                        k72Var4 = k72Var2;
                    }
                    j12 = j11;
                    i12 = 1;
                    z4 = true;
                    i13 = 1;
                    j13 = j12;
                } else {
                    he0Var.R();
                    j11 = j2;
                    j13 = j3;
                    j12 = j4;
                    i12 = i;
                    i11 = i2;
                    i13 = i3;
                    j10 = j5;
                    k72Var4 = k72Var2;
                    p01Var3 = p01Var;
                    z4 = z;
                }
                he0Var.q();
                he0Var.W(-565217106);
                if (j10 != 16) {
                    jB = j10;
                    z5 = false;
                } else {
                    he0Var.W(-565216333);
                    jB = k72Var4.b();
                    if (jB == 16) {
                        jB = ((vo) he0Var.j(ku.a)).a;
                    }
                    z5 = false;
                    he0Var.p(false);
                }
                he0Var.p(z5);
                long j14 = j13;
                long j15 = j12;
                k72 k72Var5 = k72Var4;
                int i17 = i12;
                boolean z7 = z4;
                int i18 = i13;
                qk.a(str, p01Var3, k72.e(k72Var5, jB, j11, j14, z5 ? 1 : 0, j15, 16609104), i17, z7, i11, i18, he0Var, (i16 & 126) | 14380032 | ((i16 << 18) & 1879048192), 256);
                i9 = i18;
                j7 = j10;
                j8 = j11;
                j6 = j15;
                k72Var3 = k72Var5;
                p01Var2 = p01Var3;
                j9 = j14;
                z3 = z7;
                i8 = i11;
                i7 = i17;
            } else {
                he0Var.R();
                p01Var2 = p01Var;
                j6 = j4;
                i7 = i;
                z3 = z;
                i8 = i2;
                i9 = i3;
                j7 = j5;
                k72Var3 = k72Var2;
                j8 = j2;
                j9 = j3;
            }
            el1VarR = he0Var.r();
            if (el1VarR != null) {
                el1VarR.d = new od0() { // from class: s62
                    @Override // defpackage.od0
                    public final Object g(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iV = ib1.v(i4 | 1);
                        String str2 = str;
                        p01 p01Var4 = p01Var2;
                        long j16 = j7;
                        long j17 = j8;
                        long j18 = j9;
                        long j19 = j6;
                        boolean z8 = i7;
                        boolean z9 = z3;
                        int i19 = i8;
                        boolean z10 = i9;
                        k72 k72Var6 = k72Var3;
                        int i20 = i5;
                        t62.b(str2, p01Var4, j16, j17, j18, j19, z8 ? 1 : 0, z9, i19, z10 ? 1 : 0, k72Var6, (he0) obj, iV, i20);
                        return nc2.a;
                    }
                };
            }
        }
        k72Var2 = k72Var;
        boolean z8 = c | 28086;
        if ((306783379 & i16) == 306783378) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (he0Var.O(i16 & 1, z2)) {
            he0Var.T();
            if ((i4 & 1) != 0) {
                if (i15 != 0) {
                    j10 = vo.g;
                } else {
                    j10 = j5;
                }
                j11 = n72.c;
                i10 = i5 & 131072;
                p01Var3 = m01.a;
                i11 = Integer.MAX_VALUE;
                if (i10 != 0) {
                    k72Var4 = (k72) he0Var.j(a);
                } else {
                    k72Var4 = k72Var2;
                }
                j12 = j11;
                i12 = 1;
                z4 = true;
                i13 = 1;
                j13 = j12;
            } else {
                if (i15 != 0) {
                    j10 = vo.g;
                } else {
                    j10 = j5;
                }
                j11 = n72.c;
                i10 = i5 & 131072;
                p01Var3 = m01.a;
                i11 = Integer.MAX_VALUE;
                if (i10 != 0) {
                    k72Var4 = (k72) he0Var.j(a);
                } else {
                    k72Var4 = k72Var2;
                }
                j12 = j11;
                i12 = 1;
                z4 = true;
                i13 = 1;
                j13 = j12;
            }
            he0Var.q();
            he0Var.W(-565217106);
            if (j10 != 16) {
                jB = j10;
                z5 = false;
            } else {
                he0Var.W(-565216333);
                jB = k72Var4.b();
                if (jB == 16) {
                    jB = ((vo) he0Var.j(ku.a)).a;
                }
                z5 = false;
                he0Var.p(false);
            }
            he0Var.p(z5);
            long j16 = j13;
            long j17 = j12;
            k72 k72Var6 = k72Var4;
            int i19 = i12;
            boolean z9 = z4;
            int i110 = i13;
            qk.a(str, p01Var3, k72.e(k72Var6, jB, j11, j16, z5 ? 1 : 0, j17, 16609104), i19, z9, i11, i110, he0Var, (i16 & 126) | 14380032 | ((i16 << 18) & 1879048192), 256);
            i9 = i110;
            j7 = j10;
            j8 = j11;
            j6 = j17;
            k72Var3 = k72Var6;
            p01Var2 = p01Var3;
            j9 = j16;
            z3 = z9;
            i8 = i11;
            i7 = i19;
        } else {
            he0Var.R();
            p01Var2 = p01Var;
            j6 = j4;
            i7 = i;
            z3 = z;
            i8 = i2;
            i9 = i3;
            j7 = j5;
            k72Var3 = k72Var2;
            j8 = j2;
            j9 = j3;
        }
        el1VarR = he0Var.r();
        if (el1VarR != null) {
            el1VarR.d = new od0() { // from class: s62
                @Override // defpackage.od0
                public final Object g(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iV = ib1.v(i4 | 1);
                    String str2 = str;
                    p01 p01Var4 = p01Var2;
                    long j18 = j7;
                    long j19 = j8;
                    long j110 = j9;
                    long j111 = j6;
                    boolean z10 = i7;
                    boolean z11 = z3;
                    int i111 = i8;
                    boolean z12 = i9;
                    k72 k72Var7 = k72Var3;
                    int i20 = i5;
                    t62.b(str2, p01Var4, j18, j19, j110, j111, z10 ? 1 : 0, z11, i111, z12 ? 1 : 0, k72Var7, (he0) obj, iV, i20);
                    return nc2.a;
                }
            };
        }
    }
}
