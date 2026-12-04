package defpackage;

import android.graphics.drawable.Drawable;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rv1 implements kd0 {
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;

    public /* synthetic */ rv1(rv1 rv1Var, j jVar) {
        this.f = (byte) 7;
        this.g = rv1Var;
    }

    @Override // defpackage.kd0
    public final Object k(Object obj) {
        byte b = this.f;
        Object obj2 = this.g;
        switch (b) {
            case 0:
                obj.getClass();
                return ((z2) obj2).a();
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                of1 of1Var = (of1) obj;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    of1.h(of1Var, (pf1) arrayList.get(i), 0, 0);
                }
                return nc2.a;
            case 2:
                ex1 ex1Var = (ex1) obj2;
                lv1 lv1Var = ex1Var.f;
                lv1Var.getClass();
                if (!sm.d(ex1Var.f, lv1Var)) {
                    li1.b("Requested a SingleSubscriptionSnapshotFlowManager to manage multiple subscriptions");
                }
                y21 y21Var = ex1Var.e;
                Object obj3 = ex1Var.c;
                if (y21Var != null) {
                    if (obj3 != null) {
                        li1.b("workingSoleWatchedObject must be null when workingWatchSet is non-null");
                    }
                    y21Var.a(obj);
                } else if (obj3 == null) {
                    ex1Var.c = obj;
                } else {
                    y21 y21Var2 = jr1.a;
                    y21 y21Var3 = new y21();
                    y21Var3.a(obj3);
                    y21Var3.a(obj);
                    ex1Var.e = y21Var3;
                    ex1Var.c = null;
                }
                return nc2.a;
            case 3:
                ry1 ry1Var = (ry1) obj2;
                synchronized (ry1Var.g) {
                    qy1 qy1Var = ry1Var.i;
                    qy1Var.getClass();
                    Object obj4 = qy1Var.b;
                    obj4.getClass();
                    int i2 = qy1Var.d;
                    m21 m21Var = qy1Var.c;
                    if (m21Var == null) {
                        m21Var = new m21();
                        qy1Var.c = m21Var;
                        qy1Var.f.n(obj4, m21Var);
                    }
                    qy1Var.b(obj, i2, obj4, m21Var);
                }
                return nc2.a;
            case 4:
                lb lbVar = (lb) obj;
                ((od0) obj2).g(lbVar.e.getValue(), d91.s.b.k(lbVar.f));
                return nc2.a;
            case 5:
                Drawable drawable = (Drawable) obj2;
                w30 w30Var = (w30) obj;
                fm fmVarH = w30Var.C().h();
                drawable.setBounds(0, 0, (int) Float.intBitsToFloat((int) (w30Var.d() >> 32)), (int) Float.intBitsToFloat((int) (w30Var.d() & 4294967295L)));
                drawable.draw(g4.a(fmVarH));
                return nc2.a;
            case 6:
                ((kd0) obj).k((y32) obj2);
                return nc2.a;
            case 7:
                rv1 rv1Var = (rv1) obj2;
                aa2 aa2Var = (aa2) obj;
                if (aa2Var instanceof d3) {
                    rv1Var.k(((d3) aa2Var).t);
                    return Boolean.TRUE;
                }
                dk.t("TextContextMenuDataNode.TraverseKey key must only be attached to instances of TextContextMenuDataNode.");
                return null;
            case EstadoUi.Error.$stable /* 8 */:
                r52 r52Var = (r52) obj2;
                float fFloatValue = ((Float) obj).floatValue();
                fd1 fd1Var = r52Var.a;
                float fG = fd1Var.g() + fFloatValue;
                fd1 fd1Var2 = r52Var.b;
                if (fG > fd1Var2.g()) {
                    fFloatValue = fd1Var2.g() - fd1Var.g();
                } else if (fG < 0.0f) {
                    fFloatValue = -fd1Var.g();
                }
                fd1Var.h(fd1Var.g() + fFloatValue);
                return Float.valueOf(fFloatValue);
            default:
                qa2 qa2Var = (qa2) obj2;
                un unVar = (un) obj;
                unVar.getClass();
                un.a(unVar, "first", qa2Var.a.getDescriptor());
                un.a(unVar, "second", qa2Var.b.getDescriptor());
                un.a(unVar, "third", qa2Var.c.getDescriptor());
                return nc2.a;
        }
    }

    public /* synthetic */ rv1(Object obj, byte b) {
        this.f = b;
        this.g = obj;
    }
}
