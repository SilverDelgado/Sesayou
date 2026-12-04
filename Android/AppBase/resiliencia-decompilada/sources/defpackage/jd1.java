package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class jd1 extends d02 implements Parcelable, hy1 {
    public static final Parcelable.Creator<jd1> CREATOR = new id1(0);
    public final v01 g;
    public iy1 h;

    public jd1(Object obj, v01 v01Var) {
        this.g = v01Var;
        ux1 ux1VarH = dy1.h();
        iy1 iy1Var = new iy1(ux1VarH.g(), obj);
        if (!(ux1VarH instanceof ue0)) {
            iy1Var.b = new iy1(1L, obj);
        }
        this.h = iy1Var;
    }

    @Override // defpackage.c02
    public final e02 a() {
        return this.h;
    }

    @Override // defpackage.c02
    public final e02 b(e02 e02Var, e02 e02Var2, e02 e02Var3) {
        if (this.g.r(((iy1) e02Var2).c, ((iy1) e02Var3).c)) {
            return e02Var2;
        }
        return null;
    }

    @Override // defpackage.c02
    public final void c(e02 e02Var) {
        this.h = (iy1) e02Var;
    }

    @Override // defpackage.hy1
    public final v01 d() {
        return this.g;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // defpackage.wz1
    public final Object getValue() {
        return ((iy1) dy1.s(this.h, this)).c;
    }

    @Override // defpackage.d31
    public final void setValue(Object obj) {
        ux1 ux1VarH;
        iy1 iy1Var = (iy1) dy1.f(this.h);
        if (this.g.r(iy1Var.c, obj)) {
            return;
        }
        iy1 iy1Var2 = this.h;
        synchronized (dy1.c) {
            ux1VarH = dy1.h();
            ((iy1) dy1.n(iy1Var2, this, ux1VarH, iy1Var)).c = obj;
        }
        dy1.l(ux1VarH, this);
    }

    public final String toString() {
        return "MutableState(value=" + ((iy1) dy1.f(this.h)).c + ")@" + hashCode();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        v01 v01Var = v01.i;
        v01 v01Var2 = this.g;
        if (v01Var2.equals(v01Var)) {
            i2 = 0;
        } else if (v01Var2.equals(v01.w)) {
            i2 = 1;
        } else {
            if (!v01Var2.equals(v01.o)) {
                dk.t("Only known types of MutableState's SnapshotMutationPolicy are supported");
                return;
            }
            i2 = 2;
        }
        parcel.writeInt(i2);
    }
}
