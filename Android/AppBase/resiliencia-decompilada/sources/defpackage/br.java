package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class br implements ud0 {
    @Override // defpackage.ud0
    public final Object b(Object obj, Boolean bool, Object obj2, Object obj3, Object obj4, he0 he0Var, Integer num) {
        int i;
        String str = (String) obj;
        boolean zBooleanValue = bool.booleanValue();
        xu xuVar = (xu) obj2;
        pd0 pd0Var = (pd0) obj3;
        zc0 zc0Var = (zc0) obj4;
        int iIntValue = num.intValue();
        int i2 = iIntValue & 6;
        m01 m01Var = m01.a;
        if (i2 == 0) {
            i = (he0Var.f(m01Var) ? 4 : 2) | iIntValue;
        } else {
            i = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i |= he0Var.f(str) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i |= he0Var.g(zBooleanValue) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i |= he0Var.f(xuVar) ? 2048 : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i |= he0Var.h(pd0Var) ? 16384 : 8192;
        }
        if ((iIntValue & 196608) == 0) {
            i |= he0Var.h(zc0Var) ? 131072 : 65536;
        }
        if (he0Var.O(i & 1, (599187 & i) != 599186)) {
            dv.c(str, zBooleanValue, xuVar, m01Var, pd0Var, zc0Var, he0Var, (i & 458752) | ((i >> 3) & 1022) | ((i << 9) & 7168) | (57344 & i));
        } else {
            he0Var.R();
        }
        return nc2.a;
    }
}
