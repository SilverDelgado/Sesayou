package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public interface ez0 extends nm0 {
    dz0 O(int i, int i2, Map map, kd0 kd0Var, kd0 kd0Var2);

    default dz0 d0(int i, int i2, Map map, kd0 kd0Var) {
        return O(i, i2, map, null, kd0Var);
    }
}
