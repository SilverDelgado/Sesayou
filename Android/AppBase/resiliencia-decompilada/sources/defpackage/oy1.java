package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class oy1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public static py1 a(Parcel parcel, ClassLoader classLoader) {
        if (classLoader == null) {
            classLoader = oy1.class.getClassLoader();
        }
        int i = parcel.readInt();
        if (i == 0) {
            return new py1();
        }
        if1 if1VarE = tx1.g.e();
        for (int i2 = 0; i2 < i; i2++) {
            if1VarE.add(parcel.readValue(classLoader));
        }
        return new py1(if1VarE.c());
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            default:
                return new et1(parcel, null);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new py1[i];
            default:
                return new et1[i];
        }
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            default:
                return new et1(parcel, classLoader);
        }
    }
}
