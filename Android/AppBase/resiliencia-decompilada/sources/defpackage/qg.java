package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class qg implements Parcelable {
    public static final Parcelable.Creator<qg> CREATOR = new v2((byte) 2);
    public final int[] f;
    public final ArrayList g;
    public final int[] h;
    public final int[] i;
    public final int j;
    public final String k;
    public final int l;
    public final int m;
    public final CharSequence n;
    public final int o;
    public final CharSequence p;
    public final ArrayList q;
    public final ArrayList r;
    public final boolean s;

    public qg(pg pgVar) {
        int size = pgVar.a.size();
        this.f = new int[size * 6];
        if (!pgVar.g) {
            dk.t("Not on back stack");
            throw null;
        }
        this.g = new ArrayList(size);
        this.h = new int[size];
        this.i = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            mc0 mc0Var = (mc0) pgVar.a.get(i2);
            int i3 = i + 1;
            this.f[i] = mc0Var.a;
            ArrayList arrayList = this.g;
            ob0 ob0Var = mc0Var.b;
            arrayList.add(ob0Var != null ? ob0Var.j : null);
            int[] iArr = this.f;
            iArr[i3] = mc0Var.c ? 1 : 0;
            iArr[i + 2] = mc0Var.d;
            iArr[i + 3] = mc0Var.e;
            int i4 = i + 5;
            iArr[i + 4] = mc0Var.f;
            i += 6;
            iArr[i4] = mc0Var.g;
            this.h[i2] = mc0Var.h.ordinal();
            this.i[i2] = mc0Var.i.ordinal();
        }
        this.j = pgVar.f;
        this.k = pgVar.h;
        this.l = pgVar.s;
        this.m = pgVar.i;
        this.n = pgVar.j;
        this.o = pgVar.k;
        this.p = pgVar.l;
        this.q = pgVar.m;
        this.r = pgVar.n;
        this.s = pgVar.o;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeIntArray(this.f);
        parcel.writeStringList(this.g);
        parcel.writeIntArray(this.h);
        parcel.writeIntArray(this.i);
        parcel.writeInt(this.j);
        parcel.writeString(this.k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        TextUtils.writeToParcel(this.n, parcel, 0);
        parcel.writeInt(this.o);
        TextUtils.writeToParcel(this.p, parcel, 0);
        parcel.writeStringList(this.q);
        parcel.writeStringList(this.r);
        parcel.writeInt(this.s ? 1 : 0);
    }

    public qg(Parcel parcel) {
        this.f = parcel.createIntArray();
        this.g = parcel.createStringArrayList();
        this.h = parcel.createIntArray();
        this.i = parcel.createIntArray();
        this.j = parcel.readInt();
        this.k = parcel.readString();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
        this.n = (CharSequence) creator.createFromParcel(parcel);
        this.o = parcel.readInt();
        this.p = (CharSequence) creator.createFromParcel(parcel);
        this.q = parcel.createStringArrayList();
        this.r = parcel.createStringArrayList();
        this.s = parcel.readInt() != 0;
    }
}
