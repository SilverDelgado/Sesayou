package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.ie2;
import defpackage.je2;
import defpackage.ke2;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(ie2 ie2Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        ke2 ke2VarG = remoteActionCompat.a;
        boolean z = true;
        if (ie2Var.e(1)) {
            ke2VarG = ie2Var.g();
        }
        remoteActionCompat.a = (IconCompat) ke2VarG;
        CharSequence charSequence = remoteActionCompat.b;
        if (ie2Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((je2) ie2Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (ie2Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((je2) ie2Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) ie2Var.f(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (ie2Var.e(5)) {
            z2 = ((je2) ie2Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!ie2Var.e(6)) {
            z = z3;
        } else if (((je2) ie2Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, ie2 ie2Var) {
        ie2Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        ie2Var.h(1);
        ie2Var.i(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        ie2Var.h(2);
        Parcel parcel = ((je2) ie2Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        ie2Var.h(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        ie2Var.h(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        ie2Var.h(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        ie2Var.h(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
