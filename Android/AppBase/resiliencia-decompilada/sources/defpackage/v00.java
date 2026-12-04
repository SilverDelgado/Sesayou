package defpackage;

import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class v00 extends pg2 {
    public final /* synthetic */ w00 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v00(w00 w00Var) {
        super(1);
        this.h = w00Var;
    }

    @Override // defpackage.pg2
    public final th2 d(th2 th2Var, List list) {
        w00 w00Var = this.h;
        if (!w00Var.r) {
            View childAt = w00Var.getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, w00Var.getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, w00Var.getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                return th2Var.a.q(iMax, iMax2, iMax3, iMax4);
            }
        }
        return th2Var;
    }

    @Override // defpackage.pg2
    public final c81 e(xg2 xg2Var, c81 c81Var) {
        w00 w00Var = this.h;
        if (!w00Var.r) {
            View childAt = w00Var.getChildAt(0);
            int iMax = Math.max(0, childAt.getLeft());
            int iMax2 = Math.max(0, childAt.getTop());
            int iMax3 = Math.max(0, w00Var.getWidth() - childAt.getRight());
            int iMax4 = Math.max(0, w00Var.getHeight() - childAt.getBottom());
            if (iMax != 0 || iMax2 != 0 || iMax3 != 0 || iMax4 != 0) {
                zk0 zk0VarB = zk0.b(iMax, iMax2, iMax3, iMax4);
                int i = zk0VarB.a;
                zk0 zk0Var = (zk0) c81Var.g;
                int i2 = zk0VarB.b;
                int i3 = zk0VarB.c;
                int i4 = zk0VarB.d;
                return new c81(th2.a(zk0Var, i, i2, i3, i4), th2.a((zk0) c81Var.h, i, i2, i3, i4), (byte) 14);
            }
        }
        return c81Var;
    }
}
