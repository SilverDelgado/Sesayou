package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class un {
    public final String a;
    public final ArrayList b = new ArrayList();
    public final HashSet c = new HashSet();
    public final ArrayList d = new ArrayList();
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();

    public un(String str) {
        this.a = str;
    }

    public static void a(un unVar, String str, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        if (!unVar.c.add(str)) {
            dk.k("Element with name '", str, "' is already registered in ", unVar.a);
            return;
        }
        unVar.b.add(str);
        unVar.d.add(serialDescriptor);
        unVar.e.add(t50.f);
        unVar.f.add(false);
    }
}
