package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class ap1 implements jw1 {
    public final fw a;
    public final fw b;
    public final fw c;
    public final fw d;

    public ap1(fw fwVar, fw fwVar2, fw fwVar3, fw fwVar4) {
        this.a = fwVar;
        this.b = fwVar2;
        this.c = fwVar3;
        this.d = fwVar4;
    }

    public static ap1 b(ap1 ap1Var, fw fwVar, fw fwVar2, fw fwVar3, fw fwVar4, int i) {
        if ((i & 1) != 0) {
            fwVar = ap1Var.a;
        }
        if ((i & 2) != 0) {
            fwVar2 = ap1Var.b;
        }
        if ((i & 4) != 0) {
            fwVar3 = ap1Var.c;
        }
        if ((i & 8) != 0) {
            fwVar4 = ap1Var.d;
        }
        ap1Var.getClass();
        return new ap1(fwVar, fwVar2, fwVar3, fwVar4);
    }

    @Override // defpackage.jw1
    public final za1 a(long j, mq0 mq0Var, yz yzVar) {
        float fA = this.a.a(j, yzVar);
        float fA2 = this.b.a(j, yzVar);
        float fA3 = this.c.a(j, yzVar);
        float fA4 = this.d.a(j, yzVar);
        float fB = hx1.b(j);
        float f = fA + fA4;
        if (f > fB) {
            float f2 = fB / f;
            fA *= f2;
            fA4 *= f2;
        }
        float f3 = fA2 + fA3;
        if (f3 > fB) {
            float f4 = fB / f3;
            fA2 *= f4;
            fA3 *= f4;
        }
        if (fA < 0.0f || fA2 < 0.0f || fA3 < 0.0f || fA4 < 0.0f) {
            nk0.a("Corner size in Px can't be negative(topStart = " + fA + ", topEnd = " + fA2 + ", bottomEnd = " + fA3 + ", bottomStart = " + fA4 + ")!");
        }
        if (fA + fA2 + fA3 + fA4 == 0.0f) {
            return new xa1(u71.d(0L, j));
        }
        rl1 rl1VarD = u71.d(0L, j);
        mq0 mq0Var2 = mq0.f;
        float f5 = mq0Var == mq0Var2 ? fA : fA2;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f5)) & 4294967295L);
        if (mq0Var == mq0Var2) {
            fA = fA2;
        }
        long jFloatToRawIntBits2 = (((long) Float.floatToRawIntBits(fA)) << 32) | (((long) Float.floatToRawIntBits(fA)) & 4294967295L);
        float f6 = mq0Var == mq0Var2 ? fA3 : fA4;
        long jFloatToRawIntBits3 = (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L);
        if (mq0Var != mq0Var2) {
            fA4 = fA3;
        }
        return new ya1(new yo1(rl1VarD.a, rl1VarD.b, rl1VarD.c, rl1VarD.d, jFloatToRawIntBits, jFloatToRawIntBits2, jFloatToRawIntBits3, (((long) Float.floatToRawIntBits(fA4)) << 32) | (((long) Float.floatToRawIntBits(fA4)) & 4294967295L)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap1)) {
            return false;
        }
        ap1 ap1Var = (ap1) obj;
        return sm.d(this.a, ap1Var.a) && sm.d(this.b, ap1Var.b) && sm.d(this.c, ap1Var.c) && sm.d(this.d, ap1Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "RoundedCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ')';
    }
}
