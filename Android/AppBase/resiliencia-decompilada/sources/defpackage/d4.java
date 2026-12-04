package defpackage;

import android.graphics.Rect;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillManager;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d4 extends fg implements i90 {
    public final p1 f;
    public final wu1 g;
    public final b5 h;
    public final tl1 i;
    public final String j;
    public final Rect k = new Rect();
    public final AutofillId l;
    public final e21 m;
    public boolean n;

    public d4(p1 p1Var, wu1 wu1Var, b5 b5Var, tl1 tl1Var, String str) {
        this.f = p1Var;
        this.g = wu1Var;
        this.h = b5Var;
        this.i = tl1Var;
        this.j = str;
        b5Var.setImportantForAutofill(1);
        AutofillId autofillId = b5Var.getAutofillId();
        if (autofillId == null) {
            throw hz1.h("Required value was null.");
        }
        this.l = autofillId;
        this.m = new e21();
    }

    @Override // defpackage.i90
    public final void a(t90 t90Var, t90 t90Var2) {
        dr0 dr0VarQ;
        pu1 pu1VarW;
        dr0 dr0VarQ2;
        pu1 pu1VarW2;
        if (t90Var != null && (dr0VarQ2 = to1.Q(t90Var)) != null && (pu1VarW2 = dr0VarQ2.w()) != null) {
            x21 x21Var = pu1VarW2.f;
            if (x21Var.b(ou1.g) || x21Var.b(ou1.h)) {
                ((AutofillManager) this.f.g).notifyViewExited(this.h, dr0VarQ2.g);
            }
        }
        if (t90Var2 == null || (dr0VarQ = to1.Q(t90Var2)) == null || (pu1VarW = dr0VarQ.w()) == null) {
            return;
        }
        x21 x21Var2 = pu1VarW.f;
        if (x21Var2.b(ou1.g) || x21Var2.b(ou1.h)) {
            int i = dr0VarQ.g;
            this.i.b.g(i, new b4(this, i));
        }
    }
}
