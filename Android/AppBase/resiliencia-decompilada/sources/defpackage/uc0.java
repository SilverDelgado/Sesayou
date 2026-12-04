package defpackage;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.util.Pair;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class uc0 extends SQLiteOpenHelper {
    public static final /* synthetic */ int l = 0;
    public final Context f;
    public final p1 g;
    public final m3 h;
    public boolean i;
    public final kj1 j;
    public boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc0(Context context, String str, final p1 p1Var, final m3 m3Var) {
        String string;
        super(context, str, null, m3Var.b, new DatabaseErrorHandler() { // from class: rc0
            @Override // android.database.DatabaseErrorHandler
            public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
                int i = uc0.l;
                sQLiteDatabase.getClass();
                p1 p1Var2 = p1Var;
                qc0 qc0Var = (qc0) p1Var2.g;
                if (qc0Var == null || !qc0Var.f.equals(sQLiteDatabase)) {
                    qc0Var = new qc0(sQLiteDatabase);
                    p1Var2.g = qc0Var;
                }
                SQLiteDatabase sQLiteDatabase2 = qc0Var.f;
                m3Var.getClass();
                Log.e("SupportSQLite", "Corruption reported by sqlite on database: " + qc0Var + ".path");
                if (!sQLiteDatabase2.isOpen()) {
                    String path = sQLiteDatabase2.getPath();
                    if (path != null) {
                        m3.e(path);
                        return;
                    }
                    return;
                }
                List<Pair<String, String>> attachedDbs = null;
                try {
                    try {
                        attachedDbs = sQLiteDatabase2.getAttachedDbs();
                    } finally {
                        if (attachedDbs != null) {
                            Iterator<T> it = attachedDbs.iterator();
                            while (it.hasNext()) {
                                Object obj = ((Pair) it.next()).second;
                                obj.getClass();
                                m3.e((String) obj);
                            }
                        } else {
                            String path2 = sQLiteDatabase2.getPath();
                            if (path2 != null) {
                                m3.e(path2);
                            }
                        }
                    }
                } catch (SQLiteException unused) {
                }
                try {
                    qc0Var.close();
                } catch (IOException unused2) {
                }
                if (attachedDbs != null) {
                    return;
                }
            }
        });
        m3Var.getClass();
        this.f = context;
        this.g = p1Var;
        this.h = m3Var;
        if (str == null) {
            string = UUID.randomUUID().toString();
            string.getClass();
        } else {
            string = str;
        }
        this.j = new kj1(string, context.getCacheDir(), false);
    }

    public final qc0 b(boolean z) {
        kj1 kj1Var = this.j;
        try {
            kj1Var.a((this.k || getDatabaseName() == null) ? false : true);
            this.i = false;
            SQLiteDatabase sQLiteDatabaseK = k(z);
            if (!this.i) {
                return d(sQLiteDatabaseK);
            }
            close();
            return b(z);
        } finally {
            kj1Var.b();
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper, java.lang.AutoCloseable
    public final void close() {
        kj1 kj1Var = this.j;
        try {
            kj1Var.a(kj1Var.a);
            super.close();
            this.g.g = null;
            this.k = false;
        } finally {
            kj1Var.b();
        }
    }

    public final qc0 d(SQLiteDatabase sQLiteDatabase) {
        p1 p1Var = this.g;
        qc0 qc0Var = (qc0) p1Var.g;
        if (qc0Var != null && qc0Var.f.equals(sQLiteDatabase)) {
            return qc0Var;
        }
        qc0 qc0Var2 = new qc0(sQLiteDatabase);
        p1Var.g = qc0Var2;
        return qc0Var2;
    }

    public final SQLiteDatabase k(boolean z) throws Throwable {
        SQLiteDatabase readableDatabase;
        File parentFile;
        String databaseName = getDatabaseName();
        boolean z2 = this.k;
        if (databaseName != null && !z2 && (parentFile = this.f.getDatabasePath(databaseName).getParentFile()) != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                Log.w("SupportSQLite", "Invalid database parent file, not a directory: " + parentFile);
            }
        }
        try {
            if (z) {
                SQLiteDatabase writableDatabase = getWritableDatabase();
                writableDatabase.getClass();
                return writableDatabase;
            }
            SQLiteDatabase readableDatabase2 = getReadableDatabase();
            readableDatabase2.getClass();
            return readableDatabase2;
        } catch (Throwable unused) {
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused2) {
            }
            try {
                if (z) {
                    readableDatabase = getWritableDatabase();
                    readableDatabase.getClass();
                } else {
                    readableDatabase = getReadableDatabase();
                    readableDatabase.getClass();
                }
                return readableDatabase;
            } catch (Throwable th) {
                th = th;
                if (th instanceof sc0) {
                    sc0 sc0Var = (sc0) th;
                    int iOrdinal = sc0Var.f.ordinal();
                    th = sc0Var.g;
                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                        throw th;
                    }
                    if (iOrdinal != 4) {
                        dk.n();
                        return null;
                    }
                    if (!(th instanceof SQLiteException)) {
                        throw th;
                    }
                }
                throw th;
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onConfigure(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        boolean z = this.i;
        m3 m3Var = this.h;
        if (!z && m3Var.b != sQLiteDatabase.getVersion()) {
            sQLiteDatabase.setMaxSqlCacheSize(1);
        }
        try {
            d(sQLiteDatabase);
            m3Var.getClass();
        } catch (Throwable th) {
            throw new sc0(tc0.f, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        try {
            ((zy0) this.h.c).p(new y12(d(sQLiteDatabase)));
        } catch (Throwable th) {
            throw new sc0(tc0.g, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.i = true;
        try {
            this.h.g(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new sc0(tc0.i, th);
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.getClass();
        if (!this.i) {
            try {
                m3 m3Var = this.h;
                qc0 qc0VarD = d(sQLiteDatabase);
                zy0 zy0Var = (zy0) m3Var.c;
                zy0Var.r(new y12(qc0VarD));
                zy0Var.h = qc0VarD;
            } catch (Throwable th) {
                throw new sc0(tc0.j, th);
            }
        }
        this.k = true;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        sQLiteDatabase.getClass();
        this.i = true;
        try {
            this.h.g(d(sQLiteDatabase), i, i2);
        } catch (Throwable th) {
            throw new sc0(tc0.h, th);
        }
    }
}
