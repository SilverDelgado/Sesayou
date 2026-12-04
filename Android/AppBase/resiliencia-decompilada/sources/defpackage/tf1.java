package defpackage;

/* JADX INFO: compiled from: r8-map-id-9bb62775f9f3b967650ddba71d71933721a4cdf0169519c88decd7a0a342e225 */
/* JADX INFO: loaded from: classes.dex */
public abstract class tf1 {
    public static final q7 a;
    public static final sw0 b;
    public static final wg c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            a = null;
            b = new sw0((byte) 17);
            c = new wg((byte) 1);
        } else if (property.equals("Dalvik")) {
            a = new q7((byte) 0);
            b = new am1((byte) 0);
            c = new sk((byte) 1);
        } else {
            a = null;
            b = new am1((byte) 1);
            c = new sk((byte) 1);
        }
    }
}
