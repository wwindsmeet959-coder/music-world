package V1;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 V1.T2[], still in use, count: 1, list:
  (r0v1 V1.T2[]) from 0x0038: CONSTRUCTOR (r0v1 V1.T2[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: x2.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public final class T2 {
    HOME(0),
    SEARCH(1),
    LIBRARY(2),
    PROFILE(3);


    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ p089x2.a f4276j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4277d;

    static {
        f4276j = new p089x2.a(t2Arr);
    }

    public T2(int i4) {
        super(str, i4);
        this.f4277d = str;
    }

    public static T2 valueOf(String str) {
        return (T2) Enum.valueOf(T2.class, str);
    }

    public static T2[] values() {
        return (T2[]) f4275i.clone();
    }
}
