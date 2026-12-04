package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class mh0 extends o32 {
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mh0(String str, Object obj, Object obj2, byte b) {
        super(str, true);
        this.e = b;
        this.f = obj;
        this.g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.o32
    public final long a() {
        int i;
        long jA;
        ai0[] ai0VarArr;
        switch (this.e) {
            case 0:
                th0 th0Var = (th0) this.f;
                th0Var.f.a(th0Var, (ew1) ((yl1) this.g).f);
                return -1L;
            case 1:
                try {
                    ((th0) this.f).f.b((ai0) this.g);
                    break;
                } catch (IOException e) {
                    uf1 uf1Var = uf1.a;
                    uf1 uf1Var2 = uf1.a;
                    String str = "Http2Connection.Listener failure for " + ((th0) this.f).h;
                    uf1Var2.getClass();
                    uf1.i(str, 4, e);
                    try {
                        ((ai0) this.g).c(2, e);
                        break;
                    } catch (IOException unused) {
                    }
                }
                return -1L;
            default:
                oh0 oh0Var = (oh0) this.f;
                ew1 ew1Var = (ew1) this.g;
                yl1 yl1Var = new yl1();
                th0 th0Var2 = oh0Var.g;
                synchronized (th0Var2.B) {
                    synchronized (th0Var2) {
                        try {
                            ew1 ew1Var2 = th0Var2.v;
                            ew1 ew1Var3 = new ew1();
                            ew1Var2.getClass();
                            Object[] objArr = 0;
                            for (int i2 = 0; i2 < 10; i2++) {
                                if (((1 << i2) & ew1Var2.a) != 0) {
                                    ew1Var3.b(i2, ew1Var2.b[i2]);
                                }
                            }
                            for (int i3 = 0; i3 < 10; i3++) {
                                if (((1 << i3) & ew1Var.a) != 0) {
                                    ew1Var3.b(i3, ew1Var.b[i3]);
                                }
                            }
                            yl1Var.f = ew1Var3;
                            jA = ((long) ew1Var3.a()) - ((long) ew1Var2.a());
                            ai0VarArr = (jA == 0 || th0Var2.g.isEmpty()) ? null : (ai0[]) th0Var2.g.values().toArray(new ai0[0]);
                            ew1 ew1Var4 = (ew1) yl1Var.f;
                            ew1Var4.getClass();
                            th0Var2.v = ew1Var4;
                            th0Var2.o.c(new mh0(th0Var2.h + " onSettings", th0Var2, yl1Var, objArr == true ? 1 : 0), 0L);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    try {
                        th0Var2.B.b((ew1) yl1Var.f);
                    } catch (IOException e2) {
                        th0Var2.b(2, 2, e2);
                    }
                    break;
                }
                if (ai0VarArr != null) {
                    for (ai0 ai0Var : ai0VarArr) {
                        synchronized (ai0Var) {
                            ai0Var.f += jA;
                            if (jA > 0) {
                                ai0Var.notifyAll();
                            }
                            break;
                        }
                    }
                }
                return -1L;
        }
    }
}
