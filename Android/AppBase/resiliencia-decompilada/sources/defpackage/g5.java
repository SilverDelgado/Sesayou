package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityEvent;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class g5 extends fq0 implements kd0 {
    public final /* synthetic */ byte g;
    public final /* synthetic */ h5 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g5(h5 h5Var, byte b) {
        super(1);
        this.g = b;
        this.h = h5Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.g;
        h5 h5Var = this.h;
        switch (b) {
            case 0:
                View view = h5Var.i;
                return Boolean.valueOf(view.getParent().requestSendAccessibilityEvent(view, (AccessibilityEvent) obj));
            default:
                vr1 vr1Var = (vr1) obj;
                if (vr1Var.g.contains(vr1Var)) {
                    sb1 snapshotObserver = h5Var.i.getSnapshotObserver();
                    snapshotObserver.a.c(vr1Var, h5Var.R, new s4(vr1Var, h5Var, (byte) 1));
                }
                return nc2.a;
        }
    }
}
