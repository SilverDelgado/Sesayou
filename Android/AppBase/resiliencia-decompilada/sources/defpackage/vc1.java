package defpackage;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class vc1 extends t61 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ t61 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vc1(t61 t61Var, byte b) {
        super((byte) 1);
        this.b = b;
        this.c = t61Var;
    }

    @Override // defpackage.t61
    public final void c(zm1 zm1Var, Object obj) {
        byte b = this.b;
        t61 t61Var = this.c;
        switch (b) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        t61Var.c(zm1Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i = 0; i < length; i++) {
                        t61Var.c(zm1Var, Array.get(obj, i));
                    }
                    break;
                }
                break;
        }
    }
}
