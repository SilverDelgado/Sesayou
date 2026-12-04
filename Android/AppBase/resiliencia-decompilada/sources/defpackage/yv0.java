package defpackage;

import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class yv0 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ bw0 g;

    public /* synthetic */ yv0(bw0 bw0Var, byte b) {
        this.f = b;
        this.g = bw0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        bw0 bw0Var = this.g;
        switch (b) {
            case 0:
                e40 e40Var = bw0Var.h;
                if (e40Var != null) {
                    e40Var.setListSelectionHidden(true);
                    e40Var.requestLayout();
                }
                break;
            default:
                e40 e40Var2 = bw0Var.h;
                if (e40Var2 != null) {
                    WeakHashMap weakHashMap = we2.a;
                    if (e40Var2.isAttachedToWindow() && bw0Var.h.getCount() > bw0Var.h.getChildCount() && bw0Var.h.getChildCount() <= bw0Var.r) {
                        bw0Var.D.setInputMethodMode(2);
                        bw0Var.c();
                        break;
                    }
                }
                break;
        }
    }
}
