package f3;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v1 f3.w[], still in use, count: 1, list:
  (r0v1 f3.w[]) from 0x0038: CONSTRUCTOR (r0v1 f3.w[]) A[MD:(java.lang.Enum[]):void (m), WRAPPED] call: x2.a.<init>(java.lang.Enum[]):void type: CONSTRUCTOR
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
public final class w {
    OBJ('{', '}'),
    LIST('[', ']'),
    MAP('{', '}'),
    POLY_OBJ('[', ']');


    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ p089x2.a f7964k;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char f7965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char f7966e;

    static {
        f7964k = new p089x2.a(wVarArr);
    }

    public w(char c4, char c5) {
        super(str, i);
        this.f7965d = c4;
        this.f7966e = c5;
    }

    public static w valueOf(String str) {
        return (w) Enum.valueOf(w.class, str);
    }

    public static w[] values() {
        return (w[]) f7963j.clone();
    }
}
