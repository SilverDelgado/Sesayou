package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class fd1 extends d02 implements Parcelable, hy1, wz1, d31 {
    public static final Parcelable.Creator<fd1> CREATOR = new v2((byte) 11);
    public ey1 g;

    public fd1(float f) {
        ux1 ux1VarH = dy1.h();
        ey1 ey1Var = new ey1(f, ux1VarH.g());
        if (!(ux1VarH instanceof ue0)) {
            ey1Var.b = new ey1(f, 1L);
        }
        this.g = ey1Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.g;
    }

    @Override // defpackage.c02
    public final e02 b(e02 e02Var, e02 e02Var2, e02 e02Var3) {
        if (((ey1) e02Var2).c == ((ey1) e02Var3).c) {
            return e02Var2;
        }
        return null;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        this.g = (ey1) e02Var;
    }

    @Override // defpackage.hy1
    public final v01 d() {
        return v01.w;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final float g() {
        return ((ey1) dy1.s(this.g, this)).c;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return Float.valueOf(g());
    }

    public final void h(float f) {
        ux1 ux1VarH;
        ey1 ey1Var = (ey1) dy1.f(this.g);
        if (ey1Var.c == f) {
            return;
        }
        ey1 ey1Var2 = this.g;
        synchronized (dy1.c) {
            ux1VarH = dy1.h();
            ((ey1) dy1.n(ey1Var2, this, ux1VarH, ey1Var)).c = f;
        }
        dy1.l(ux1VarH, this);
    }

    @Override // defpackage.d31
    public final void setValue(Object obj) {
        h(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((ey1) dy1.f(this.g)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(g());
    }
}
