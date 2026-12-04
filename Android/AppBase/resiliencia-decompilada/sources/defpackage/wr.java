package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class wr {
    public final Object a;

    public wr(byte b) {
        switch (b) {
            case 1:
                this.a = new Object();
                break;
            case 2:
                this.a = u71.m(Boolean.FALSE);
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    public boolean a(int i, je0 je0Var, Object obj) {
        ArrayList arrayList = je0Var.a;
        if (arrayList == null) {
            b(i, je0Var, null);
            return true;
        }
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object obj2 = arrayList.get(i2);
            if (!(obj2 instanceof be0)) {
                if (!(obj2 instanceof je0)) {
                    dk.h(obj2, "Unexpected child source info ");
                    break;
                }
                if (a(i, (je0) obj2, obj)) {
                    b(0, je0Var, obj2);
                    return true;
                }
            } else if (obj2 == obj) {
                b(0, je0Var, obj2);
                return true;
            }
        }
        return false;
    }

    public void b(int i, je0 je0Var, Object obj) {
        ((ArrayList) this.a).add(new xr(i, null, null));
    }

    public abstract void c(lv1 lv1Var);

    public abstract void d();

    public abstract void e();

    public abstract Object f();

    public void g(int i, Object obj, je0 je0Var, Object obj2) {
        if (sm.d(obj, fs.a)) {
            b(i, je0Var, null);
        }
    }

    public abstract kd0 h(lv1 lv1Var);

    public abstract void i(um umVar);

    public abstract void j(Object obj);

    public void l() {
    }

    public void k(r92 r92Var) {
    }
}
