package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class l60 extends wg1 {
    public final uv1 l;
    public final u22 m;

    public l60(final String str, final int i) {
        super(str, null, i);
        this.l = uv1.b;
        this.m = new u22(new zc0() { // from class: k60
            @Override // defpackage.zc0
            public final Object a() {
                int i2 = i;
                SerialDescriptor[] serialDescriptorArr = new SerialDescriptor[i2];
                for (int i3 = 0; i3 < i2; i3++) {
                    serialDescriptorArr[i3] = rc1.e(str + '.' + this.e[i3], y02.e, new SerialDescriptor[0]);
                }
                return serialDescriptorArr;
            }
        });
    }

    @Override // defpackage.wg1, kotlinx.serialization.descriptors.SerialDescriptor
    public final t61 c() {
        return this.l;
    }

    @Override // defpackage.wg1
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof SerialDescriptor)) {
            return false;
        }
        SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
        return serialDescriptor.c() == uv1.b && this.a.equals(serialDescriptor.b()) && sm.d(d91.n(this), d91.n(serialDescriptor));
    }

    @Override // defpackage.wg1
    public final int hashCode() {
        int iHashCode = this.a.hashCode();
        z zVar = new z(this);
        int iHashCode2 = 1;
        while (zVar.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) zVar.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // defpackage.wg1, kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor i(int i) {
        return ((SerialDescriptor[]) this.m.getValue())[i];
    }

    @Override // defpackage.wg1
    public final String toString() {
        return oo.l0(new fj0(this, (byte) 1), ", ", this.a.concat("("), ")", null, 56);
    }
}
