package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ak1 {
    public final st0 a;

    public ak1(zc0 zc0Var) {
        this.a = new st0(zc0Var);
    }

    public sc a(Object obj) {
        return new sc(this, obj, obj == null, null, true);
    }

    public kd2 b() {
        return this.a;
    }

    public final kd2 c(sc scVar, kd2 kd2Var) {
        l40 l40Var;
        kd2 kd2Var2 = null;
        kd2Var2 = null;
        kd2Var2 = null;
        kd2Var2 = null;
        kd2Var2 = null;
        kd2Var2 = null;
        if (kd2Var instanceof l40) {
            if (scVar.b) {
                l40Var = (l40) kd2Var;
                l40Var.a.setValue(scVar.b());
            }
        } else if (kd2Var instanceof f02) {
            if ((scVar.a || scVar.f != null) && !scVar.b) {
                f02 f02Var = (f02) kd2Var;
                if (sm.d(scVar.b(), f02Var.a)) {
                    kd2Var2 = f02Var;
                }
            }
        } else if (kd2Var instanceof zs) {
            scVar.getClass();
        }
        if (kd2Var2 != null) {
            kd2Var2 = l40Var;
            return kd2Var2;
        }
        if (!scVar.b) {
            kd2Var2 = l40Var;
            return new f02(scVar.b());
        }
        Object obj = scVar.f;
        v01 v01Var = (v01) scVar.e;
        if (v01Var == null) {
            kd2Var2 = l40Var;
            v01Var = v01.w;
        }
        kd2Var2 = l40Var;
        return new l40(new jd1(obj, v01Var));
    }
}
