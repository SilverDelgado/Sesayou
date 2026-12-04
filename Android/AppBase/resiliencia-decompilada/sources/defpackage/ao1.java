package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ao1 extends c0 {
    public final List f;

    public ao1(List list) {
        list.getClass();
        this.f = list;
    }

    @Override // defpackage.r
    public final int a() {
        return this.f.size();
    }

    @Override // java.util.List
    public final Object get(int i) {
        if (i >= 0 && i <= d91.z(this)) {
            return this.f.get(d91.z(this) - i);
        }
        StringBuilder sbQ = hz1.q(i, "Element index ", " must be in range [");
        sbQ.append(new am0(0, d91.z(this), 1));
        sbQ.append("].");
        throw new IndexOutOfBoundsException(sbQ.toString());
    }

    @Override // defpackage.c0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zn1(this, 0);
    }

    @Override // defpackage.c0, java.util.List
    public final ListIterator listIterator() {
        return new zn1(this, 0);
    }

    @Override // defpackage.c0, java.util.List
    public final ListIterator listIterator(int i) {
        return new zn1(this, i);
    }
}
