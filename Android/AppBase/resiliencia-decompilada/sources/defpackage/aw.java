package defpackage;

import android.view.InputDevice;
import android.view.KeyEvent;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class aw implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public aw(j90 j90Var, bu0 bu0Var) {
        this.f = (byte) 3;
        this.h = j90Var;
        this.g = bu0Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        long j;
        boolean zG = false;
        switch (this.f) {
            case 0:
                KeyEvent keyEvent = ((lp0) obj).a;
                if (((bu0) this.g).a() == tf0.g && keyEvent.getKeyCode() == 4 && np0.y(keyEvent) == 1) {
                    ((a62) this.h).d(null);
                    zG = true;
                }
                return Boolean.valueOf(zG);
            case 1:
                ay1 ay1Var = (ay1) obj;
                synchronized (dy1.c) {
                    j = dy1.e;
                    dy1.e = 1 + j;
                }
                return new c31(j, ay1Var, (kd0) this.g, (kd0) this.h);
            case 2:
                gq0 gq0Var = (gq0) this.g;
                Object obj2 = gq0Var.b;
                zl zlVar = (zl) this.h;
                synchronized (obj2) {
                    ((ArrayList) gq0Var.c).remove(zlVar);
                }
                return nc2.a;
            default:
                KeyEvent keyEvent2 = ((lp0) obj).a;
                j90 j90Var = (j90) this.h;
                InputDevice device = keyEvent2.getDevice();
                if (device != null && device.supportsSource(513) && ((!device.isVirtual() || keyEvent2.getSource() == 33554433) && np0.y(keyEvent2) == 2 && keyEvent2.getSource() != 257)) {
                    if (rc1.l(19, keyEvent2)) {
                        zG = ((m90) j90Var).g(5, true);
                    } else if (rc1.l(20, keyEvent2)) {
                        zG = ((m90) j90Var).g(6, true);
                    } else if (rc1.l(21, keyEvent2)) {
                        zG = ((m90) j90Var).g(3, true);
                    } else if (rc1.l(22, keyEvent2)) {
                        zG = ((m90) j90Var).g(4, true);
                    } else if (rc1.l(23, keyEvent2)) {
                        uy1 uy1Var = ((bu0) this.g).c;
                        if (uy1Var != null) {
                            ((qz) uy1Var).b();
                        }
                        zG = true;
                    }
                }
                return Boolean.valueOf(zG);
        }
    }

    public /* synthetic */ aw(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }
}
