package defpackage;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wc extends u71 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wc(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.sf2
    public final void a() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                cd cdVar = ((uc) obj).g;
                cdVar.r.setAlpha(1.0f);
                cdVar.u.d(null);
                cdVar.u = null;
                break;
            case 1:
                cd cdVar2 = (cd) obj;
                cdVar2.r.setAlpha(1.0f);
                cdVar2.u.d(null);
                cdVar2.u = null;
                break;
            default:
                cd cdVar3 = (cd) ((sk0) obj).h;
                cdVar3.r.setVisibility(8);
                PopupWindow popupWindow = cdVar3.s;
                if (popupWindow != null) {
                    popupWindow.dismiss();
                } else if (cdVar3.r.getParent() instanceof View) {
                    View view = (View) cdVar3.r.getParent();
                    WeakHashMap weakHashMap = we2.a;
                    view.requestApplyInsets();
                }
                cdVar3.r.removeAllViews();
                cdVar3.u.d(null);
                cdVar3.u = null;
                ViewGroup viewGroup = cdVar3.x;
                WeakHashMap weakHashMap2 = we2.a;
                viewGroup.requestApplyInsets();
                break;
        }
    }

    @Override // defpackage.u71, defpackage.sf2
    public void c() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                ((uc) obj).g.r.setVisibility(0);
                break;
            case 1:
                cd cdVar = (cd) obj;
                cdVar.r.setVisibility(0);
                cdVar.r.sendAccessibilityEvent(32);
                if (cdVar.r.getParent() instanceof View) {
                    View view = (View) cdVar.r.getParent();
                    WeakHashMap weakHashMap = we2.a;
                    view.requestApplyInsets();
                }
                break;
        }
    }
}
