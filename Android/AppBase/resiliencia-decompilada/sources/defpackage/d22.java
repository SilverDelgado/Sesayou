package defpackage;

import android.database.Cursor;
import android.database.sqlite.SQLiteCursorDriver;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteQuery;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class d22 extends e22 {
    public int[] i;
    public long[] j;
    public double[] k;
    public String[] l;
    public byte[][] m;
    public Cursor n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(qc0 qc0Var, String str) {
        super(qc0Var, str);
        qc0Var.getClass();
        str.getClass();
        this.i = new int[0];
        this.j = new long[0];
        this.k = new double[0];
        this.l = new String[0];
        this.m = new byte[0][];
    }

    public static void p(Cursor cursor, int i) {
        if (i < 0 || i >= cursor.getColumnCount()) {
            rc1.o("column index out of range", 25);
            throw null;
        }
    }

    @Override // defpackage.mp1
    public final boolean K() {
        b();
        k();
        Cursor cursor = this.n;
        if (cursor != null) {
            return cursor.moveToNext();
        }
        dk.t("Required value was null.");
        return false;
    }

    @Override // defpackage.e22, defpackage.mp1
    public final void c() {
        b();
        this.i = new int[0];
        this.j = new long[0];
        this.k = new double[0];
        this.l = new String[0];
        this.m = new byte[0][];
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (!this.h) {
            c();
            reset();
        }
        this.h = true;
    }

    public final void d(int i, int i2) {
        int i3 = i2 + 1;
        int[] iArr = this.i;
        if (iArr.length < i3) {
            this.i = Arrays.copyOf(iArr, i3);
        }
        if (i == 1) {
            long[] jArr = this.j;
            if (jArr.length < i3) {
                this.j = Arrays.copyOf(jArr, i3);
                return;
            }
            return;
        }
        if (i == 2) {
            double[] dArr = this.k;
            if (dArr.length < i3) {
                this.k = Arrays.copyOf(dArr, i3);
                return;
            }
            return;
        }
        if (i == 3) {
            String[] strArr = this.l;
            if (strArr.length < i3) {
                this.l = (String[]) Arrays.copyOf(strArr, i3);
                return;
            }
            return;
        }
        if (i != 4) {
            return;
        }
        byte[][] bArr = this.m;
        if (bArr.length < i3) {
            this.m = (byte[][]) Arrays.copyOf(bArr, i3);
        }
    }

    @Override // defpackage.mp1
    public final void g(String str, int i) {
        str.getClass();
        b();
        d(3, i);
        this.i[i] = 3;
        this.l[i] = str;
    }

    @Override // defpackage.mp1
    public final int getColumnCount() {
        b();
        k();
        Cursor cursor = this.n;
        if (cursor != null) {
            return cursor.getColumnCount();
        }
        return 0;
    }

    @Override // defpackage.mp1
    public final String getColumnName(int i) {
        b();
        k();
        Cursor cursor = this.n;
        if (cursor == null) {
            dk.t("Required value was null.");
            return null;
        }
        p(cursor, i);
        String columnName = cursor.getColumnName(i);
        columnName.getClass();
        return columnName;
    }

    @Override // defpackage.mp1
    public final long getLong(int i) {
        b();
        Cursor cursor = this.n;
        if (cursor != null) {
            p(cursor, i);
            return cursor.getLong(i);
        }
        rc1.o("no row", 21);
        throw null;
    }

    @Override // defpackage.mp1
    public final String h(int i) {
        b();
        Cursor cursor = this.n;
        if (cursor == null) {
            rc1.o("no row", 21);
            throw null;
        }
        p(cursor, i);
        String string = cursor.getString(i);
        string.getClass();
        return string;
    }

    @Override // defpackage.mp1
    public final void i(long j) {
        b();
        d(1, 1);
        this.i[1] = 1;
        this.j[1] = j;
    }

    @Override // defpackage.mp1
    public final boolean isNull(int i) {
        b();
        Cursor cursor = this.n;
        if (cursor != null) {
            p(cursor, i);
            return cursor.isNull(i);
        }
        rc1.o("no row", 21);
        throw null;
    }

    public final void k() {
        if (this.n == null) {
            gh1 gh1Var = new gh1(this, (byte) 13);
            qc0 qc0Var = this.f;
            qc0Var.getClass();
            final y7 y7Var = new y7(gh1Var, (byte) 1);
            Cursor cursorRawQueryWithFactory = qc0Var.f.rawQueryWithFactory(new SQLiteDatabase.CursorFactory() { // from class: pc0
                @Override // android.database.sqlite.SQLiteDatabase.CursorFactory
                public final Cursor newCursor(SQLiteDatabase sQLiteDatabase, SQLiteCursorDriver sQLiteCursorDriver, String str, SQLiteQuery sQLiteQuery) {
                    return (Cursor) y7Var.o(sQLiteDatabase, sQLiteCursorDriver, str, sQLiteQuery);
                }
            }, ((d22) gh1Var.g).g, qc0.g, null);
            cursorRawQueryWithFactory.getClass();
            this.n = cursorRawQueryWithFactory;
        }
    }

    @Override // defpackage.e22, defpackage.mp1
    public final void reset() {
        b();
        Cursor cursor = this.n;
        if (cursor != null) {
            cursor.close();
        }
        this.n = null;
    }
}
