package defpackage;

import java.util.Arrays;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class o60 implements KSerializer {
    public final Enum[] a;
    public final u22 b;

    public o60(String str, Enum[] enumArr) {
        this.a = enumArr;
        this.b = new u22(new k9((Object) this, (Object) str, (byte) 8));
    }

    @Override // kotlinx.serialization.KSerializer
    public final Object deserialize(Decoder decoder) {
        int iJ = decoder.j(getDescriptor());
        Enum[] enumArr = this.a;
        if (iJ >= 0 && iJ < enumArr.length) {
            return enumArr[iJ];
        }
        throw new wv1(iJ + " is not among valid " + getDescriptor().b() + " enum values, values size is " + enumArr.length);
    }

    @Override // kotlinx.serialization.KSerializer
    public final SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.b.getValue();
    }

    @Override // kotlinx.serialization.KSerializer
    public final void serialize(Encoder encoder, Object obj) {
        Enum r5 = (Enum) obj;
        r5.getClass();
        Enum[] enumArr = this.a;
        int iM0 = kf.m0(enumArr, r5);
        if (iM0 != -1) {
            encoder.m(getDescriptor(), iM0);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r5);
        String strB = getDescriptor().b();
        String string = Arrays.toString(enumArr);
        string.getClass();
        sb.append(" is not a valid enum ");
        sb.append(strB);
        sb.append(", must be one of ");
        sb.append(string);
        throw new wv1(sb.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().b() + '>';
    }
}
