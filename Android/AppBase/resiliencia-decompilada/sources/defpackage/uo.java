package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uo implements nv1 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uo(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.nv1
    public final Iterator iterator() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                return ((Iterable) obj).iterator();
            case 1:
                return (Iterator) obj;
            default:
                return new kv0((CharSequence) obj);
        }
    }
}
