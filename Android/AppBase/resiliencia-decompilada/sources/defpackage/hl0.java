package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hl0 implements ac1 {
    public final og2 a;
    public final k12 b;

    public hl0(og2 og2Var, k12 k12Var) {
        this.a = og2Var;
        this.b = k12Var;
    }

    @Override // defpackage.ac1
    public final float a(mq0 mq0Var) {
        og2 og2Var = this.a;
        k12 k12Var = this.b;
        return k12Var.m0(og2Var.d(k12Var, mq0Var));
    }

    @Override // defpackage.ac1
    public final float b(mq0 mq0Var) {
        og2 og2Var = this.a;
        k12 k12Var = this.b;
        return k12Var.m0(og2Var.c(k12Var, mq0Var));
    }

    @Override // defpackage.ac1
    public final float c() {
        og2 og2Var = this.a;
        k12 k12Var = this.b;
        return k12Var.m0(og2Var.a(k12Var));
    }

    @Override // defpackage.ac1
    public final float d() {
        og2 og2Var = this.a;
        k12 k12Var = this.b;
        return k12Var.m0(og2Var.b(k12Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hl0)) {
            return false;
        }
        hl0 hl0Var = (hl0) obj;
        return sm.d(this.a, hl0Var.a) && this.b.equals(hl0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ')';
    }
}
