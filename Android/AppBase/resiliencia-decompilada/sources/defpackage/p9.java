package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.view.ActionMode;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class p9 extends m22 implements kd0 {
    public final /* synthetic */ byte j;
    public boolean k;
    public final /* synthetic */ k42 l;
    public final /* synthetic */ Object m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ p9(k42 k42Var, Object obj, gv gvVar, byte b) {
        super(1, gvVar);
        this.j = b;
        this.l = k42Var;
        this.m = obj;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.j;
        nc2 nc2Var = nc2.a;
        Object obj2 = this.m;
        k42 k42Var = this.l;
        gv gvVar = (gv) obj;
        switch (b) {
            case 0:
                return new p9((q9) k42Var, (b42) obj2, gvVar, (byte) 0).s(nc2Var);
            default:
                return new p9((dh) k42Var, (ch) obj2, gvVar, (byte) 1).s(nc2Var);
        }
    }

    @Override // defpackage.vg
    public final Object s(Object obj) {
        m9 m9Var;
        byte b = this.j;
        sw swVar = sw.f;
        k42 k42Var = this.l;
        Object obj2 = this.m;
        nc2 nc2Var = nc2.a;
        switch (b) {
            case 0:
                q9 q9Var = (q9) k42Var;
                ry1 ry1Var = q9Var.e;
                View view = q9Var.a;
                boolean z = this.k;
                try {
                    if (!z) {
                        oa1.s(obj);
                        n9 n9Var = new n9();
                        b42 b42Var = (b42) obj2;
                        m9 m9Var2 = new m9(n9Var, new j9(q9Var, b42Var, (byte) 0), new j9(q9Var, b42Var, (byte) 1), view);
                        kd0 kd0Var = q9Var.b;
                        if (kd0Var != null && (m9Var = (m9) kd0Var.k(m9Var2)) != null) {
                            m9Var2 = m9Var;
                        }
                        Looper looperMyLooper = Looper.myLooper();
                        Handler handler = view.getHandler();
                        if (looperMyLooper == (handler != null ? handler.getLooper() : null)) {
                            ActionMode actionModeStartActionMode = view.startActionMode(new q80(m9Var2), 1);
                            if (actionModeStartActionMode != null) {
                                q9Var.h = actionModeStartActionMode;
                            }
                            return nc2Var;
                        }
                        o9 o9Var = q9Var.i;
                        if (o9Var == null) {
                            o9Var = new o9(q9Var, m9Var2, n9Var, (byte) 0);
                            q9Var.i = o9Var;
                        }
                        view.post(o9Var);
                        this.k = true;
                        Object objL = n9Var.a.l(this);
                        if (objL != swVar) {
                            objL = nc2Var;
                        }
                        if (objL == swVar) {
                            return swVar;
                        }
                    } else {
                        if (!z) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                    }
                    ry1Var.a();
                    Looper looperMyLooper2 = Looper.myLooper();
                    Handler handler2 = view.getHandler();
                    if (looperMyLooper2 != (handler2 != null ? handler2.getLooper() : null)) {
                        Runnable tVar = q9Var.j;
                        if (tVar == null) {
                            tVar = new t(q9Var, (byte) 4);
                            q9Var.j = tVar;
                        }
                        view.post(tVar);
                    } else {
                        ActionMode actionMode = q9Var.h;
                        if (actionMode != null) {
                            actionMode.finish();
                        }
                    }
                    o9 o9Var2 = q9Var.i;
                    if (o9Var2 != null) {
                        view.removeCallbacks(o9Var2);
                    }
                    q9Var.h = null;
                    return nc2Var;
                } catch (Throwable th) {
                    ry1Var.a();
                    Looper looperMyLooper3 = Looper.myLooper();
                    Handler handler3 = view.getHandler();
                    if (looperMyLooper3 != (handler3 != null ? handler3.getLooper() : null)) {
                        Runnable tVar2 = q9Var.j;
                        if (tVar2 == null) {
                            tVar2 = new t(q9Var, (byte) 4);
                            q9Var.j = tVar2;
                        }
                        view.post(tVar2);
                    } else {
                        ActionMode actionMode2 = q9Var.h;
                        if (actionMode2 != null) {
                            actionMode2.finish();
                        }
                    }
                    o9 o9Var3 = q9Var.i;
                    if (o9Var3 != null) {
                        view.removeCallbacks(o9Var3);
                    }
                    q9Var.h = null;
                    throw th;
                }
            default:
                ch chVar = (ch) obj2;
                jd1 jd1Var = ((dh) k42Var).c;
                boolean z2 = this.k;
                try {
                    if (!z2) {
                        oa1.s(obj);
                        jd1Var.setValue(chVar);
                        this.k = true;
                        Object objL2 = chVar.b.l(this);
                        if (objL2 != swVar) {
                            objL2 = nc2Var;
                        }
                        if (objL2 == swVar) {
                            return swVar;
                        }
                    } else {
                        if (!z2) {
                            dk.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        oa1.s(obj);
                    }
                    jd1Var.setValue(null);
                    return nc2Var;
                } catch (Throwable th2) {
                    jd1Var.setValue(null);
                    throw th2;
                }
        }
    }
}
