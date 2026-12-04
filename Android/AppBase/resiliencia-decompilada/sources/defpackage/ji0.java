package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ji0 implements ne, z71, xd2 {
    public int f;
    public int g;
    public Object h;

    public ji0(int i, int i2, m40 m40Var) {
        this.f = i;
        this.g = i2;
        this.h = new a4((i80) new p80(i, i2, m40Var));
    }

    @Override // defpackage.ne
    public void c(int i, Object obj) {
        ((ne) this.h).c(i + (this.g == 0 ? this.f : 0), obj);
    }

    @Override // defpackage.ne
    public void d(Object obj) {
        this.g++;
        ((ne) this.h).d(obj);
    }

    @Override // defpackage.ne
    public void e() {
        ((ne) this.h).e();
    }

    @Override // defpackage.ne
    public void f(int i, Object obj) {
        ((ne) this.h).f(i + (this.g == 0 ? this.f : 0), obj);
    }

    @Override // defpackage.ne
    public void h(int i, int i2, int i3) {
        int i4 = this.g == 0 ? this.f : 0;
        ((ne) this.h).h(i + i4, i2 + i4, i3);
    }

    @Override // defpackage.ne
    public Object i() {
        return ((ne) this.h).i();
    }

    @Override // defpackage.ne
    public void j(int i, int i2) {
        ((ne) this.h).j(i + (this.g == 0 ? this.f : 0), i2);
    }

    @Override // defpackage.xd2
    public int k() {
        return this.g;
    }

    @Override // defpackage.vd2
    public sb l(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.h).l(j, sbVar, sbVar2, sbVar3);
    }

    @Override // defpackage.ne
    public void m(od0 od0Var, Object obj) {
        ((ne) this.h).m(od0Var, obj);
    }

    @Override // defpackage.z71
    public int n(int i) {
        int iN = ((z71) this.h).n(i);
        if (i >= 0 && i <= this.g) {
            jd2.c(iN, this.f, i);
        }
        return iN;
    }

    @Override // defpackage.xd2
    public int o() {
        return this.f;
    }

    @Override // defpackage.vd2
    public sb p(long j, sb sbVar, sb sbVar2, sb sbVar3) {
        return ((a4) this.h).p(j, sbVar, sbVar2, sbVar3);
    }

    @Override // defpackage.z71
    public int r(int i) {
        int iR = ((z71) this.h).r(i);
        if (i >= 0 && i <= this.f) {
            jd2.b(iR, this.g, i);
        }
        return iR;
    }

    @Override // defpackage.ne
    public void s() {
        if (this.g <= 0) {
            ks.a("OffsetApplier up called with no corresponding down");
        }
        this.g--;
        ((ne) this.h).s();
    }

    public ji0() {
        this.h = new ji0[256];
        this.f = 0;
        this.g = 0;
    }

    public ji0(z71 z71Var, int i, int i2) {
        this.h = z71Var;
        this.f = i;
        this.g = i2;
    }
}
