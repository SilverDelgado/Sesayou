package defpackage;

import es.uma.seguridad.appbase.datos.BaseDatos_Impl;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public final class xg extends uo1 {
    public final /* synthetic */ BaseDatos_Impl d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg(BaseDatos_Impl baseDatos_Impl) {
        super(1, "075b34455317ebbc5c5111fe67e04aed", "ded909108ca20cf511bf069820cf3f37");
        this.d = baseDatos_Impl;
    }

    @Override // defpackage.uo1
    public final void d(kp1 kp1Var) {
        kp1Var.getClass();
        dn0 dn0VarD = this.d.d();
        oa2 oa2Var = dn0VarD.b;
        oa2Var.getClass();
        mp1 mp1VarU = kp1Var.U("PRAGMA query_only");
        try {
            mp1VarU.K();
            boolean zB = mp1VarU.B();
            wi2.l(mp1VarU, null);
            if (!zB) {
                rc1.g(kp1Var, "PRAGMA temp_store = MEMORY");
                rc1.g(kp1Var, "PRAGMA recursive_triggers = 1");
                rc1.g(kp1Var, "DROP TABLE IF EXISTS room_table_modification_log");
                if (oa2Var.c) {
                    rc1.g(kp1Var, "CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)");
                } else {
                    rc1.g(kp1Var, w02.D("CREATE TEMP TABLE IF NOT EXISTS room_table_modification_log (table_id INTEGER PRIMARY KEY, invalidated INTEGER NOT NULL DEFAULT 0)", "TEMP", ""));
                }
                r71 r71Var = oa2Var.g;
                ReentrantLock reentrantLock = r71Var.a;
                reentrantLock.lock();
                try {
                    r71Var.d = true;
                    reentrantLock.unlock();
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            }
            synchronized (dn0VarD.g) {
            }
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                wi2.l(mp1VarU, th2);
                throw th3;
            }
        }
    }

    @Override // defpackage.uo1
    public final void f(kp1 kp1Var) {
        kp1Var.getClass();
        sv0 sv0VarQ = d91.q();
        mp1 mp1VarU = kp1Var.U("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (mp1VarU.K()) {
            try {
                sv0VarQ.add(mp1VarU.h(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    wi2.l(mp1VarU, th);
                    throw th2;
                }
            }
        }
        wi2.l(mp1VarU, null);
        ListIterator listIterator = d91.m(sv0VarQ).listIterator(0);
        while (true) {
            mg0 mg0Var = (mg0) listIterator;
            if (!mg0Var.hasNext()) {
                return;
            }
            String str = (String) mg0Var.next();
            if (w02.F(str, "room_fts_content_sync_")) {
                rc1.g(kp1Var, "DROP TRIGGER IF EXISTS ".concat(str));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0230  */
    /* JADX WARN: Code duplicated, block: B:75:0x024d  */
    /* JADX WARN: Instruction removed from duplicated block: B:73:0x0230, please report this as an issue */
    @Override // defpackage.uo1
    public final gs g(kp1 kp1Var) {
        long j;
        Map mapB;
        zv1 zv1Var;
        b32 b32Var;
        kp1Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new y22("id", "INTEGER", true, 1, null, 1));
        linkedHashMap.put("titulo", new y22("titulo", "TEXT", true, 0, null, 1));
        linkedHashMap.put("contenido", new y22("contenido", "TEXT", true, 0, null, 1));
        linkedHashMap.put("fecha", new y22("fecha", "TEXT", true, 0, null, 1));
        linkedHashMap.put("propietario", new y22("propietario", "TEXT", true, 0, null, 1));
        b32 b32Var2 = new b32(linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        mp1 mp1VarU = kp1Var.U("PRAGMA table_info(`elementos`)");
        try {
            long j2 = 0;
            if (mp1VarU.K()) {
                int iJ = u71.j(mp1VarU, "name");
                int iJ2 = u71.j(mp1VarU, "type");
                int iJ3 = u71.j(mp1VarU, "notnull");
                int iJ4 = u71.j(mp1VarU, "pk");
                int iJ5 = u71.j(mp1VarU, "dflt_value");
                iy0 iy0Var = new iy0();
                while (true) {
                    String strH = mp1VarU.h(iJ);
                    j = j2;
                    iy0Var.put(strH, new y22(strH, mp1VarU.h(iJ2), mp1VarU.getLong(iJ3) != j2, (int) mp1VarU.getLong(iJ4), mp1VarU.isNull(iJ5) ? null : mp1VarU.h(iJ5), 2));
                    if (!mp1VarU.K()) {
                        break;
                    }
                    j2 = j;
                }
                mapB = iy0Var.b();
                wi2.l(mp1VarU, null);
            } else {
                mapB = u50.f;
                wi2.l(mp1VarU, null);
                j = 0;
            }
            mp1 mp1VarU2 = kp1Var.U("PRAGMA foreign_key_list(`elementos`)");
            try {
                int iJ6 = u71.j(mp1VarU2, "id");
                int iJ7 = u71.j(mp1VarU2, "seq");
                int iJ8 = u71.j(mp1VarU2, "table");
                int iJ9 = u71.j(mp1VarU2, "on_delete");
                int iJ10 = u71.j(mp1VarU2, "on_update");
                List listQ = ib1.q(mp1VarU2);
                mp1VarU2.reset();
                zv1 zv1Var2 = new zv1();
                while (mp1VarU2.K()) {
                    if (mp1VarU2.getLong(iJ7) == j) {
                        int i = (int) mp1VarU2.getLong(iJ6);
                        ArrayList arrayList = new ArrayList();
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listQ) {
                            int i2 = iJ6;
                            int i3 = iJ7;
                            if (((db0) obj).f == i) {
                                arrayList3.add(obj);
                            }
                            iJ6 = i2;
                            iJ7 = i3;
                        }
                        int i4 = iJ6;
                        int i5 = iJ7;
                        int i6 = 0;
                        for (int size = arrayList3.size(); i6 < size; size = size) {
                            Object obj2 = arrayList3.get(i6);
                            i6++;
                            db0 db0Var = (db0) obj2;
                            arrayList.add(db0Var.h);
                            arrayList2.add(db0Var.i);
                        }
                        zv1Var2.add(new z22(mp1VarU2.h(iJ8), mp1VarU2.h(iJ9), mp1VarU2.h(iJ10), arrayList, arrayList2));
                        iJ6 = i4;
                        iJ7 = i5;
                    }
                }
                zv1 zv1VarH = dw1.h(zv1Var2);
                wi2.l(mp1VarU2, null);
                mp1 mp1VarU3 = kp1Var.U("PRAGMA index_list(`elementos`)");
                try {
                    int iJ11 = u71.j(mp1VarU3, "name");
                    int iJ12 = u71.j(mp1VarU3, "origin");
                    int iJ13 = u71.j(mp1VarU3, "unique");
                    if (iJ11 != -1 && iJ12 != -1 && iJ13 != -1) {
                        zv1 zv1Var3 = new zv1();
                        while (true) {
                            if (!mp1VarU3.K()) {
                                zv1 zv1VarH2 = dw1.h(zv1Var3);
                                wi2.l(mp1VarU3, null);
                                zv1Var = zv1VarH2;
                                break;
                            }
                            if ("c".equals(mp1VarU3.h(iJ12))) {
                                a32 a32VarR = ib1.r(kp1Var, mp1VarU3.h(iJ11), mp1VarU3.getLong(iJ13) == 1);
                                if (a32VarR == null) {
                                    wi2.l(mp1VarU3, null);
                                } else {
                                    zv1Var3.add(a32VarR);
                                }
                            }
                        }
                        b32Var = new b32(mapB, zv1VarH, zv1Var);
                        if (!b32Var2.equals(b32Var)) {
                            return new gs((String) null, true);
                        }
                        return new gs("elementos(es.uma.seguridad.appbase.datos.ElementoEntidad).\n Expected:\n" + b32Var2 + "\n Found:\n" + b32Var, false);
                    }
                    wi2.l(mp1VarU3, null);
                    zv1Var = null;
                    b32Var = new b32(mapB, zv1VarH, zv1Var);
                    if (!b32Var2.equals(b32Var)) {
                        return new gs((String) null, true);
                    }
                    return new gs("elementos(es.uma.seguridad.appbase.datos.ElementoEntidad).\n Expected:\n" + b32Var2 + "\n Found:\n" + b32Var, false);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        wi2.l(mp1VarU3, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                try {
                    throw th3;
                } catch (Throwable th4) {
                    wi2.l(mp1VarU2, th3);
                    throw th4;
                }
            }
        } catch (Throwable th5) {
            try {
                throw th5;
            } catch (Throwable th6) {
                wi2.l(mp1VarU, th5);
                throw th6;
            }
        }
    }
}
