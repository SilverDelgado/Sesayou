package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class r70 implements Iterator, cp0 {
    public final Iterator g;
    public Object i;
    public final /* synthetic */ nv1 j;
    public final /* synthetic */ byte f = 1;
    public int h = -1;

    public r70(s70 s70Var) {
        this.j = s70Var;
        this.g = new i92((e32) s70Var.b);
    }

    public void a() {
        Object next;
        s70 s70Var = (s70) this.j;
        do {
            Iterator it = this.g;
            if (!it.hasNext()) {
                this.h = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) ((xq1) s70Var.c).k(next)).booleanValue());
        this.i = next;
        this.h = 1;
    }

    public void b() {
        Iterator it = this.g;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((e32) this.j).c.k(next)).booleanValue()) {
                this.h = 1;
                this.i = next;
                return;
            }
        }
        this.h = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f) {
            case 0:
                if (this.h == -1) {
                    a();
                }
                return this.h == 1;
            default:
                if (this.h == -1) {
                    b();
                }
                return this.h == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                if (this.h == -1) {
                    a();
                }
                if (this.h == 0) {
                    h81.b();
                    return null;
                }
                Object obj = this.i;
                this.i = null;
                this.h = -1;
                return obj;
            default:
                if (this.h == -1) {
                    b();
                }
                if (this.h == 0) {
                    h81.b();
                    return null;
                }
                Object obj2 = this.i;
                this.i = null;
                this.h = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public r70(e32 e32Var) {
        this.j = e32Var;
        this.g = e32Var.b.iterator();
    }
}
