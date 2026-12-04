package defpackage;

import android.view.ViewGroup;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uc implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ cd g;

    public /* synthetic */ uc(cd cdVar, byte b) {
        this.f = b;
        this.g = cdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        byte b = this.f;
        cd cdVar = this.g;
        byte b2 = 0;
        switch (b) {
            case 0:
                if ((cdVar.V & 1) != 0) {
                    cdVar.l(0);
                }
                if ((cdVar.V & 4096) != 0) {
                    cdVar.l(108);
                }
                cdVar.U = false;
                cdVar.V = 0;
                break;
            default:
                cdVar.s.showAtLocation(cdVar.r, 55, 0, 0);
                pf2 pf2Var = cdVar.u;
                if (pf2Var != null) {
                    pf2Var.b();
                }
                if (cdVar.w && (viewGroup = cdVar.x) != null) {
                    WeakHashMap weakHashMap = we2.a;
                    if (viewGroup.isLaidOut()) {
                        cdVar.r.setAlpha(0.0f);
                        pf2 pf2VarA = we2.a(cdVar.r);
                        pf2VarA.a(1.0f);
                        cdVar.u = pf2VarA;
                        pf2VarA.d(new wc(this, b2));
                    }
                }
                cdVar.r.setAlpha(1.0f);
                cdVar.r.setVisibility(0);
                break;
        }
    }
}
