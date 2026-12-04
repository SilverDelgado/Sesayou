package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ov1 implements Iterator, gv, cp0 {
    public byte f;
    public Object g;
    public gv h;

    public final RuntimeException a() {
        byte b = this.f;
        if (b == 4) {
            return new NoSuchElementException();
        }
        if (b == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + ((int) this.f));
    }

    public final void b(Object obj, qn1 qn1Var) {
        this.g = obj;
        this.f = (byte) 3;
        this.h = qn1Var;
    }

    @Override // defpackage.gv
    public final iw f() {
        return r50.f;
    }

    @Override // defpackage.gv
    public final void h(Object obj) {
        oa1.s(obj);
        this.f = (byte) 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b;
        while (true) {
            b = this.f;
            if (b != 0) {
                break;
            }
            this.f = (byte) 5;
            gv gvVar = this.h;
            gvVar.getClass();
            this.h = null;
            gvVar.h(nc2.a);
        }
        if (b == 1) {
            throw null;
        }
        if (b == 2 || b == 3) {
            return true;
        }
        if (b == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f;
        if (b == 0 || b == 1) {
            if (hasNext()) {
                return next();
            }
            h81.b();
            return null;
        }
        if (b == 2) {
            this.f = (byte) 1;
            throw null;
        }
        if (b != 3) {
            throw a();
        }
        this.f = (byte) 0;
        Object obj = this.g;
        this.g = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
