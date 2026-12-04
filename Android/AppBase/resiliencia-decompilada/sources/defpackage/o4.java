package defpackage;

import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o4 extends o01 implements kj, ru1, qp0, uq0, aa2 {
    public final u3 t = new u3(this, 2);
    public final /* synthetic */ b5 u;

    public o4(b5 b5Var) {
        this.u = b5Var;
    }

    @Override // defpackage.qp0
    public final boolean S(KeyEvent keyEvent) {
        c90 c90Var;
        int[] iArr = g90.a;
        long jT = np0.t(keyEvent);
        Integer num = null;
        byte b = 1;
        if (jp0.a(jT, jp0.b)) {
            c90Var = new c90(2);
        } else if (jp0.a(jT, jp0.c)) {
            c90Var = new c90(1);
        } else if (jp0.a(jT, jp0.p)) {
            c90Var = new c90(keyEvent.isShiftPressed() ? 2 : 1);
        } else if (jp0.a(jT, jp0.g)) {
            c90Var = new c90(4);
        } else if (jp0.a(jT, jp0.f)) {
            c90Var = new c90(3);
        } else if (jp0.a(jT, jp0.d) || jp0.a(jT, jp0.C)) {
            c90Var = new c90(5);
        } else if (jp0.a(jT, jp0.e) || jp0.a(jT, jp0.D)) {
            c90Var = new c90(6);
        } else if (jp0.a(jT, jp0.h) || jp0.a(jT, jp0.r) || jp0.a(jT, jp0.E)) {
            c90Var = new c90(7);
        } else {
            c90Var = (jp0.a(jT, jp0.a) || jp0.a(jT, jp0.u)) ? new c90(8) : null;
        }
        if (c90Var != null) {
            int i = c90Var.a;
            if (np0.y(keyEvent) == 2) {
                b5 b5Var = this.u;
                ((m90) b5Var.getFocusOwner()).getClass();
                Boolean boolE = ((m90) b5Var.getFocusOwner()).e(i, b5Var.getEmbeddedViewFocusRect(), new u3(c90Var, b));
                if (boolE != null ? boolE.booleanValue() : true) {
                    return true;
                }
                if (i == 1 || i == 2) {
                    if (i == 5) {
                        num = 33;
                    } else if (i == 6) {
                        num = 130;
                    } else if (i == 3) {
                        num = 17;
                    } else if (i == 4) {
                        num = 66;
                    } else if (i == 1) {
                        num = 2;
                    } else if (i == 2) {
                        num = 1;
                    }
                    int iIntValue = num != null ? num.intValue() : 2;
                    FocusFinder focusFinder = FocusFinder.getInstance();
                    View rootView = b5Var.getRootView();
                    rootView.getClass();
                    View viewFindNextFocus = focusFinder.findNextFocus((ViewGroup) rootView, b5Var.getView(), iIntValue);
                    if (viewFindNextFocus == null || viewFindNextFocus.equals(b5Var)) {
                        return ((m90) b5Var.getFocusOwner()).h(i);
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.kj
    public final Object a0(s61 s61Var, s4 s4Var, hv hvVar) {
        long jS = s61Var.S(0L);
        rl1 rl1Var = (rl1) s4Var.a();
        rl1 rl1VarI = rl1Var != null ? rl1Var.i(jS) : null;
        if (rl1VarI != null) {
            this.u.requestRectangleOnScreen(new Rect((int) rl1VarI.a, (int) rl1VarI.b, (int) rl1VarI.c, (int) rl1VarI.d), false);
        }
        return nc2.a;
    }

    @Override // defpackage.uq0
    public final dz0 e(ez0 ez0Var, xy0 xy0Var, long j) {
        pf1 pf1VarE = xy0Var.e(j);
        return ez0Var.O(pf1VarE.f, pf1VarE.g, u50.f, this.t, new n4(pf1VarE, (byte) 0));
    }

    @Override // defpackage.qp0
    public final boolean k(KeyEvent keyEvent) {
        return false;
    }

    @Override // defpackage.aa2
    public final Object p() {
        return "androidx.compose.ui.layout.WindowInsetsRulers";
    }

    @Override // defpackage.ru1
    public final void e0(bv1 bv1Var) {
    }
}
