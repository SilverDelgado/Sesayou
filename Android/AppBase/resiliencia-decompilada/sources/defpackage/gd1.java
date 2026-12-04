package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class gd1 extends d02 implements Parcelable, hy1, wz1, d31 {
    public static final Parcelable.Creator<gd1> CREATOR = new v2((byte) 12);
    public fy1 g;

    public gd1(int i) {
        ux1 ux1VarH = dy1.h();
        fy1 fy1Var = new fy1(i, ux1VarH.g());
        if (!(ux1VarH instanceof ue0)) {
            fy1Var.b = new fy1(i, 1L);
        }
        this.g = fy1Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.g;
    }

    @Override // defpackage.c02
    public final e02 b(e02 e02Var, e02 e02Var2, e02 e02Var3) {
        if (((fy1) e02Var2).c == ((fy1) e02Var3).c) {
            return e02Var2;
        }
        return null;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        this.g = (fy1) e02Var;
    }

    @Override // defpackage.hy1
    public final v01 d() {
        return v01.w;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int g() {
        return ((fy1) dy1.s(this.g, this)).c;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return Integer.valueOf(g());
    }

    public final void h(int i) {
        ux1 ux1VarH;
        fy1 fy1Var = (fy1) dy1.f(this.g);
        if (fy1Var.c != i) {
            fy1 fy1Var2 = this.g;
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                ((fy1) dy1.n(fy1Var2, this, ux1VarH, fy1Var)).c = i;
            }
            dy1.l(ux1VarH, this);
        }
    }

    @Override // defpackage.d31
    public final void setValue(Object obj) {
        h(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((fy1) dy1.f(this.g)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(g());
    }
}
