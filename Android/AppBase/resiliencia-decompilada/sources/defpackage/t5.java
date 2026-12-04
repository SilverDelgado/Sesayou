package defpackage;

import android.graphics.Typeface;
import android.util.LongSparseArray;
import es.uma.seguridad.appbase.MainActivity;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t5 implements Runnable {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ t5(Object obj, Object obj2, byte b) {
        this.f = b;
        this.g = obj;
        this.h = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.f;
        Object obj = this.h;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                u5.b((x5) obj2, (LongSparseArray) obj);
                return;
            case 1:
                MainActivity mainActivity = (MainActivity) obj2;
                mainActivity.f.a(new dq((u81) obj, mainActivity));
                return;
            case 2:
                ((ae) obj2).k((Typeface) obj);
                return;
            case 3:
                c92 c92Var = (c92) obj;
                try {
                    ((Runnable) obj2).run();
                    return;
                } finally {
                    c92Var.a();
                }
            default:
                ri2 ri2Var = (ri2) obj2;
                su0 su0Var = (su0) obj;
                if (ri2Var.h) {
                    return;
                }
                ri2Var.i = su0Var;
                su0Var.a(ri2Var);
                return;
        }
    }
}
