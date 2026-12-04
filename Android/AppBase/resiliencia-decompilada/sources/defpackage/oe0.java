package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oe0 implements Iterator, cp0 {
    public final /* synthetic */ byte f;
    public int g;
    public Object h;
    public final Object i;

    public oe0(a31 a31Var) {
        this.f = (byte) 2;
        this.i = a31Var;
        this.g = -1;
        this.h = ec1.m(new z21(a31Var, this, null));
    }

    public void a() {
        Object objK;
        int i = this.g;
        s70 s70Var = (s70) this.i;
        if (i == -2) {
            objK = ((zc0) s70Var.b).a();
        } else {
            kd0 kd0Var = s70Var.c;
            Object obj = this.h;
            obj.getClass();
            objK = kd0Var.k(obj);
        }
        this.h = objK;
        this.g = objK == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f) {
            case 0:
                if (this.g < 0) {
                    a();
                }
                return this.g == 1;
            case 1:
                return ((ov1) this.h).hasNext();
            case 2:
                return ((ov1) this.h).hasNext();
            default:
                return this.g < ((Map) this.i).size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = null;
        switch (this.f) {
            case 0:
                if (this.g < 0) {
                    a();
                }
                if (this.g == 0) {
                    h81.b();
                    return null;
                }
                Object obj2 = this.h;
                obj2.getClass();
                this.g = -1;
                return obj2;
            case 1:
                return ((ov1) this.h).next();
            case 2:
                return ((ov1) this.h).next();
            default:
                if (hasNext()) {
                    obj = this.h;
                    this.g++;
                    Object obj3 = ((Map) this.i).get(obj);
                    if (obj3 == null) {
                        throw new ConcurrentModificationException("Hash code of an element (" + obj + ") has changed after it was added to the persistent set.");
                    }
                    this.h = ((qv0) obj3).b;
                } else {
                    h81.b();
                }
                return obj;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        byte b = this.f;
        Object obj = this.i;
        switch (b) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                int i = this.g;
                if (i != -1) {
                    ((t21) obj).g.i(i);
                    this.g = -1;
                    return;
                }
                return;
            case 2:
                int i2 = this.g;
                if (i2 != -1) {
                    ((a31) obj).g.m(i2);
                    this.g = -1;
                    return;
                }
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public oe0(s70 s70Var) {
        this.f = (byte) 0;
        this.i = s70Var;
        this.g = -2;
    }

    public oe0(Object obj, Map map) {
        this.f = (byte) 3;
        this.h = obj;
        this.i = map;
    }

    public oe0(t21 t21Var) {
        this.f = (byte) 1;
        this.i = t21Var;
        this.g = -1;
        this.h = ec1.m(new s21(t21Var, this, null));
    }
}
