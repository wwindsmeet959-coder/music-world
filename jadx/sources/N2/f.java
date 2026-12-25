package N2;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f2629b = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2630a = true;

    public f() {
        if (p3.l.n("")) {
            return;
        }
        p3.l.n("");
    }

    public final void a(StringBuilder sb, String str) {
        p046m0.a.l(sb, str, "prefix = \"", "", "\",");
        sb.append('\n');
        sb.append(str);
        sb.append("suffix = \"");
        sb.append("");
        sb.append("\",");
        sb.append('\n');
        sb.append(str);
        sb.append("removeLeadingZeros = ");
        sb.append(false);
        sb.append(',');
        sb.append('\n');
        sb.append(str);
        sb.append("minLength = ");
        sb.append(1);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("NumberHexFormat(\n");
        a(sb, "    ");
        sb.append('\n');
        sb.append(")");
        String string = sb.toString();
        E2.l.d("toString(...)", string);
        return string;
    }
}
