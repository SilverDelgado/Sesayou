package defpackage;

import android.view.View;
import android.view.ViewGroup;
import es.uma.seguridad.appbase.R;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti2 {
    public static final ViewGroup.LayoutParams a = new ViewGroup.LayoutParams(-2, -2);

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x007b  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ri2 a(v vVar, ds dsVar, uq uqVar) {
        b5 b5Var;
        ri2 ri2Var;
        Object[] objArr = 0;
        if (ve0.a.compareAndSet(false, true)) {
            ik ikVarA = p5.a(1, 6, null);
            wi2.v(p5.b((iw) aa.r.getValue()), null, new k(ikVarA, objArr == true ? 1 : 0, (byte) 7), 3);
            u3 u3Var = new u3(ikVarA, (byte) 11);
            synchronized (dy1.c) {
                dy1.i = oo.p0(dy1.i, u3Var);
            }
            dy1.c();
        }
        if (vVar.getChildCount() > 0) {
            View childAt = vVar.getChildAt(0);
            b5Var = childAt instanceof b5 ? (b5) childAt : null;
            if (b5Var != null) {
                b5Var.setComposeViewContext(dsVar);
            }
            if (b5Var == null) {
                b5Var = new b5(vVar.getContext(), dsVar);
                vVar.addView(b5Var.getView(), a);
            }
            b5Var.setComposeViewContext(dsVar);
            if (vVar.getComposeViewContext$ui() != null) {
                dsVar.c();
                b5Var.setComposeViewContextIncrementedDuringInit$ui(true);
            }
            Object tag = b5Var.getTag(R.id.wrapped_composition_tag);
            ri2Var = tag instanceof ri2 ? (ri2) tag : null;
            if (ri2Var == null) {
                ri2Var = new ri2(b5Var, new ss(dsVar.b, new ic2(b5Var.getRoot())));
                b5Var.setTag(R.id.wrapped_composition_tag, ri2Var);
            }
            ri2Var.c(uqVar);
            b5Var.setFrameEndScheduler$ui(new si2(dsVar.b));
            return ri2Var;
        }
        vVar.removeAllViews();
        b5Var = null;
        if (b5Var == null) {
            b5Var = new b5(vVar.getContext(), dsVar);
            vVar.addView(b5Var.getView(), a);
        }
        b5Var.setComposeViewContext(dsVar);
        if (vVar.getComposeViewContext$ui() != null) {
            dsVar.c();
            b5Var.setComposeViewContextIncrementedDuringInit$ui(true);
        }
        Object tag2 = b5Var.getTag(R.id.wrapped_composition_tag);
        if (tag2 instanceof ri2) {
        }
        if (ri2Var == null) {
            ri2Var = new ri2(b5Var, new ss(dsVar.b, new ic2(b5Var.getRoot())));
            b5Var.setTag(R.id.wrapped_composition_tag, ri2Var);
        }
        ri2Var.c(uqVar);
        b5Var.setFrameEndScheduler$ui(new si2(dsVar.b));
        return ri2Var;
    }
}
