package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class lx0 implements yz {
    public boolean f;
    public long g = 9223372034707292159L;
    public long h = 0;
    public final /* synthetic */ ox0 i;

    public lx0(ox0 ox0Var) {
        this.i = ox0Var;
    }

    public final void a(sg0 sg0Var, float f) {
        ox0 ox0Var = this.i;
        oc ocVar = ox0Var.r;
        if (ocVar == null) {
            ocVar = new oc();
            ox0Var.r = ocVar;
        }
        int iM0 = kf.m0((sg0[]) ocVar.c, sg0Var);
        if (iM0 >= 0) {
            float[] fArr = (float[]) ocVar.d;
            if (fArr[iM0] != f) {
                fArr[iM0] = f;
                ((byte[]) ocVar.e)[iM0] = 1;
                return;
            } else {
                byte[] bArr = (byte[]) ocVar.e;
                if (bArr[iM0] == 2) {
                    bArr[iM0] = 0;
                    return;
                }
                return;
            }
        }
        int i = ocVar.b;
        sg0[] sg0VarArr = (sg0[]) ocVar.c;
        if (i == sg0VarArr.length) {
            int i2 = i * 2;
            ocVar.c = (sg0[]) Arrays.copyOf(sg0VarArr, i2);
            ocVar.d = Arrays.copyOf((float[]) ocVar.d, i2);
            ocVar.e = Arrays.copyOf((byte[]) ocVar.e, i2);
        }
        ((sg0[]) ocVar.c)[i] = sg0Var;
        ((byte[]) ocVar.e)[i] = 3;
        ((float[]) ocVar.d)[i] = f;
        ocVar.b++;
    }

    @Override // defpackage.yz
    public final float b() {
        return this.i.b();
    }

    @Override // defpackage.yz
    public final float l() {
        return this.i.l();
    }
}
