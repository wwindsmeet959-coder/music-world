package androidx.datastore.preferences.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF12' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: loaded from: classes.dex */
public class z0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final v0 f6153f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w0 f6154g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final x0 f6155h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ z0[] f6156i;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final A0 f6157d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f6158e;

    /* JADX INFO: Fake field, exist only in values array */
    z0 EF10;

    /* JADX INFO: Fake field, exist only in values array */
    z0 EF11;

    /* JADX INFO: Fake field, exist only in values array */
    z0 EF12;

    static {
        z0 z0Var = new z0("DOUBLE", 0, A0.DOUBLE, 1);
        z0 z0Var2 = new z0("FLOAT", 1, A0.FLOAT, 5);
        A0 a3 = A0.LONG;
        z0 z0Var3 = new z0("INT64", 2, a3, 0);
        z0 z0Var4 = new z0("UINT64", 3, a3, 0);
        A0 a4 = A0.INT;
        z0 z0Var5 = new z0("INT32", 4, a4, 0);
        z0 z0Var6 = new z0("FIXED64", 5, a3, 1);
        z0 z0Var7 = new z0("FIXED32", 6, a4, 5);
        z0 z0Var8 = new z0("BOOL", 7, A0.BOOLEAN, 0);
        v0 v0Var = new v0("STRING", 8, A0.STRING, 2);
        f6153f = v0Var;
        A0 a5 = A0.MESSAGE;
        w0 w0Var = new w0("GROUP", 9, a5, 3);
        f6154g = w0Var;
        x0 x0Var = new x0("MESSAGE", 10, a5, 2);
        f6155h = x0Var;
        f6156i = new z0[]{z0Var, z0Var2, z0Var3, z0Var4, z0Var5, z0Var6, z0Var7, z0Var8, v0Var, w0Var, x0Var, new y0("BYTES", 11, A0.BYTE_STRING, 2), new z0("UINT32", 12, a4, 0), new z0("ENUM", 13, A0.ENUM, 0), new z0("SFIXED32", 14, a4, 5), new z0("SFIXED64", 15, a3, 1), new z0("SINT32", 16, a4, 0), new z0("SINT64", 17, a3, 0)};
    }

    public z0(String str, int i4, A0 a3, int i5) {
        super(str, i4);
        this.f6157d = a3;
        this.f6158e = i5;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) f6156i.clone();
    }
}
