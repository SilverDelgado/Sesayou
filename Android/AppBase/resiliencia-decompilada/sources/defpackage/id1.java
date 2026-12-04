package defpackage;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class id1 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ byte a;

    public /* synthetic */ id1(byte b) {
        this.a = b;
    }

    public static jd1 a(Parcel parcel, ClassLoader classLoader) {
        v01 v01Var;
        if (classLoader == null) {
            classLoader = id1.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i = parcel.readInt();
        if (i == 0) {
            v01Var = v01.i;
        } else if (i == 1) {
            v01Var = v01.w;
        } else {
            if (i != 2) {
                dk.t(hz1.j(i, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            v01Var = v01.o;
        }
        return new jd1(value, v01Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return f.g;
                }
                dk.t("superState must be null");
                return null;
            default:
                return new q82(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new jd1[i];
            case 1:
                return new f[i];
            default:
                return new q82[i];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return f.g;
                }
                dk.t("superState must be null");
                return null;
            default:
                return new q82(parcel, null);
        }
    }
}
