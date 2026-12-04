package defpackage;

import android.os.Looper;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class su0 {
    public final boolean a;
    public ke b;
    public final gg2 c;
    public int d;
    public boolean e;
    public boolean f;
    public final ArrayList g;
    public iu0 h;
    public final zz1 i;

    public su0(pu0 pu0Var, boolean z) {
        new AtomicReference(null);
        this.a = z;
        this.b = new ke((byte) 7);
        this.c = new gg2(pu0Var);
        this.g = new ArrayList();
        iu0 iu0Var = iu0.g;
        this.h = iu0Var;
        this.i = vy0.a(iu0Var);
    }

    public final void a(ou0 ou0Var) {
        nu0 tyVar;
        ru0 ru0Var;
        pu0 pu0Var;
        hu0 hu0Var;
        ou0Var.getClass();
        c("addObserver");
        iu0 iu0Var = this.h;
        iu0 iu0Var2 = iu0.f;
        if (iu0Var != iu0Var2) {
            iu0Var2 = iu0.g;
        }
        ru0 ru0Var2 = new ru0();
        ru0Var2.a = iu0Var2;
        HashMap map = xu0.a;
        boolean z = ou0Var instanceof nu0;
        boolean z2 = ou0Var instanceof ry;
        byte b = 2;
        Object obj = null;
        byte b2 = 0;
        if (z && z2) {
            tyVar = new ty((ry) ou0Var, (nu0) ou0Var, b2);
        } else if (z2) {
            tyVar = new ty((ry) ou0Var, obj, b2);
        } else if (z) {
            tyVar = (nu0) ou0Var;
        } else {
            Class<?> cls = ou0Var.getClass();
            if (xu0.b(cls) == 2) {
                Object obj2 = xu0.b.get(cls);
                obj2.getClass();
                List list = (List) obj2;
                if (list.size() == 1) {
                    xu0.a((Constructor) list.get(0), ou0Var);
                    throw null;
                }
                int size = list.size();
                me0[] me0VarArr = new me0[size];
                if (size > 0) {
                    xu0.a((Constructor) list.get(0), ou0Var);
                    throw null;
                }
                tyVar = new ql1(me0VarArr, b);
            } else {
                tyVar = new ty(ou0Var);
            }
        }
        ru0Var2.b = tyVar;
        ke keVar = this.b;
        keVar.getClass();
        x21 x21Var = (x21) keVar.g;
        k70 k70Var = (k70) x21Var.g(ou0Var);
        if (k70Var != null) {
            ru0Var = k70Var.g;
        } else {
            k70 k70Var2 = new k70(ou0Var, ru0Var2);
            x21Var.n(ou0Var, k70Var2);
            k70 k70Var3 = (k70) keVar.i;
            if (k70Var3 == null) {
                keVar.h = k70Var2;
                keVar.i = k70Var2;
            } else {
                k70Var3.h = k70Var2;
                k70Var2.i = k70Var3;
                keVar.i = k70Var2;
            }
            ru0Var = null;
        }
        if (ru0Var == null && (pu0Var = (pu0) this.c.a.get()) != null) {
            b2 = (this.d != 0 || this.e) ? (byte) 1 : (byte) 0;
            iu0 iu0VarB = b(ou0Var);
            this.d++;
            while (ru0Var2.a.compareTo(iu0VarB) < 0) {
                ke keVar2 = this.b;
                keVar2.getClass();
                if (!((x21) keVar2.g).c(ou0Var)) {
                    break;
                }
                iu0 iu0Var3 = ru0Var2.a;
                ArrayList arrayList = this.g;
                arrayList.add(iu0Var3);
                fu0 fu0Var = hu0.Companion;
                iu0 iu0Var4 = ru0Var2.a;
                fu0Var.getClass();
                iu0Var4.getClass();
                int iOrdinal = iu0Var4.ordinal();
                if (iOrdinal == 1) {
                    hu0Var = hu0.ON_CREATE;
                } else if (iOrdinal != 2) {
                    hu0Var = iOrdinal != 3 ? null : hu0.ON_RESUME;
                } else {
                    hu0Var = hu0.ON_START;
                }
                if (hu0Var == null) {
                    dk.p(ru0Var2.a, "no event up from ");
                    return;
                } else {
                    ru0Var2.a(pu0Var, hu0Var);
                    to.c0(arrayList);
                    iu0VarB = b(ou0Var);
                }
            }
            if (b2 == 0) {
                h();
            }
            this.d--;
        }
    }

    public final iu0 b(ou0 ou0Var) {
        ke keVar = this.b;
        keVar.getClass();
        ou0Var.getClass();
        k70 k70Var = (k70) ((x21) keVar.g).g(ou0Var);
        k70 k70Var2 = k70Var != null ? k70Var.i : null;
        iu0 iu0Var = k70Var2 != null ? k70Var2.g.a : null;
        ArrayList arrayList = this.g;
        iu0 iu0Var2 = arrayList.isEmpty() ? null : (iu0) arrayList.get(arrayList.size() - 1);
        iu0 iu0Var3 = this.h;
        if (iu0Var == null || iu0Var.compareTo(iu0Var3) >= 0) {
            iu0Var = iu0Var3;
        }
        return (iu0Var2 == null || iu0Var2.compareTo(iu0Var) >= 0) ? iu0Var : iu0Var2;
    }

    public final void c(String str) {
        if (this.a) {
            qe.q().getClass();
            if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                return;
            }
            h81.e(hz1.m("Method ", str, " must be called on the main thread"));
        }
    }

    public final void d(hu0 hu0Var) {
        hu0Var.getClass();
        c("handleLifecycleEvent");
        e(hu0Var.a());
    }

    public final void e(iu0 iu0Var) {
        if (this.h == iu0Var) {
            return;
        }
        pu0 pu0Var = (pu0) this.c.a.get();
        iu0 iu0Var2 = this.h;
        iu0 iu0Var3 = iu0.g;
        iu0 iu0Var4 = iu0.f;
        if (iu0Var2 == iu0Var3 && iu0Var == iu0Var4) {
            throw new IllegalStateException(("State must be at least '" + iu0.h + "' to be moved to '" + iu0Var + "' in component " + pu0Var).toString());
        }
        if (iu0Var2 == iu0Var4 && iu0Var2 != iu0Var) {
            throw new IllegalStateException(("State is '" + iu0Var4 + "' and cannot be moved to `" + iu0Var + "` in component " + pu0Var).toString());
        }
        this.h = iu0Var;
        if (this.e || this.d != 0) {
            this.f = true;
            return;
        }
        this.e = true;
        h();
        this.e = false;
        if (this.h == iu0Var4) {
            this.b = new ke((byte) 7);
        }
    }

    public final void f(ou0 ou0Var) {
        ou0Var.getClass();
        c("removeObserver");
        ke keVar = this.b;
        keVar.getClass();
        k70 k70Var = (k70) ((x21) keVar.g).l(ou0Var);
        if (k70Var == null) {
            return;
        }
        k70 k70Var2 = k70Var.i;
        k70 k70Var3 = k70Var.h;
        if (k70Var2 == null) {
            keVar.h = k70Var3;
        } else {
            k70Var2.h = k70Var3;
        }
        k70 k70Var4 = k70Var.h;
        if (k70Var4 == null) {
            keVar.i = k70Var2;
        } else {
            k70Var4.i = k70Var2;
        }
        k70Var.j = true;
    }

    public final void g(iu0 iu0Var) {
        iu0Var.getClass();
        c("setCurrentState");
        e(iu0Var);
    }

    public final void h() {
        Object obj = this.c.a.get();
        if (obj == null) {
            dk.t("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
            return;
        }
        final pu0 pu0Var = (pu0) obj;
        while (true) {
            ke keVar = this.b;
            final byte b = 0;
            if (((x21) keVar.g).e == 0) {
                break;
            }
            k70 k70Var = (k70) keVar.h;
            if (k70Var == null) {
                h81.h("Collection is empty.");
                return;
            }
            iu0 iu0Var = k70Var.g.a;
            k70 k70Var2 = (k70) keVar.i;
            if (k70Var2 == null) {
                h81.h("Collection is empty.");
                return;
            }
            iu0 iu0Var2 = k70Var2.g.a;
            if (iu0Var == iu0Var2 && this.h == iu0Var2) {
                break;
            }
            this.f = false;
            iu0 iu0Var3 = this.h;
            if (k70Var == null) {
                h81.h("Collection is empty.");
                return;
            }
            if (iu0Var3.compareTo(iu0Var) < 0) {
                ke keVar2 = this.b;
                kd0 kd0Var = new kd0(this) { // from class: qu0
                    public final /* synthetic */ su0 g;

                    {
                        this.g = this;
                    }

                    @Override // defpackage.kd0
                    public final Object k(Object obj2) {
                        hu0 hu0Var;
                        hu0 hu0Var2;
                        byte b2 = b;
                        nc2 nc2Var = nc2.a;
                        pu0 pu0Var2 = pu0Var;
                        su0 su0Var = this.g;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b2) {
                            case 0:
                                entry.getClass();
                                ou0 ou0Var = (ou0) entry.getKey();
                                ru0 ru0Var = (ru0) entry.getValue();
                                while (true) {
                                    iu0 iu0Var4 = ru0Var.a;
                                    iu0 iu0Var5 = su0Var.h;
                                    ArrayList arrayList = su0Var.g;
                                    if (iu0Var4.compareTo(iu0Var5) <= 0 || su0Var.f) {
                                        return nc2Var;
                                    }
                                    ke keVar3 = su0Var.b;
                                    keVar3.getClass();
                                    ou0Var.getClass();
                                    if (!((x21) keVar3.g).c(ou0Var)) {
                                        return nc2Var;
                                    }
                                    fu0 fu0Var = hu0.Companion;
                                    iu0 iu0Var6 = ru0Var.a;
                                    fu0Var.getClass();
                                    iu0Var6.getClass();
                                    int iOrdinal = iu0Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        hu0Var = hu0.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        hu0Var = iOrdinal != 4 ? null : hu0.ON_PAUSE;
                                    } else {
                                        hu0Var = hu0.ON_STOP;
                                    }
                                    if (hu0Var == null) {
                                        h81.g(ru0Var.a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(hu0Var.a());
                                    ru0Var.a(pu0Var2, hu0Var);
                                    to.c0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ou0 ou0Var2 = (ou0) entry.getKey();
                                ru0 ru0Var2 = (ru0) entry.getValue();
                                while (true) {
                                    iu0 iu0Var7 = ru0Var2.a;
                                    iu0 iu0Var8 = su0Var.h;
                                    ArrayList arrayList2 = su0Var.g;
                                    if (iu0Var7.compareTo(iu0Var8) >= 0 || su0Var.f) {
                                        return nc2Var;
                                    }
                                    ke keVar4 = su0Var.b;
                                    keVar4.getClass();
                                    ou0Var2.getClass();
                                    if (!((x21) keVar4.g).c(ou0Var2)) {
                                        return nc2Var;
                                    }
                                    arrayList2.add(ru0Var2.a);
                                    fu0 fu0Var2 = hu0.Companion;
                                    iu0 iu0Var9 = ru0Var2.a;
                                    fu0Var2.getClass();
                                    iu0Var9.getClass();
                                    int iOrdinal2 = iu0Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        hu0Var2 = hu0.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        hu0Var2 = iOrdinal2 != 3 ? null : hu0.ON_RESUME;
                                    } else {
                                        hu0Var2 = hu0.ON_START;
                                    }
                                    if (hu0Var2 == null) {
                                        h81.g(ru0Var2.a, "no event up from ");
                                        return null;
                                    }
                                    ru0Var2.a(pu0Var2, hu0Var2);
                                    to.c0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                keVar2.getClass();
                for (k70 k70Var3 = (k70) keVar2.i; k70Var3 != null; k70Var3 = k70Var3.i) {
                    if (!k70Var3.j) {
                        kd0Var.k(k70Var3);
                    }
                }
            }
            k70 k70Var4 = (k70) this.b.i;
            if (!this.f && k70Var4 != null && this.h.compareTo(k70Var4.g.a) > 0) {
                ke keVar3 = this.b;
                final byte b2 = 1;
                kd0 kd0Var2 = new kd0(this) { // from class: qu0
                    public final /* synthetic */ su0 g;

                    {
                        this.g = this;
                    }

                    @Override // defpackage.kd0
                    public final Object k(Object obj2) {
                        hu0 hu0Var;
                        hu0 hu0Var2;
                        byte b3 = b2;
                        nc2 nc2Var = nc2.a;
                        pu0 pu0Var2 = pu0Var;
                        su0 su0Var = this.g;
                        Map.Entry entry = (Map.Entry) obj2;
                        switch (b3) {
                            case 0:
                                entry.getClass();
                                ou0 ou0Var = (ou0) entry.getKey();
                                ru0 ru0Var = (ru0) entry.getValue();
                                while (true) {
                                    iu0 iu0Var4 = ru0Var.a;
                                    iu0 iu0Var5 = su0Var.h;
                                    ArrayList arrayList = su0Var.g;
                                    if (iu0Var4.compareTo(iu0Var5) <= 0 || su0Var.f) {
                                        return nc2Var;
                                    }
                                    ke keVar4 = su0Var.b;
                                    keVar4.getClass();
                                    ou0Var.getClass();
                                    if (!((x21) keVar4.g).c(ou0Var)) {
                                        return nc2Var;
                                    }
                                    fu0 fu0Var = hu0.Companion;
                                    iu0 iu0Var6 = ru0Var.a;
                                    fu0Var.getClass();
                                    iu0Var6.getClass();
                                    int iOrdinal = iu0Var6.ordinal();
                                    if (iOrdinal == 2) {
                                        hu0Var = hu0.ON_DESTROY;
                                    } else if (iOrdinal != 3) {
                                        hu0Var = iOrdinal != 4 ? null : hu0.ON_PAUSE;
                                    } else {
                                        hu0Var = hu0.ON_STOP;
                                    }
                                    if (hu0Var == null) {
                                        h81.g(ru0Var.a, "no event down from ");
                                        return null;
                                    }
                                    arrayList.add(hu0Var.a());
                                    ru0Var.a(pu0Var2, hu0Var);
                                    to.c0(arrayList);
                                }
                                break;
                            default:
                                entry.getClass();
                                ou0 ou0Var2 = (ou0) entry.getKey();
                                ru0 ru0Var2 = (ru0) entry.getValue();
                                while (true) {
                                    iu0 iu0Var7 = ru0Var2.a;
                                    iu0 iu0Var8 = su0Var.h;
                                    ArrayList arrayList2 = su0Var.g;
                                    if (iu0Var7.compareTo(iu0Var8) >= 0 || su0Var.f) {
                                        return nc2Var;
                                    }
                                    ke keVar5 = su0Var.b;
                                    keVar5.getClass();
                                    ou0Var2.getClass();
                                    if (!((x21) keVar5.g).c(ou0Var2)) {
                                        return nc2Var;
                                    }
                                    arrayList2.add(ru0Var2.a);
                                    fu0 fu0Var2 = hu0.Companion;
                                    iu0 iu0Var9 = ru0Var2.a;
                                    fu0Var2.getClass();
                                    iu0Var9.getClass();
                                    int iOrdinal2 = iu0Var9.ordinal();
                                    if (iOrdinal2 == 1) {
                                        hu0Var2 = hu0.ON_CREATE;
                                    } else if (iOrdinal2 != 2) {
                                        hu0Var2 = iOrdinal2 != 3 ? null : hu0.ON_RESUME;
                                    } else {
                                        hu0Var2 = hu0.ON_START;
                                    }
                                    if (hu0Var2 == null) {
                                        h81.g(ru0Var2.a, "no event up from ");
                                        return null;
                                    }
                                    ru0Var2.a(pu0Var2, hu0Var2);
                                    to.c0(arrayList2);
                                }
                                break;
                        }
                    }
                };
                keVar3.getClass();
                for (k70 k70Var5 = (k70) keVar3.h; k70Var5 != null; k70Var5 = k70Var5.h) {
                    if (!k70Var5.j) {
                        kd0Var2.k(k70Var5);
                    }
                }
            }
        }
        this.f = false;
        this.i.g(this.h);
    }
}
