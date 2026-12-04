package defpackage;

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class vg implements gv, tw, Serializable {
    public final gv f;

    public vg(gv gvVar) {
        this.f = gvVar;
    }

    public tw e() {
        gv gvVar = this.f;
        if (gvVar instanceof tw) {
            return (tw) gvVar;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // defpackage.gv
    public final void h(Object obj) {
        ?? r2 = this;
        while (true) {
            vg vgVar = (vg) r2;
            gv gvVar = vgVar.f;
            gvVar.getClass();
            try {
                obj = vgVar.s(obj);
                if (obj == sw.f) {
                    return;
                }
            } catch (Throwable th) {
                obj = new rn1(th);
            }
            vgVar.t();
            if (!(gvVar instanceof vg)) {
                gvVar.h(obj);
                return;
            }
            r2 = gvVar;
        }
    }

    public gv p(gv gvVar, Object obj) {
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public StackTraceElement q() {
        int iIntValue;
        String strC;
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        sx sxVar = (sx) getClass().getAnnotation(sx.class);
        String str = null;
        if (sxVar == null || sxVar.v() < 1) {
            return null;
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            iIntValue = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            iIntValue = -1;
        }
        int i = iIntValue >= 0 ? sxVar.l()[iIntValue] : -1;
        go goVar = d91.n;
        go goVar2 = d91.o;
        if (goVar2 == null) {
            try {
                go goVar3 = new go(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                d91.o = goVar3;
                goVar2 = goVar3;
            } catch (Exception unused2) {
                d91.o = goVar;
                goVar2 = goVar;
            }
        }
        if (goVar2 != goVar && (method = goVar2.a) != null && (objInvoke = method.invoke(getClass(), null)) != null && (method2 = goVar2.b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = goVar2.c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                str = (String) objInvoke3;
            }
        }
        if (str == null) {
            strC = sxVar.c();
        } else {
            strC = str + '/' + sxVar.c();
        }
        return new StackTraceElement(strC, sxVar.m(), sxVar.f(), i);
    }

    public Object s(Object obj) {
        oa1.s(obj);
        return obj;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object objQ = q();
        if (objQ == null) {
            objQ = getClass().getName();
        }
        sb.append(objQ);
        return sb.toString();
    }

    public void t() {
    }
}
