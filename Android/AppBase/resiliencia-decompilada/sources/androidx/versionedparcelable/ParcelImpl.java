package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.je2;
import defpackage.ke2;
import defpackage.v2;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new v2((byte) 10);
    public final ke2 f;

    public ParcelImpl(Parcel parcel) {
        this.f = new je2(parcel).g();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        new je2(parcel).i(this.f);
    }
}
