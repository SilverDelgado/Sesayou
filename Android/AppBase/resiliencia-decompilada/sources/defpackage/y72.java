package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y72 {
    public static final /* synthetic */ long b = lf.a.objectFieldOffset(y72.class.getDeclaredField("_size$volatile"));
    private volatile /* synthetic */ int _size$volatile;
    public s60[] a;

    public final void a(s60 s60Var) {
        s60Var.d((t60) this);
        s60[] s60VarArr = this.a;
        if (s60VarArr == null) {
            s60VarArr = new s60[4];
            this.a = s60VarArr;
        } else if (b() >= s60VarArr.length) {
            s60VarArr = (s60[]) Arrays.copyOf(s60VarArr, b() * 2);
            this.a = s60VarArr;
        }
        int iB = b();
        lf.a.putIntVolatile(this, b, iB + 1);
        s60VarArr[iB] = s60Var;
        s60Var.g = iB;
        d(iB);
    }

    public final int b() {
        return lf.a.getIntVolatile(this, b);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0047  */
    /* JADX WARN: Code duplicated, block: B:14:0x0054  */
    /* JADX WARN: Code duplicated, block: B:17:0x0065  */
    /* JADX WARN: Code duplicated, block: B:21:0x0077 A[LOOP:0: B:9:0x003c->B:21:0x0077, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007c A[EDGE_INSN: B:24:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007c A[EDGE_INSN: B:25:0x007c->B:22:0x007c BREAK  A[LOOP:0: B:9:0x003c->B:21:0x0077], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final s60 c(int i) {
        int i2;
        int i3;
        Object[] objArr;
        int i4;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        lf.a.putIntVolatile(this, b, b() - 1);
        if (i < b()) {
            e(i, b());
            int i5 = (i - 1) / 2;
            if (i > 0) {
                s60 s60Var = objArr2[i];
                s60Var.getClass();
                Object obj2 = objArr2[i5];
                obj2.getClass();
                if (s60Var.compareTo(obj2) < 0) {
                    e(i, i5);
                    d(i5);
                } else {
                    while (true) {
                        i2 = i * 2;
                        i3 = i2 + 1;
                        if (i3 >= b()) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i4 = i2 + 2;
                        if (i4 < b()) {
                            comparable3 = objArr[i4];
                            comparable3.getClass();
                            obj = objArr[i3];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i4 = i3;
                            }
                        } else {
                            i4 = i3;
                        }
                        comparable = objArr[i];
                        comparable.getClass();
                        comparable2 = objArr[i4];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        e(i, i4);
                        i = i4;
                    }
                }
            } else {
                while (true) {
                    i2 = i * 2;
                    i3 = i2 + 1;
                    if (i3 >= b()) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i4 = i2 + 2;
                    if (i4 < b()) {
                        comparable3 = objArr[i4];
                        comparable3.getClass();
                        obj = objArr[i3];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i4 = i3;
                        }
                    } else {
                        i4 = i3;
                    }
                    comparable = objArr[i];
                    comparable.getClass();
                    comparable2 = objArr[i4];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    e(i, i4);
                    i = i4;
                }
            }
        }
        s60 s60Var2 = objArr2[b()];
        s60Var2.getClass();
        s60Var2.d(null);
        s60Var2.g = -1;
        objArr2[b()] = null;
        return s60Var2;
    }

    public final void d(int i) {
        while (i > 0) {
            s60[] s60VarArr = this.a;
            s60VarArr.getClass();
            int i2 = (i - 1) / 2;
            s60 s60Var = s60VarArr[i2];
            s60Var.getClass();
            s60 s60Var2 = s60VarArr[i];
            s60Var2.getClass();
            if (s60Var.compareTo(s60Var2) <= 0) {
                return;
            }
            e(i, i2);
            i = i2;
        }
    }

    public final void e(int i, int i2) {
        s60[] s60VarArr = this.a;
        s60VarArr.getClass();
        s60 s60Var = s60VarArr[i2];
        s60Var.getClass();
        s60 s60Var2 = s60VarArr[i];
        s60Var2.getClass();
        s60VarArr[i] = s60Var;
        s60VarArr[i2] = s60Var2;
        s60Var.g = i;
        s60Var2.g = i2;
    }
}
