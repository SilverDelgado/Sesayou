package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class n22 extends t01 {
    public final Object a;
    public final Object b;
    public final PointerInputEventHandler c;

    public n22(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler, int i) {
        obj2 = (i & 2) != 0 ? null : obj2;
        this.a = obj;
        this.b = obj2;
        this.c = pointerInputEventHandler;
    }

    @Override // defpackage.t01
    public final o01 d() {
        return new t22(this.a, this.b, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n22)) {
            return false;
        }
        n22 n22Var = (n22) obj;
        return sm.d(this.a, n22Var.a) && sm.d(this.b, n22Var.b) && this.c == n22Var.c;
    }

    @Override // defpackage.t01
    public final void f(o01 o01Var) {
        t22 t22Var = (t22) o01Var;
        Object obj = t22Var.t;
        Object obj2 = this.a;
        boolean z = !sm.d(obj, obj2);
        t22Var.t = obj2;
        Object obj3 = t22Var.u;
        Object obj4 = this.b;
        if (!sm.d(obj3, obj4)) {
            z = true;
        }
        t22Var.u = obj4;
        Class<?> cls = t22Var.v.getClass();
        PointerInputEventHandler pointerInputEventHandler = this.c;
        if (cls == pointerInputEventHandler.getClass() ? z : true) {
            t22Var.G0();
        }
        t22Var.v = pointerInputEventHandler;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.b;
        return this.c.hashCode() + ((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 961);
    }
}
