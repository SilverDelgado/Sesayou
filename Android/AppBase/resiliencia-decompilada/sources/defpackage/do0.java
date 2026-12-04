package defpackage;

import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class do0 extends tx {
    public final oc r;
    public final sw0 s;

    public do0(oc ocVar, mo0 mo0Var) {
        this.r = ocVar;
        this.s = mo0Var.b;
    }

    @Override // defpackage.ls
    public final sw0 c() {
        return this.s;
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final long d() {
        oc ocVar = this.r;
        String strK = ocVar.k();
        try {
            strK.getClass();
            yb2 yb2VarR = rc1.r(strK);
            if (yb2VarR != null) {
                return yb2VarR.f;
            }
            w02.B(strK);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'ULong' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ls
    public final int k(SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final int u() {
        oc ocVar = this.r;
        String strK = ocVar.k();
        try {
            strK.getClass();
            tb2 tb2VarQ = rc1.q(strK);
            if (tb2VarQ != null) {
                return tb2VarQ.f;
            }
            w02.B(strK);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'UInt' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final byte y() {
        ob2 ob2Var;
        oc ocVar = this.r;
        String strK = ocVar.k();
        try {
            strK.getClass();
            tb2 tb2VarQ = rc1.q(strK);
            if (tb2VarQ != null) {
                int i = tb2VarQ.f;
                ob2Var = Integer.compareUnsigned(i, 255) > 0 ? null : new ob2((byte) i);
            }
            if (ob2Var != null) {
                return ob2Var.f;
            }
            w02.B(strK);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'UByte' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.tx, kotlinx.serialization.encoding.Decoder
    public final short z() {
        dc2 dc2Var;
        oc ocVar = this.r;
        String strK = ocVar.k();
        try {
            strK.getClass();
            tb2 tb2VarQ = rc1.q(strK);
            if (tb2VarQ != null) {
                int i = tb2VarQ.f;
                dc2Var = Integer.compareUnsigned(i, 65535) > 0 ? null : new dc2((short) i);
            }
            if (dc2Var != null) {
                return dc2Var.f;
            }
            w02.B(strK);
            throw null;
        } catch (IllegalArgumentException unused) {
            oc.m(ocVar, hz1.l("Failed to parse type 'UShort' for input '", strK, '\''), 0, null, 6);
            throw null;
        }
    }
}
