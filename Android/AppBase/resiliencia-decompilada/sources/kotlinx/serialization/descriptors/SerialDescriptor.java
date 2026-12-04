package kotlinx.serialization.descriptors;

import defpackage.t50;
import defpackage.t61;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface SerialDescriptor {
    int a(String str);

    String b();

    t61 c();

    int d();

    String e(int i);

    default boolean f() {
        return false;
    }

    default List getAnnotations() {
        return t50.f;
    }

    List h(int i);

    SerialDescriptor i(int i);
}
