package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface cz0 {
    default int b(nm0 nm0Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ny((xy0) list.get(i2), om0.g, rm0.g, b));
        }
        return g(new zm0(nm0Var, nm0Var.getLayoutDirection()), arrayList, eu.b(i, 0, 13)).c();
    }

    default int d(nm0 nm0Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ny((xy0) list.get(i2), om0.g, rm0.f, b));
        }
        return g(new zm0(nm0Var, nm0Var.getLayoutDirection()), arrayList, eu.b(0, i, 7)).e();
    }

    dz0 g(ez0 ez0Var, List list, long j);

    default int h(nm0 nm0Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ny((xy0) list.get(i2), om0.f, rm0.g, b));
        }
        return g(new zm0(nm0Var, nm0Var.getLayoutDirection()), arrayList, eu.b(i, 0, 13)).c();
    }

    default int j(nm0 nm0Var, List list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        byte b = 0;
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.add(new ny((xy0) list.get(i2), om0.f, rm0.f, b));
        }
        return g(new zm0(nm0Var, nm0Var.getLayoutDirection()), arrayList, eu.b(0, i, 7)).e();
    }
}
