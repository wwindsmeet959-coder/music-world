package N2;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f2631d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f2633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f2634c;

    static {
        e eVar = e.f2628a;
        f fVar = f.f2629b;
        f2631d = new g(false, eVar, fVar);
        new g(true, eVar, fVar);
    }

    public g(boolean z3, e eVar, f fVar) {
        E2.l.e("bytes", eVar);
        E2.l.e("number", fVar);
        this.f2632a = z3;
        this.f2633b = eVar;
        this.f2634c = fVar;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("HexFormat(\n    upperCase = ");
        sb.append(this.f2632a);
        sb.append(",\n    bytes = BytesHexFormat(\n");
        this.f2633b.a(sb, "        ");
        sb.append('\n');
        sb.append("    ),");
        sb.append('\n');
        sb.append("    number = NumberHexFormat(");
        sb.append('\n');
        this.f2634c.a(sb, "        ");
        sb.append('\n');
        sb.append("    )");
        sb.append('\n');
        sb.append(")");
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }
}
