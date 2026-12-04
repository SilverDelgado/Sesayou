package defpackage;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import es.uma.seguridad.appbase.modelo.EstadoUi;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class hz1 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14};

    public static /* synthetic */ byte a(int i) {
        switch (i) {
            case 1:
                return (byte) 0;
            case 2:
                return (byte) 1;
            case 3:
                return (byte) 2;
            case 4:
                return (byte) 3;
            case 5:
                return (byte) 4;
            case 6:
                return (byte) 5;
            case 7:
                return (byte) 6;
            case EstadoUi.Error.$stable /* 8 */:
                return (byte) 7;
            case 9:
                return (byte) 8;
            case 10:
                return (byte) 9;
            case 11:
                return (byte) 10;
            case 12:
                return (byte) 11;
            case 13:
                return (byte) 12;
            case 14:
                return (byte) 13;
            default:
                throw null;
        }
    }

    public static int b(float f, int i, int i2) {
        return (Float.hashCode(f) + i) * i2;
    }

    public static int c(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }

    public static int d(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int e(int i, int i2, k72 k72Var) {
        return (k72Var.hashCode() + i) * i2;
    }

    public static int f(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int g(int i, int i2, boolean z) {
        return (Boolean.hashCode(z) + i) * i2;
    }

    public static aq h(String str) {
        kk0.c(str);
        return new aq();
    }

    public static String i(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String j(int i, String str, String str2) {
        return str + i + str2;
    }

    public static String k(String str, int i) {
        return str + i;
    }

    public static String l(String str, String str2, char c) {
        return str + str2 + c;
    }

    public static String m(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String n(StringBuilder sb, float f, char c) {
        sb.append(f);
        sb.append(c);
        return sb.toString();
    }

    public static String o(StringBuilder sb, int i, char c) {
        sb.append(i);
        sb.append(c);
        return sb.toString();
    }

    public static String p(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    public static StringBuilder q(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static void r(int i, int i2, int i3, int i4, int i5) {
        to1.e(i);
        to1.e(i2);
        to1.e(i3);
        to1.e(i4);
        to1.e(i5);
    }

    public static void s(int i, he0 he0Var, int i2, ua uaVar) {
        he0Var.g0(Integer.valueOf(i));
        he0Var.b(uaVar, Integer.valueOf(i2));
    }

    public static void t(long j, StringBuilder sb, String str) {
        sb.append((Object) vo.h(j));
        sb.append(str);
    }

    public static void u(ke keVar, long j) {
        keVar.h().i();
        keVar.D(j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void v(mp1 mp1Var) throws Exception {
        boolean zIsTerminated;
        if (mp1Var instanceof AutoCloseable) {
            mp1Var.close();
            return;
        }
        if (!(mp1Var instanceof ExecutorService)) {
            if (mp1Var instanceof TypedArray) {
                ((TypedArray) mp1Var).recycle();
                return;
            } else if (mp1Var instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) mp1Var).release();
                return;
            } else {
                if (!(mp1Var instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) mp1Var).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) mp1Var;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void w(AutoCloseable autoCloseable) throws Exception {
        boolean zIsTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (zIsTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!zIsTerminated) {
            try {
                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public static /* synthetic */ void x(Object obj) {
        if (obj == null) {
            return;
        }
        h81.m();
    }

    public static /* synthetic */ int[] y(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }
}
