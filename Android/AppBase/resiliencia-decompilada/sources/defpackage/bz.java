package defpackage;

import android.util.Log;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class bz {
    public final ViewGroup a;
    public final ArrayList b;
    public final ArrayList c;
    public boolean d;
    public boolean e;
    public boolean f;

    public bz(ViewGroup viewGroup) {
        viewGroup.getClass();
        this.a = viewGroup;
        this.b = new ArrayList();
        this.c = new ArrayList();
    }

    public final void a(ArrayList arrayList, boolean z) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        if (listIterator.hasPrevious()) {
            throw null;
        }
        if (dc0.J(2)) {
            Log.v("FragmentManager", "Executing operations from null to null");
        }
        new ArrayList();
        new ArrayList();
        throw null;
    }

    public final void b() {
        if (this.f) {
            return;
        }
        if (!this.a.isAttachedToWindow()) {
            c();
            this.e = false;
            return;
        }
        synchronized (this.b) {
            try {
                ArrayList arrayList = new ArrayList(this.c);
                this.c.clear();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    iz1 iz1Var = (iz1) obj;
                    if (!this.b.isEmpty()) {
                        throw null;
                    }
                    iz1Var.getClass();
                }
                int size2 = arrayList.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    iz1 iz1Var2 = (iz1) obj2;
                    if (this.d) {
                        if (dc0.J(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Completing non-seekable operation " + iz1Var2);
                        }
                        iz1Var2.b();
                        throw null;
                    }
                    if (dc0.J(2)) {
                        Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + iz1Var2);
                    }
                    iz1Var2.a(this.a);
                    this.d = false;
                    this.c.add(iz1Var2);
                }
                if (this.b.isEmpty()) {
                    return;
                }
                e();
                ArrayList arrayList2 = new ArrayList(this.b);
                if (arrayList2.isEmpty()) {
                    return;
                }
                this.b.clear();
                this.c.addAll(arrayList2);
                if (dc0.J(2)) {
                    Log.v("FragmentManager", "SpecialEffectsController: Executing pending operations");
                }
                a(arrayList2, this.e);
                throw null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c() {
        String str;
        String str2;
        if (dc0.J(2)) {
            Log.v("FragmentManager", "SpecialEffectsController: Forcing all operations to complete");
        }
        boolean zIsAttachedToWindow = this.a.isAttachedToWindow();
        synchronized (this.b) {
            try {
                e();
                d(this.b);
                ArrayList arrayList = new ArrayList(this.c);
                int size = arrayList.size();
                int i = 0;
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((iz1) obj).getClass();
                }
                int size2 = arrayList.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    iz1 iz1Var = (iz1) obj2;
                    if (dc0.J(2)) {
                        if (zIsAttachedToWindow) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str2 + "Cancelling running operation " + iz1Var);
                    }
                    iz1Var.a(this.a);
                }
                ArrayList arrayList2 = new ArrayList(this.b);
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    ((iz1) obj3).getClass();
                }
                int size4 = arrayList2.size();
                while (i < size4) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    iz1 iz1Var2 = (iz1) obj4;
                    if (dc0.J(2)) {
                        if (zIsAttachedToWindow) {
                            str = "";
                        } else {
                            str = "Container " + this.a + " is not attached to window. ";
                        }
                        Log.v("FragmentManager", "SpecialEffectsController: " + str + "Cancelling pending operation " + iz1Var2);
                    }
                    iz1Var2.a(this.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(ArrayList arrayList) {
        if (arrayList.size() > 0) {
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((iz1) obj).getClass();
            to.Z(null, arrayList2);
        }
        List listV0 = oo.v0(oo.y0(arrayList2));
        int size2 = listV0.size();
        for (int i2 = 0; i2 < size2; i2++) {
            gz1 gz1Var = (gz1) listV0.get(i2);
            gz1Var.getClass();
            ViewGroup viewGroup = this.a;
            viewGroup.getClass();
            if (!gz1Var.a) {
                gz1Var.c(viewGroup);
            }
            gz1Var.a = true;
        }
    }

    public final void e() {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((iz1) obj).getClass();
        }
    }
}
