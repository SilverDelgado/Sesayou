package defpackage;

import android.view.DragEvent;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p6 implements View.OnDragListener, m20 {
    public final o20 a;
    public final jf b;
    public final o6 c;

    public p6() {
        o20 o20Var = new o20();
        o20Var.v = 0L;
        this.a = o20Var;
        this.b = new jf(0);
        this.c = new o6(this);
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        p1 p1Var = new p1((Object) dragEvent, (byte) 14);
        int action = dragEvent.getAction();
        z92 z92Var = z92.f;
        jf jfVar = this.b;
        o20 o20Var = this.a;
        switch (action) {
            case 1:
                ul1 ul1Var = new ul1();
                n20 n20Var = new n20(p1Var, o20Var, ul1Var);
                if (n20Var.k(o20Var) == z92Var) {
                    qa1.o(o20Var, n20Var);
                }
                boolean z = ul1Var.f;
                cf cfVar = new cf(jfVar);
                while (cfVar.hasNext()) {
                    ((o20) cfVar.next()).I0();
                }
                return z;
            case 2:
                o20Var.H0(p1Var);
                return false;
            case 3:
                return o20Var.E0();
            case 4:
                u3 u3Var = new u3(p1Var, (byte) 10);
                if (u3Var.k(o20Var) == z92Var) {
                    qa1.o(o20Var, u3Var);
                }
                jfVar.clear();
                return false;
            case 5:
                o20Var.F0();
                return false;
            case 6:
                o20Var.G0();
                return false;
            default:
                return false;
        }
    }
}
