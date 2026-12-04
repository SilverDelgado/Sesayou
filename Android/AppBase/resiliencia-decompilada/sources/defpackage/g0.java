package defpackage;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g0 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Collection g;

    public /* synthetic */ g0(Collection collection, byte b) {
        this.f = b;
        this.g = collection;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        boolean zContains;
        byte b = this.f;
        Collection<?> collection = this.g;
        switch (b) {
            case 0:
                zContains = collection.contains(obj);
                break;
            case 1:
                zContains = collection.contains(obj);
                break;
            default:
                zContains = ((List) obj).retainAll(collection);
                break;
        }
        return Boolean.valueOf(zContains);
    }
}
