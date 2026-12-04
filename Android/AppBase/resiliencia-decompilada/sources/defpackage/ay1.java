package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ay1 implements Iterable, cp0 {
    public static final ay1 j = new ay1(0, 0, 0, null);
    public final long f;
    public final long g;
    public final long h;
    public final long[] i;

    public ay1(long j2, long j3, long j4, long[] jArr) {
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = jArr;
    }

    public final ay1 a(ay1 ay1Var) {
        long[] jArr;
        ay1 ay1VarB = this;
        ay1 ay1Var2 = j;
        if (ay1Var == ay1Var2) {
            return ay1VarB;
        }
        if (ay1VarB == ay1Var2) {
            return ay1Var2;
        }
        long j2 = ay1Var.h;
        long j3 = ay1Var.h;
        long[] jArr2 = ay1Var.i;
        long j4 = ay1Var.g;
        long j5 = ay1Var.f;
        long j6 = ay1VarB.h;
        if (j2 == j6 && jArr2 == (jArr = ay1VarB.i)) {
            return new ay1(ay1VarB.f & (~j5), ay1VarB.g & (~j4), j6, jArr);
        }
        if (jArr2 != null) {
            for (long j7 : jArr2) {
                ay1VarB = ay1VarB.b(j7);
            }
        }
        if (j4 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j4) != 0) {
                    ay1VarB = ay1VarB.b(((long) i) + j3);
                }
            }
        }
        if (j5 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j5) != 0) {
                    ay1VarB = ay1VarB.b(((long) i2) + j3 + 64);
                }
            }
        }
        return ay1VarB;
    }

    public final ay1 b(long j2) {
        long[] jArr;
        int iB;
        long[] jArr2;
        long j3 = j2 - this.h;
        if (sm.k(j3, 0L) >= 0 && sm.k(j3, 64L) < 0) {
            long j4 = 1 << ((int) j3);
            long j5 = this.g;
            if ((j5 & j4) != 0) {
                return new ay1(this.f, j5 & (~j4), this.h, this.i);
            }
        } else if (sm.k(j3, 64L) >= 0 && sm.k(j3, 128L) < 0) {
            long j6 = 1 << (((int) j3) - 64);
            long j7 = this.f;
            if ((j7 & j6) != 0) {
                return new ay1(j7 & (~j6), this.g, this.h, this.i);
            }
        } else if (sm.k(j3, 0L) < 0 && (jArr = this.i) != null && (iB = rc1.b(jArr, j2)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iB > 0) {
                    kf.b0(jArr, jArr3, 0, 0, iB);
                }
                if (iB < i) {
                    kf.b0(jArr, jArr3, iB, iB + 1, length);
                }
                jArr2 = jArr3;
            }
            return new ay1(this.f, this.g, this.h, jArr2);
        }
        return this;
    }

    public final boolean c(long j2) {
        long[] jArr;
        long j3 = j2 - this.h;
        if (sm.k(j3, 0L) >= 0 && sm.k(j3, 64L) < 0) {
            return ((1 << ((int) j3)) & this.g) != 0;
        }
        if (sm.k(j3, 64L) < 0 || sm.k(j3, 128L) >= 0) {
            return sm.k(j3, 0L) <= 0 && (jArr = this.i) != null && rc1.b(jArr, j2) >= 0;
        }
        return ((1 << (((int) j3) + (-64))) & this.f) != 0;
    }

    public final ay1 d(ay1 ay1Var) {
        ay1 ay1VarE;
        long[] jArr;
        ay1 ay1VarE2 = this;
        ay1 ay1Var2 = j;
        if (ay1Var == ay1Var2) {
            return ay1VarE2;
        }
        if (ay1VarE2 == ay1Var2) {
            return ay1Var;
        }
        long j2 = ay1Var.h;
        long j3 = ay1Var.h;
        long[] jArr2 = ay1Var.i;
        long j4 = ay1Var.g;
        long j5 = ay1Var.f;
        long j6 = ay1VarE2.h;
        long j7 = ay1VarE2.g;
        long j8 = ay1VarE2.f;
        if (j2 == j6 && jArr2 == (jArr = ay1VarE2.i)) {
            return new ay1(j8 | j5, j7 | j4, j6, jArr);
        }
        int i = 0;
        long[] jArr3 = ay1VarE2.i;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j9 : jArr2) {
                    ay1VarE2 = ay1VarE2.e(j9);
                }
            }
            if (j4 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j4) != 0) {
                        ay1VarE2 = ay1VarE2.e(((long) i2) + j3);
                    }
                }
            }
            if (j5 != 0) {
                while (i < 64) {
                    if (((1 << i) & j5) != 0) {
                        ay1VarE2 = ay1VarE2.e(((long) i) + j3 + 64);
                    }
                    i++;
                }
            }
            return ay1VarE2;
        }
        if (jArr3 != null) {
            ay1VarE = ay1Var;
            for (long j10 : jArr3) {
                ay1VarE = ay1VarE.e(j10);
            }
        } else {
            ay1VarE = ay1Var;
        }
        long j11 = ay1VarE2.h;
        if (j7 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j7) != 0) {
                    ay1VarE = ay1VarE.e(((long) i3) + j11);
                }
            }
        }
        if (j8 != 0) {
            while (i < 64) {
                if (((1 << i) & j8) != 0) {
                    ay1VarE = ay1VarE.e(((long) i) + j11 + 64);
                }
                i++;
            }
        }
        return ay1VarE;
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    public final ay1 e(long j2) {
        long j3;
        long j4;
        long[] jArr;
        long[] jArr2;
        int i;
        long j5 = this.h;
        long j6 = j2 - j5;
        long j7 = 0;
        int iK = sm.k(j6, 0L);
        long j8 = this.g;
        if (iK < 0 || sm.k(j6, 64L) >= 0) {
            int iK2 = sm.k(j6, 64L);
            long j9 = this.f;
            int i2 = 64;
            if (iK2 < 0 || sm.k(j6, 128L) >= 0) {
                int iK3 = sm.k(j6, 128L);
                long[] jArr3 = this.i;
                if (iK3 < 0) {
                    if (jArr3 == null) {
                        return new ay1(this.f, this.g, this.h, new long[]{j2});
                    }
                    int iB = rc1.b(jArr3, j2);
                    if (iB < 0) {
                        int i3 = -(iB + 1);
                        int length = jArr3.length;
                        long[] jArr4 = new long[length + 1];
                        kf.b0(jArr3, jArr4, 0, 0, i3);
                        kf.b0(jArr3, jArr4, i3 + 1, i3, length);
                        jArr4[i3] = j2;
                        return new ay1(this.f, this.g, this.h, jArr4);
                    }
                } else if (!c(j2)) {
                    long j10 = ((j2 + 1) / 64) * 64;
                    if (sm.k(j10, 0L) < 0) {
                        j10 = 9223372036854775680L;
                    }
                    long j11 = j9;
                    gh1 gh1Var = null;
                    while (true) {
                        if (sm.k(j5, j10) >= 0) {
                            j3 = j5;
                            j4 = j8;
                            break;
                        }
                        if (j8 != j7) {
                            if (gh1Var == null) {
                                gh1Var = new gh1(jArr3);
                            }
                            int i4 = 0;
                            i = i2;
                            while (i4 < i) {
                                if ((j8 & (1 << i4)) != j7) {
                                    ((h21) gh1Var.g).a(((long) i4) + j5);
                                }
                                i4++;
                                j7 = j7;
                            }
                        } else {
                            i = i2;
                        }
                        long j12 = j7;
                        if (j11 == j12) {
                            j3 = j10;
                            j4 = j12;
                            break;
                        }
                        j5 += 64;
                        j7 = j12;
                        j8 = j11;
                        i2 = i;
                        j11 = j7;
                    }
                    if (gh1Var == null) {
                        jArr = jArr3;
                    } else {
                        h21 h21Var = (h21) gh1Var.g;
                        int i5 = h21Var.b;
                        if (i5 == 0) {
                            jArr2 = null;
                        } else {
                            long[] jArr5 = new long[i5];
                            long[] jArr6 = h21Var.a;
                            for (int i6 = 0; i6 < i5; i6++) {
                                jArr5[i6] = jArr6[i6];
                            }
                            jArr2 = jArr5;
                        }
                        if (jArr2 == null) {
                            jArr = jArr3;
                        } else {
                            jArr = jArr2;
                        }
                    }
                    return new ay1(j11, j4, j3, jArr).e(j2);
                }
            } else {
                long j13 = 1 << (((int) j6) - 64);
                if ((j9 & j13) == 0) {
                    return new ay1(j9 | j13, this.g, this.h, this.i);
                }
            }
        } else {
            long j14 = 1 << ((int) j6);
            if ((j8 & j14) == 0) {
                return new ay1(this.f, j8 | j14, this.h, this.i);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ec1.m(new zx1(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(po.X(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
