package defpackage;

import android.view.View;
import android.view.translation.ViewTranslationCallback;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class k5 implements ViewTranslationCallback {
    public static final k5 a = new k5();

    public final boolean onClearTranslation(View view) {
        zc0 zc0Var;
        view.getClass();
        x5 contentCaptureManager$ui = ((b5) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.j = s5.f;
        vl0 vl0VarE = contentCaptureManager$ui.e();
        Object[] objArr = vl0VarE.c;
        long[] jArr = vl0VarE.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        x21 x21Var = ((vu1) objArr[(i << 3) + i3]).a.d.f;
                        Object objG = x21Var.g(xu1.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (objG != null) {
                            Object objG2 = x21Var.g(ou1.n);
                            t0 t0Var = (t0) (objG2 != null ? objG2 : null);
                            if (t0Var != null && (zc0Var = (zc0) t0Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onHideTranslation(View view) {
        kd0 kd0Var;
        view.getClass();
        x5 contentCaptureManager$ui = ((b5) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.j = s5.f;
        vl0 vl0VarE = contentCaptureManager$ui.e();
        Object[] objArr = vl0VarE.c;
        long[] jArr = vl0VarE.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        x21 x21Var = ((vu1) objArr[(i << 3) + i3]).a.d.f;
                        Object objG = x21Var.g(xu1.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (sm.d(objG, Boolean.TRUE)) {
                            Object objG2 = x21Var.g(ou1.m);
                            t0 t0Var = (t0) (objG2 != null ? objG2 : null);
                            if (t0Var != null && (kd0Var = (kd0) t0Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }

    public final boolean onShowTranslation(View view) {
        kd0 kd0Var;
        view.getClass();
        x5 contentCaptureManager$ui = ((b5) view).getContentCaptureManager$ui();
        contentCaptureManager$ui.getClass();
        contentCaptureManager$ui.j = s5.g;
        vl0 vl0VarE = contentCaptureManager$ui.e();
        Object[] objArr = vl0VarE.c;
        long[] jArr = vl0VarE.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return true;
        }
        int i = 0;
        while (true) {
            long j = jArr[i];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i2 = 8 - ((~(i - length)) >>> 31);
                for (int i3 = 0; i3 < i2; i3++) {
                    if ((255 & j) < 128) {
                        x21 x21Var = ((vu1) objArr[(i << 3) + i3]).a.d.f;
                        Object objG = x21Var.g(xu1.E);
                        if (objG == null) {
                            objG = null;
                        }
                        if (sm.d(objG, Boolean.FALSE)) {
                            Object objG2 = x21Var.g(ou1.m);
                            t0 t0Var = (t0) (objG2 != null ? objG2 : null);
                            if (t0Var != null && (kd0Var = (kd0) t0Var.b) != null) {
                            }
                        }
                    }
                    j >>= 8;
                }
                if (i2 != 8) {
                    return true;
                }
            }
            if (i == length) {
                return true;
            }
            i++;
        }
    }
}
