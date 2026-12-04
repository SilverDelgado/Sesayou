package defpackage;

import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class wx {
    public Parcel a;

    public long a() {
        int i = vo.h;
        long j = this.a.readLong();
        long j2 = 63 & j;
        return j2 < 16 ? j : (j & (-64)) | (j2 + 1);
    }

    public long b() {
        long j;
        Parcel parcel = this.a;
        byte b = parcel.readByte();
        if (b == 1) {
            j = 4294967296L;
        } else {
            j = b == 2 ? 8589934592L : 0L;
        }
        return o72.a(j, 0L) ? n72.c : za1.G(parcel.readFloat(), j);
    }

    public void c(byte b) {
        this.a.writeByte(b);
    }

    public void d(float f) {
        this.a.writeFloat(f);
    }

    public void e(long j) {
        long jB = n72.b(j);
        byte b = 0;
        if (!o72.a(jB, 0L)) {
            if (o72.a(jB, 4294967296L)) {
                b = 1;
            } else if (o72.a(jB, 8589934592L)) {
                b = 2;
            }
        }
        c(b);
        if (o72.a(n72.b(j), 0L)) {
            return;
        }
        d(n72.c(j));
    }
}
