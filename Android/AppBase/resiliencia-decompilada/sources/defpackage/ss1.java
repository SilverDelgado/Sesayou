package defpackage;

import android.widget.EdgeEffect;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ss1 {
    public final /* synthetic */ us1 a;

    public ss1(us1 us1Var) {
        this.a = us1Var;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x020b  */
    /* JADX WARN: Code duplicated, block: B:107:0x021a  */
    /* JADX WARN: Code duplicated, block: B:109:0x021f  */
    /* JADX WARN: Code duplicated, block: B:111:0x0227  */
    /* JADX WARN: Code duplicated, block: B:112:0x022b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0237  */
    /* JADX WARN: Code duplicated, block: B:117:0x023c  */
    /* JADX WARN: Code duplicated, block: B:119:0x0244  */
    /* JADX WARN: Code duplicated, block: B:120:0x0248  */
    /* JADX WARN: Code duplicated, block: B:122:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:125:0x0251  */
    /* JADX WARN: Code duplicated, block: B:128:0x0259  */
    /* JADX WARN: Code duplicated, block: B:139:0x0294  */
    /* JADX WARN: Code duplicated, block: B:146:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:149:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f3  */
    /* JADX WARN: Code duplicated, block: B:164:0x0304  */
    /* JADX WARN: Code duplicated, block: B:165:0x0308  */
    /* JADX WARN: Code duplicated, block: B:171:0x0318  */
    /* JADX WARN: Code duplicated, block: B:178:0x0335  */
    /* JADX WARN: Code duplicated, block: B:180:0x0346  */
    /* JADX WARN: Code duplicated, block: B:181:0x034a  */
    /* JADX WARN: Code duplicated, block: B:187:0x035a  */
    /* JADX WARN: Code duplicated, block: B:192:0x0362  */
    /* JADX WARN: Code duplicated, block: B:195:0x0366  */
    /* JADX WARN: Code duplicated, block: B:59:0x0116  */
    /* JADX WARN: Code duplicated, block: B:60:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x014b A[PHI: r8
  0x014b: PHI (r8v9 float) = (r8v8 float), (r8v12 float) binds: [B:79:0x0179, B:68:0x0144] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x014e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0156  */
    /* JADX WARN: Code duplicated, block: B:83:0x0197  */
    /* JADX WARN: Multi-variable type inference failed */
    public final long a(int i, long j) {
        long j2;
        float fIntBitsToFloat;
        int i2;
        float fG;
        float fIntBitsToFloat2;
        long jFloatToRawIntBits;
        long jD;
        long jD2;
        boolean z;
        boolean zF;
        boolean z2;
        EdgeEffect edgeEffectB;
        float fIntBitsToFloat3;
        we0 we0Var;
        float f;
        EdgeEffect edgeEffectE;
        float fIntBitsToFloat4;
        we0 we0Var2;
        float f2;
        EdgeEffect edgeEffectD;
        float fIntBitsToFloat5;
        we0 we0Var3;
        float f3;
        int i3;
        boolean z3;
        int i4;
        boolean z4;
        us1 us1Var = this.a;
        us1Var.j = i;
        t6 t6Var = us1Var.b;
        if (t6Var == null || !(us1Var.a.c() || us1Var.a.a())) {
            return us1Var.c(us1Var.k, j, i);
        }
        byte b = us1Var.j;
        us1 us1Var2 = (us1) us1Var.m.g;
        q40 q40Var = t6Var.c;
        if (hx1.c(t6Var.g)) {
            return new x71(us1Var2.c(us1Var2.k, j, us1Var2.j)).a;
        }
        if (!t6Var.f) {
            if (q40.g(q40Var.f)) {
                t6Var.f(0L);
            }
            if (q40.g(q40Var.g)) {
                t6Var.g(0L);
            }
            if (q40.g(q40Var.d)) {
                t6Var.h(0L);
            }
            if (q40.g(q40Var.e)) {
                t6Var.e(0L);
            }
            t6Var.f = true;
        }
        int i5 = r7.a;
        float f4 = b == 2 ? 4.0f : 1.0f;
        long jF = x71.f(f4, j);
        int i6 = (int) (j & 4294967295L);
        if (Float.intBitsToFloat(i6) != 0.0f) {
            if (!q40.g(q40Var.d) || Float.intBitsToFloat(i6) >= 0.0f) {
                j2 = 4294967295L;
                if (q40.g(q40Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    float fE = t6Var.e(jF);
                    if (!q40.g(q40Var.e)) {
                        q40Var.b().finish();
                    }
                    fIntBitsToFloat = fE == Float.intBitsToFloat((int) (jF & 4294967295L)) ? Float.intBitsToFloat(i6) : fE / f4;
                }
            } else {
                float fH = t6Var.h(jF);
                j2 = 4294967295L;
                if (!q40.g(q40Var.d)) {
                    q40Var.e().finish();
                }
                fIntBitsToFloat = fH == Float.intBitsToFloat((int) (jF & 4294967295L)) ? Float.intBitsToFloat(i6) : fH / f4;
            }
            i2 = (int) (j >> 32);
            if (Float.intBitsToFloat(i2) != 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else if (!q40.g(q40Var.f) && Float.intBitsToFloat(i2) < 0.0f) {
                fG = t6Var.f(jF);
                if (!q40.g(q40Var.f)) {
                    q40Var.c().finish();
                }
                if (fG == Float.intBitsToFloat((int) (jF >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fG / f4;
                }
            } else if (q40.g(q40Var.g) || Float.intBitsToFloat(i2) <= 0.0f) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fG = t6Var.g(jF);
                if (!q40.g(q40Var.g)) {
                    q40Var.d().finish();
                }
                if (fG == Float.intBitsToFloat((int) (jF >> 32))) {
                    fIntBitsToFloat2 = Float.intBitsToFloat(i2);
                } else {
                    fIntBitsToFloat2 = fG / f4;
                }
            }
            jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
            if (!x71.b(jFloatToRawIntBits, 0L)) {
                t6Var.d();
            }
            jD = x71.d(j, jFloatToRawIntBits);
            long j3 = new x71(us1Var2.c(us1Var2.k, jD, us1Var2.j)).a;
            jD2 = x71.d(jD, j3);
            if ((Float.intBitsToFloat((int) (jD >> 32)) == 0.0f || Float.intBitsToFloat((int) (jD & j2)) != 0.0f) && ((Float.intBitsToFloat((int) (j3 >> 32)) != 0.0f || Float.intBitsToFloat((int) (j3 & j2)) != 0.0f) && (q40.g(q40Var.f) || q40.g(q40Var.d) || q40.g(q40Var.g) || q40.g(q40Var.e)))) {
                t6Var.a();
            }
            if (b == 1) {
                i3 = (int) (jD2 >> 32);
                if (Float.intBitsToFloat(i3) > 0.5f) {
                    t6Var.f(jD2);
                } else {
                    if (Float.intBitsToFloat(i3) < -0.5f) {
                        t6Var.g(jD2);
                    } else {
                        z3 = false;
                    }
                    i4 = (int) (jD2 & j2);
                    if (Float.intBitsToFloat(i4) > 0.5f) {
                        t6Var.h(jD2);
                    } else {
                        if (Float.intBitsToFloat(i4) < -0.5f) {
                            t6Var.e(jD2);
                        } else {
                            z4 = false;
                        }
                        if (!z3 || z4) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    z4 = true;
                    if (z3) {
                    }
                    z = true;
                }
                z3 = true;
                i4 = (int) (jD2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    t6Var.h(jD2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        t6Var.e(jD2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            } else {
                z = false;
            }
            if (!x71.b(jD, 0L)) {
                if (q40.f(q40Var.f) || Float.intBitsToFloat(i2) >= 0.0f) {
                    zF = false;
                } else {
                    EdgeEffect edgeEffectC = q40Var.c();
                    float fIntBitsToFloat6 = Float.intBitsToFloat(i2);
                    if (edgeEffectC instanceof we0) {
                        we0 we0Var4 = (we0) edgeEffectC;
                        float f5 = we0Var4.b + fIntBitsToFloat6;
                        we0Var4.b = f5;
                        if (Math.abs(f5) > we0Var4.a) {
                            we0Var4.onRelease();
                        }
                    } else {
                        edgeEffectC.onRelease();
                    }
                    zF = q40.f(q40Var.f);
                }
                if (q40.f(q40Var.g) && Float.intBitsToFloat(i2) > 0.0f) {
                    edgeEffectD = q40Var.d();
                    fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                    if (edgeEffectD instanceof we0) {
                        we0Var3 = (we0) edgeEffectD;
                        f3 = we0Var3.b + fIntBitsToFloat5;
                        we0Var3.b = f3;
                        if (Math.abs(f3) > we0Var3.a) {
                            we0Var3.onRelease();
                        }
                    } else {
                        edgeEffectD.onRelease();
                    }
                    if (!zF || q40.f(q40Var.g)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (q40.f(q40Var.d) && Float.intBitsToFloat(i6) < 0.0f) {
                    edgeEffectE = q40Var.e();
                    fIntBitsToFloat4 = Float.intBitsToFloat(i6);
                    if (edgeEffectE instanceof we0) {
                        we0Var2 = (we0) edgeEffectE;
                        f2 = we0Var2.b + fIntBitsToFloat4;
                        we0Var2.b = f2;
                        if (Math.abs(f2) > we0Var2.a) {
                            we0Var2.onRelease();
                        }
                    } else {
                        edgeEffectE.onRelease();
                    }
                    if (!zF || q40.f(q40Var.d)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (q40.f(q40Var.e) && Float.intBitsToFloat(i6) > 0.0f) {
                    edgeEffectB = q40Var.b();
                    fIntBitsToFloat3 = Float.intBitsToFloat(i6);
                    if (edgeEffectB instanceof we0) {
                        we0Var = (we0) edgeEffectB;
                        f = we0Var.b + fIntBitsToFloat3;
                        we0Var.b = f;
                        if (Math.abs(f) > we0Var.a) {
                            we0Var.onRelease();
                        }
                    } else {
                        edgeEffectB.onRelease();
                    }
                    if (!zF || q40.f(q40Var.e)) {
                        zF = true;
                    } else {
                        zF = false;
                    }
                }
                if (!zF || z) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                z = z2;
            }
            if (z) {
                t6Var.d();
            }
            return x71.e(jFloatToRawIntBits, j3);
        }
        j2 = 4294967295L;
        fIntBitsToFloat = 0.0f;
        i2 = (int) (j >> 32);
        if (Float.intBitsToFloat(i2) != 0.0f) {
            fIntBitsToFloat2 = 0.0f;
        } else if (!q40.g(q40Var.f)) {
            if (q40.g(q40Var.g)) {
                fIntBitsToFloat2 = 0.0f;
            } else {
                fIntBitsToFloat2 = 0.0f;
            }
        } else if (q40.g(q40Var.g)) {
            fIntBitsToFloat2 = 0.0f;
        } else {
            fIntBitsToFloat2 = 0.0f;
        }
        jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & j2);
        if (!x71.b(jFloatToRawIntBits, 0L)) {
            t6Var.d();
        }
        jD = x71.d(j, jFloatToRawIntBits);
        long j4 = new x71(us1Var2.c(us1Var2.k, jD, us1Var2.j)).a;
        jD2 = x71.d(jD, j4);
        if (Float.intBitsToFloat((int) (jD >> 32)) == 0.0f) {
            t6Var.a();
        } else {
            t6Var.a();
        }
        if (b == 1) {
            i3 = (int) (jD2 >> 32);
            if (Float.intBitsToFloat(i3) > 0.5f) {
                t6Var.f(jD2);
            } else {
                if (Float.intBitsToFloat(i3) < -0.5f) {
                    t6Var.g(jD2);
                } else {
                    z3 = false;
                }
                i4 = (int) (jD2 & j2);
                if (Float.intBitsToFloat(i4) > 0.5f) {
                    t6Var.h(jD2);
                } else {
                    if (Float.intBitsToFloat(i4) < -0.5f) {
                        t6Var.e(jD2);
                    } else {
                        z4 = false;
                    }
                    if (z3) {
                    }
                    z = true;
                }
                z4 = true;
                if (z3) {
                }
                z = true;
            }
            z3 = true;
            i4 = (int) (jD2 & j2);
            if (Float.intBitsToFloat(i4) > 0.5f) {
                t6Var.h(jD2);
            } else {
                if (Float.intBitsToFloat(i4) < -0.5f) {
                    t6Var.e(jD2);
                } else {
                    z4 = false;
                }
                if (z3) {
                }
                z = true;
            }
            z4 = true;
            if (z3) {
            }
            z = true;
        } else {
            z = false;
        }
        if (!x71.b(jD, 0L)) {
            if (q40.f(q40Var.f)) {
                zF = false;
            } else {
                zF = false;
            }
            if (q40.f(q40Var.g)) {
                edgeEffectD = q40Var.d();
                fIntBitsToFloat5 = Float.intBitsToFloat(i2);
                if (edgeEffectD instanceof we0) {
                    we0Var3 = (we0) edgeEffectD;
                    f3 = we0Var3.b + fIntBitsToFloat5;
                    we0Var3.b = f3;
                    if (Math.abs(f3) > we0Var3.a) {
                        we0Var3.onRelease();
                    }
                } else {
                    edgeEffectD.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (q40.f(q40Var.d)) {
                edgeEffectE = q40Var.e();
                fIntBitsToFloat4 = Float.intBitsToFloat(i6);
                if (edgeEffectE instanceof we0) {
                    we0Var2 = (we0) edgeEffectE;
                    f2 = we0Var2.b + fIntBitsToFloat4;
                    we0Var2.b = f2;
                    if (Math.abs(f2) > we0Var2.a) {
                        we0Var2.onRelease();
                    }
                } else {
                    edgeEffectE.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (q40.f(q40Var.e)) {
                edgeEffectB = q40Var.b();
                fIntBitsToFloat3 = Float.intBitsToFloat(i6);
                if (edgeEffectB instanceof we0) {
                    we0Var = (we0) edgeEffectB;
                    f = we0Var.b + fIntBitsToFloat3;
                    we0Var.b = f;
                    if (Math.abs(f) > we0Var.a) {
                        we0Var.onRelease();
                    }
                } else {
                    edgeEffectB.onRelease();
                }
                if (zF) {
                    zF = true;
                } else {
                    zF = true;
                }
            }
            if (zF) {
                z2 = true;
            } else {
                z2 = true;
            }
            z = z2;
        }
        if (z) {
            t6Var.d();
        }
        return x71.e(jFloatToRawIntBits, j4);
    }
}
