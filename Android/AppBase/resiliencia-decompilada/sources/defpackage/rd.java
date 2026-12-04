package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class rd implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ rd(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.f;
        Object obj = this.g;
        switch (b) {
            case 0:
                zd zdVar = (zd) obj;
                if (!zdVar.getInternalPopup().a()) {
                    zdVar.k.m(zdVar.getTextDirection(), zdVar.getTextAlignment());
                }
                ViewTreeObserver viewTreeObserver = zdVar.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
                break;
            case 1:
                wd wdVar = (wd) obj;
                zd zdVar2 = wdVar.K;
                WeakHashMap weakHashMap = we2.a;
                if (zdVar2.isAttachedToWindow() && zdVar2.getGlobalVisibleRect(wdVar.I)) {
                    wdVar.s();
                    wdVar.c();
                } else {
                    wdVar.dismiss();
                }
                break;
            case 2:
                qm qmVar = (qm) obj;
                ArrayList arrayList = qmVar.m;
                if (qmVar.a() && arrayList.size() > 0) {
                    int i = 0;
                    if (!((pm) arrayList.get(0)).a.C) {
                        View view = qmVar.t;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj2 = arrayList.get(i);
                                i++;
                                ((pm) obj2).a.c();
                            }
                        } else {
                            qmVar.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                rz1 rz1Var = (rz1) obj;
                yz0 yz0Var = rz1Var.m;
                if (rz1Var.a() && !yz0Var.C) {
                    View view2 = rz1Var.r;
                    if (view2 != null && view2.isShown()) {
                        yz0Var.c();
                    } else {
                        rz1Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
