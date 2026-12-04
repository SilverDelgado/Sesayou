package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class hd1 extends d02 implements Parcelable, hy1, wz1, d31 {
    public static final Parcelable.Creator<hd1> CREATOR = new v2((byte) 13);
    public gy1 g;

    public hd1(long j) {
        ux1 ux1VarH = dy1.h();
        gy1 gy1Var = new gy1(ux1VarH.g(), j);
        if (!(ux1VarH instanceof ue0)) {
            gy1Var.b = new gy1(1L, j);
        }
        this.g = gy1Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.g;
    }

    @Override // defpackage.c02
    public final e02 b(e02 e02Var, e02 e02Var2, e02 e02Var3) {
        if (((gy1) e02Var2).c == ((gy1) e02Var3).c) {
            return e02Var2;
        }
        return null;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        this.g = (gy1) e02Var;
    }

    @Override // defpackage.hy1
    public final v01 d() {
        return v01.w;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final long g() {
        return ((gy1) dy1.s(this.g, this)).c;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return Long.valueOf(g());
    }

    public final void h(long j) {
        ux1 ux1VarH;
        gy1 gy1Var = (gy1) dy1.f(this.g);
        if (gy1Var.c != j) {
            gy1 gy1Var2 = this.g;
            synchronized (dy1.c) {
                ux1VarH = dy1.h();
                ((gy1) dy1.n(gy1Var2, this, ux1VarH, gy1Var)).c = j;
            }
            dy1.l(ux1VarH, this);
        }
    }

    @Override // defpackage.d31
    public final void setValue(Object obj) {
        h(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((gy1) dy1.f(this.g)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(g());
    }
}
