package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class c22 extends e22 {
    public final /* synthetic */ byte i = 1;
    public final Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c22(qc0 qc0Var, String str) {
        super(qc0Var, str);
        qc0Var.getClass();
        str.getClass();
        str.getClass();
        SQLiteStatement sQLiteStatementCompileStatement = qc0Var.f.compileStatement(str);
        sQLiteStatementCompileStatement.getClass();
        this.j = new xc0(sQLiteStatementCompileStatement);
    }

    @Override // defpackage.mp1
    public boolean B() {
        switch (this.i) {
            case 0:
                return ((d22) this.j).B();
            default:
                return super.B();
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005f  */
    @Override // defpackage.mp1
    public final boolean K() throws IllegalAccessException, InvocationTargetException {
        byte b = this.i;
        qc0 qc0Var = this.f;
        Object obj = this.j;
        switch (b) {
            case 0:
                d22 d22Var = (d22) obj;
                boolean zK = d22Var.K();
                if (d22Var.h(0).equalsIgnoreCase("wal")) {
                    qc0Var.f.enableWriteAheadLogging();
                } else {
                    qc0Var.f.disableWriteAheadLogging();
                }
                return zK;
            case 1:
                b();
                ((xc0) obj).g.execute();
                return false;
            default:
                int iOrdinal = ((b22) obj).ordinal();
                if (iOrdinal == 0) {
                    qc0Var.f.setTransactionSuccessful();
                    qc0Var.d();
                } else if (iOrdinal == 1) {
                    qc0Var.d();
                } else if (iOrdinal == 2) {
                    qc0Var.b();
                } else if (iOrdinal == 3) {
                    qc0Var.f.beginTransactionNonExclusive();
                } else if (iOrdinal == 4) {
                    SQLiteDatabase sQLiteDatabase = qc0Var.f;
                    Lazy lazy = qc0.i;
                    if (((Method) lazy.getValue()) != null) {
                        Lazy lazy2 = qc0.h;
                        if (((Method) lazy2.getValue()) != null) {
                            Method method = (Method) lazy.getValue();
                            method.getClass();
                            Method method2 = (Method) lazy2.getValue();
                            method2.getClass();
                            Object objInvoke = method2.invoke(sQLiteDatabase, null);
                            if (objInvoke != null) {
                                method.invoke(objInvoke, 0, null, 0, null);
                            } else {
                                dk.t("Required value was null.");
                            }
                        } else {
                            qc0Var.b();
                        }
                    } else {
                        qc0Var.b();
                    }
                } else {
                    dk.n();
                }
                return false;
        }
    }

    @Override // defpackage.e22, defpackage.mp1
    public void c() {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                ((d22) obj).c();
                break;
            case 1:
                b();
                ((xc0) obj).c();
                break;
            default:
                super.c();
                break;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws IOException {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                ((d22) obj).close();
                break;
            case 1:
                ((xc0) obj).close();
                this.h = true;
                break;
            default:
                this.h = true;
                break;
        }
    }

    @Override // defpackage.mp1
    public final void g(String str, int i) {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                str.getClass();
                ((d22) obj).g(str, i);
                return;
            case 1:
                str.getClass();
                b();
                ((xc0) obj).I(str, i);
                return;
            default:
                str.getClass();
                b();
                rc1.o("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.mp1
    public final int getColumnCount() {
        switch (this.i) {
            case 0:
                return ((d22) this.j).getColumnCount();
            case 1:
                b();
                return 0;
            default:
                b();
                return 0;
        }
    }

    @Override // defpackage.mp1
    public final String getColumnName(int i) {
        switch (this.i) {
            case 0:
                return ((d22) this.j).getColumnName(i);
            case 1:
                b();
                rc1.o("no row", 21);
                throw null;
            default:
                b();
                rc1.o("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.mp1
    public final long getLong(int i) {
        switch (this.i) {
            case 0:
                return ((d22) this.j).getLong(i);
            case 1:
                b();
                rc1.o("no row", 21);
                throw null;
            default:
                b();
                rc1.o("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.mp1
    public final String h(int i) {
        switch (this.i) {
            case 0:
                return ((d22) this.j).h(i);
            case 1:
                b();
                rc1.o("no row", 21);
                throw null;
            default:
                b();
                rc1.o("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.mp1
    public final void i(long j) {
        byte b = this.i;
        Object obj = this.j;
        switch (b) {
            case 0:
                ((d22) obj).i(j);
                return;
            case 1:
                b();
                ((xc0) obj).A(1, j);
                return;
            default:
                b();
                rc1.o("column index out of range", 25);
                throw null;
        }
    }

    @Override // defpackage.mp1
    public final boolean isNull(int i) {
        switch (this.i) {
            case 0:
                return ((d22) this.j).isNull(i);
            case 1:
                b();
                rc1.o("no row", 21);
                throw null;
            default:
                b();
                rc1.o("no row", 21);
                throw null;
        }
    }

    @Override // defpackage.e22, defpackage.mp1
    public void reset() {
        switch (this.i) {
            case 0:
                ((d22) this.j).reset();
                break;
            default:
                super.reset();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c22(qc0 qc0Var, String str, b22 b22Var) {
        super(qc0Var, str);
        qc0Var.getClass();
        str.getClass();
        this.j = b22Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c22(qc0 qc0Var, String str, d22 d22Var) {
        super(qc0Var, str);
        qc0Var.getClass();
        str.getClass();
        this.j = d22Var;
    }
}
