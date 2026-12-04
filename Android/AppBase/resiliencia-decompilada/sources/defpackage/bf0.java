package defpackage;

import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bf0 {
    public final df0 a;
    public Outline f;
    public float j;
    public za1 k;
    public a8 l;
    public a8 m;
    public boolean n;
    public hm o;
    public s7 p;
    public int q;
    public boolean s;
    public long t;
    public long u;
    public long v;
    public boolean w;
    public RectF x;
    public yz b = p5.c;
    public mq0 c = mq0.f;
    public kd0 d = u4.C;
    public final u3 e = new u3(this, 12);
    public boolean g = true;
    public long h = 0;
    public long i = 9205357640488583168L;
    public final nn r = new nn();

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        lowerCase.equals("robolectric");
    }

    public bf0(df0 df0Var) {
        this.a = df0Var;
        df0Var.t(false);
        this.t = 0L;
        this.u = 0L;
        this.v = 9205357640488583168L;
    }

    public final void a() {
        Outline outline;
        if (this.g) {
            boolean z = this.w;
            Outline outline2 = null;
            df0 df0Var = this.a;
            if (z || df0Var.G() > 0.0f) {
                a8 a8Var = this.l;
                if (a8Var != null) {
                    RectF rectF = this.x;
                    if (rectF == null) {
                        rectF = new RectF();
                        this.x = rectF;
                    }
                    boolean z2 = a8Var instanceof a8;
                    if (!z2) {
                        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                    }
                    Path path = a8Var.a;
                    path.computeBounds(rectF, false);
                    int i = Build.VERSION.SDK_INT;
                    if (i > 28 || path.isConvex()) {
                        outline = this.f;
                        if (outline == null) {
                            outline = new Outline();
                            this.f = outline;
                        }
                        if (i >= 30) {
                            if (!z2) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setPath(path);
                        } else {
                            if (!z2) {
                                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
                            }
                            outline.setConvexPath(path);
                        }
                        this.n = !outline.canClip();
                    } else {
                        Outline outline3 = this.f;
                        if (outline3 != null) {
                            outline3.setEmpty();
                        }
                        this.n = true;
                        outline = null;
                    }
                    this.l = a8Var;
                    if (outline != null) {
                        outline.setAlpha(df0Var.a());
                        outline2 = outline;
                    }
                    df0Var.k(outline2, (4294967295L & ((long) Math.round(rectF.height()))) | (((long) Math.round(rectF.width())) << 32));
                    if (this.n && this.w) {
                        df0Var.t(false);
                        df0Var.p();
                    } else {
                        df0Var.t(this.w);
                    }
                } else {
                    df0Var.t(this.w);
                    Outline outline4 = this.f;
                    if (outline4 == null) {
                        outline4 = new Outline();
                        this.f = outline4;
                    }
                    Outline outline5 = outline4;
                    long jG = wa2.G(this.u);
                    long j = this.h;
                    long j2 = this.i;
                    if (j2 != 9205357640488583168L) {
                        jG = j2;
                    }
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    int i4 = (int) (jG >> 32);
                    int i5 = (int) (jG & 4294967295L);
                    outline5.setRoundRect(Math.round(Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i3)), Math.round(Float.intBitsToFloat(i4) + Float.intBitsToFloat(i2)), Math.round(Float.intBitsToFloat(i5) + Float.intBitsToFloat(i3)), this.j);
                    outline5.setAlpha(df0Var.a());
                    df0Var.k(outline5, (4294967295L & ((long) Math.round(Float.intBitsToFloat(i5)))) | (((long) Math.round(Float.intBitsToFloat(i4))) << 32));
                }
            } else {
                df0Var.t(false);
                df0Var.k(null, 0L);
            }
        }
        this.g = false;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0068 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x006a A[LOOP:0: B:14:0x002d->B:24:0x006a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:29:0x006d A[EDGE_INSN: B:29:0x006d->B:25:0x006d BREAK  A[LOOP:0: B:14:0x002d->B:24:0x006a], SYNTHETIC] */
    public final void b() {
        if (this.s && this.q == 0) {
            nn nnVar = this.r;
            bf0 bf0Var = (bf0) nnVar.b;
            if (bf0Var != null) {
                bf0Var.q--;
                bf0Var.b();
                nnVar.b = null;
            }
            y21 y21Var = (y21) nnVar.d;
            if (y21Var != null) {
                Object[] objArr = y21Var.b;
                long[] jArr = y21Var.a;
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
                                    bf0 bf0Var2 = (bf0) objArr[(i << 3) + i3];
                                    bf0Var2.q--;
                                    bf0Var2.b();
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
                y21Var.b();
            }
            this.a.p();
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x0096 A[LOOP:0: B:20:0x0059->B:30:0x0096, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:34:0x0099 A[EDGE_INSN: B:34:0x0099->B:31:0x0099 BREAK  A[LOOP:0: B:20:0x0059->B:30:0x0096], SYNTHETIC] */
    public final void c(w30 w30Var) {
        nn nnVar = this.r;
        nnVar.c = (bf0) nnVar.b;
        y21 y21Var = (y21) nnVar.d;
        if (y21Var != null && y21Var.h()) {
            y21 y21Var2 = (y21) nnVar.e;
            if (y21Var2 == null) {
                y21 y21Var3 = jr1.a;
                y21Var2 = new y21();
                nnVar.e = y21Var2;
            }
            y21Var2.j(y21Var);
            y21Var.b();
        }
        nnVar.a = true;
        this.d.k(w30Var);
        nnVar.a = false;
        bf0 bf0Var = (bf0) nnVar.c;
        if (bf0Var != null) {
            bf0Var.q--;
            bf0Var.b();
        }
        y21 y21Var4 = (y21) nnVar.e;
        if (y21Var4 == null || !y21Var4.h()) {
            return;
        }
        Object[] objArr = y21Var4.b;
        long[] jArr = y21Var4.a;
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
                            bf0 bf0Var2 = (bf0) objArr[(i << 3) + i3];
                            bf0Var2.q--;
                            bf0Var2.b();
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
        y21Var4.b();
    }

    public final za1 d() {
        za1 xa1Var;
        za1 za1Var = this.k;
        a8 a8Var = this.l;
        if (za1Var != null) {
            return za1Var;
        }
        if (a8Var != null) {
            wa1 wa1Var = new wa1(a8Var);
            this.k = wa1Var;
            return wa1Var;
        }
        long jG = wa2.G(this.u);
        long j = this.h;
        long j2 = this.i;
        if (j2 != 9205357640488583168L) {
            jG = j2;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L));
        float fIntBitsToFloat3 = Float.intBitsToFloat((int) (jG >> 32)) + fIntBitsToFloat;
        float fIntBitsToFloat4 = Float.intBitsToFloat((int) (jG & 4294967295L)) + fIntBitsToFloat2;
        float f = this.j;
        if (f > 0.0f) {
            xa1Var = new ya1(za1.a(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4, (((long) Float.floatToRawIntBits(f)) << 32) | (4294967295L & ((long) Float.floatToRawIntBits(f)))));
        } else {
            xa1Var = new xa1(new rl1(fIntBitsToFloat, fIntBitsToFloat2, fIntBitsToFloat3, fIntBitsToFloat4));
        }
        this.k = xa1Var;
        return xa1Var;
    }

    public final void e(float f, long j, long j2) {
        if (x71.b(this.h, j) && hx1.a(this.i, j2) && this.j == f && this.l == null) {
            return;
        }
        this.k = null;
        this.l = null;
        this.g = true;
        this.n = false;
        this.h = j;
        this.i = j2;
        this.j = f;
        a();
    }
}
