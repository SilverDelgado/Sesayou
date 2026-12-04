package defpackage;

import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.Iterator;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public class z implements Iterator, cp0 {
    public final /* synthetic */ byte f;
    public int g;
    public final Object h;

    public z(SerialDescriptor serialDescriptor) {
        this.f = (byte) 3;
        this.h = serialDescriptor;
        this.g = serialDescriptor.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                return this.g < ((c0) obj).a();
            case 1:
                return this.g < ((Object[]) obj).length;
            case 2:
                return ((Iterator) obj).hasNext();
            case 3:
                return this.g > 0;
            case 4:
                return this.g > 0;
            case 5:
                return this.g < ((ez1) obj).f();
            case 6:
                return this.g < ((byte[]) obj).length;
            case 7:
                return this.g < ((int[]) obj).length;
            case EstadoUi.Error.$stable /* 8 */:
                return this.g < ((long[]) obj).length;
            default:
                return this.g < ((short[]) obj).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        byte b = this.f;
        Object obj = this.h;
        switch (b) {
            case 0:
                if (!hasNext()) {
                    h81.b();
                    return null;
                }
                int i = this.g;
                this.g = i + 1;
                return ((c0) obj).get(i);
            case 1:
                try {
                    int i2 = this.g;
                    this.g = i2 + 1;
                    return ((Object[]) obj)[i2];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.g--;
                    h81.h(e.getMessage());
                    return null;
                }
            case 2:
                int i3 = this.g;
                this.g = i3 + 1;
                if (i3 >= 0) {
                    return new ej0(i3, ((Iterator) obj).next());
                }
                d91.T();
                throw null;
            case 3:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
                int iD = serialDescriptor.d();
                int i4 = this.g;
                this.g = i4 - 1;
                return serialDescriptor.i(iD - i4);
            case 4:
                l60 l60Var = (l60) obj;
                int i5 = l60Var.c;
                int i6 = this.g;
                this.g = i6 - 1;
                return l60Var.e[i5 - i6];
            case 5:
                int i7 = this.g;
                this.g = i7 + 1;
                return ((ez1) obj).g(i7);
            case 6:
                int i8 = this.g;
                byte[] bArr = (byte[]) obj;
                if (i8 < bArr.length) {
                    this.g = i8 + 1;
                    return new ob2(bArr[i8]);
                }
                h81.h(String.valueOf(i8));
                return null;
            case 7:
                int i9 = this.g;
                int[] iArr = (int[]) obj;
                if (i9 < iArr.length) {
                    this.g = i9 + 1;
                    return new tb2(iArr[i9]);
                }
                h81.h(String.valueOf(i9));
                return null;
            case EstadoUi.Error.$stable /* 8 */:
                int i10 = this.g;
                long[] jArr = (long[]) obj;
                if (i10 < jArr.length) {
                    this.g = i10 + 1;
                    return new yb2(jArr[i10]);
                }
                h81.h(String.valueOf(i10));
                return null;
            default:
                int i11 = this.g;
                short[] sArr = (short[]) obj;
                if (i11 < sArr.length) {
                    this.g = i11 + 1;
                    return new dc2(sArr[i11]);
                }
                h81.h(String.valueOf(i11));
                return null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 7:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case EstadoUi.Error.$stable /* 8 */:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public z(Object[] objArr) {
        this.f = (byte) 1;
        objArr.getClass();
        this.h = objArr;
    }

    public z(Iterator it) {
        this.f = (byte) 2;
        it.getClass();
        this.h = it;
    }

    public /* synthetic */ z(Object obj, byte b) {
        this.f = b;
        this.h = obj;
    }

    public z(l60 l60Var) {
        this.f = (byte) 4;
        this.h = l60Var;
        this.g = l60Var.c;
    }
}
