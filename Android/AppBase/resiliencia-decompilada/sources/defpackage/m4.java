package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m4 implements Runnable {
    public final /* synthetic */ byte f = 0;

    public /* synthetic */ m4() {
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f) {
            case 0:
                q21 q21Var = b5.U0;
                synchronized (q21Var) {
                    try {
                        int i = Build.VERSION.SDK_INT;
                        Object[] objArr = q21Var.a;
                        int i2 = q21Var.b;
                        int i3 = 0;
                        if (i < 30) {
                            while (i3 < i2) {
                                b5 b5Var = (b5) objArr[i3];
                                boolean showLayoutBounds = b5Var.getShowLayoutBounds();
                                Class cls = b5.R0;
                                b5Var.setShowLayoutBounds(wi2.r());
                                if (showLayoutBounds != b5Var.getShowLayoutBounds()) {
                                    b5Var.post(new k4(b5Var, (byte) 2));
                                }
                                i3++;
                            }
                        } else {
                            while (i3 < i2) {
                                b5 b5Var2 = (b5) objArr[i3];
                                b5Var2.post(new k4(b5Var2, (byte) 3));
                                i3++;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                return;
        }
    }

    public /* synthetic */ m4(ae aeVar, int i) {
    }

    private final void a() {
    }
}
