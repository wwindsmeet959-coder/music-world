package androidx.datastore.preferences.protobuf;

import p053o.AbstractC0649j;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class EnumC0398q {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final EnumC0398q f6120e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final EnumC0398q f6121f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final EnumC0398q[] f6122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ EnumC0398q[] f6123h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f6124d;

    /* JADX INFO: Fake field, exist only in values array */
    EnumC0398q EF0;

    static {
        EnumC0406z enumC0406z = EnumC0406z.DOUBLE;
        EnumC0398q enumC0398q = new EnumC0398q("DOUBLE", 0, 0, 1, enumC0406z);
        EnumC0406z enumC0406z2 = EnumC0406z.FLOAT;
        EnumC0398q enumC0398q2 = new EnumC0398q("FLOAT", 1, 1, 1, enumC0406z2);
        EnumC0406z enumC0406z3 = EnumC0406z.LONG;
        EnumC0398q enumC0398q3 = new EnumC0398q("INT64", 2, 2, 1, enumC0406z3);
        EnumC0398q enumC0398q4 = new EnumC0398q("UINT64", 3, 3, 1, enumC0406z3);
        EnumC0406z enumC0406z4 = EnumC0406z.INT;
        EnumC0398q enumC0398q5 = new EnumC0398q("INT32", 4, 4, 1, enumC0406z4);
        EnumC0398q enumC0398q6 = new EnumC0398q("FIXED64", 5, 5, 1, enumC0406z3);
        EnumC0398q enumC0398q7 = new EnumC0398q("FIXED32", 6, 6, 1, enumC0406z4);
        EnumC0406z enumC0406z5 = EnumC0406z.BOOLEAN;
        EnumC0398q enumC0398q8 = new EnumC0398q("BOOL", 7, 7, 1, enumC0406z5);
        EnumC0406z enumC0406z6 = EnumC0406z.STRING;
        EnumC0398q enumC0398q9 = new EnumC0398q("STRING", 8, 8, 1, enumC0406z6);
        EnumC0406z enumC0406z7 = EnumC0406z.MESSAGE;
        EnumC0398q enumC0398q10 = new EnumC0398q("MESSAGE", 9, 9, 1, enumC0406z7);
        EnumC0406z enumC0406z8 = EnumC0406z.BYTE_STRING;
        EnumC0398q enumC0398q11 = new EnumC0398q("BYTES", 10, 10, 1, enumC0406z8);
        EnumC0398q enumC0398q12 = new EnumC0398q("UINT32", 11, 11, 1, enumC0406z4);
        EnumC0406z enumC0406z9 = EnumC0406z.ENUM;
        EnumC0398q enumC0398q13 = new EnumC0398q("ENUM", 12, 12, 1, enumC0406z9);
        EnumC0398q enumC0398q14 = new EnumC0398q("SFIXED32", 13, 13, 1, enumC0406z4);
        EnumC0398q enumC0398q15 = new EnumC0398q("SFIXED64", 14, 14, 1, enumC0406z3);
        EnumC0398q enumC0398q16 = new EnumC0398q("SINT32", 15, 15, 1, enumC0406z4);
        EnumC0398q enumC0398q17 = new EnumC0398q("SINT64", 16, 16, 1, enumC0406z3);
        EnumC0398q enumC0398q18 = new EnumC0398q("GROUP", 17, 17, 1, enumC0406z7);
        EnumC0398q enumC0398q19 = new EnumC0398q("DOUBLE_LIST", 18, 18, 2, enumC0406z);
        EnumC0398q enumC0398q20 = new EnumC0398q("FLOAT_LIST", 19, 19, 2, enumC0406z2);
        EnumC0398q enumC0398q21 = new EnumC0398q("INT64_LIST", 20, 20, 2, enumC0406z3);
        EnumC0398q enumC0398q22 = new EnumC0398q("UINT64_LIST", 21, 21, 2, enumC0406z3);
        EnumC0398q enumC0398q23 = new EnumC0398q("INT32_LIST", 22, 22, 2, enumC0406z4);
        EnumC0398q enumC0398q24 = new EnumC0398q("FIXED64_LIST", 23, 23, 2, enumC0406z3);
        EnumC0398q enumC0398q25 = new EnumC0398q("FIXED32_LIST", 24, 24, 2, enumC0406z4);
        EnumC0398q enumC0398q26 = new EnumC0398q("BOOL_LIST", 25, 25, 2, enumC0406z5);
        EnumC0398q enumC0398q27 = new EnumC0398q("STRING_LIST", 26, 26, 2, enumC0406z6);
        EnumC0398q enumC0398q28 = new EnumC0398q("MESSAGE_LIST", 27, 27, 2, enumC0406z7);
        EnumC0398q enumC0398q29 = new EnumC0398q("BYTES_LIST", 28, 28, 2, enumC0406z8);
        EnumC0398q enumC0398q30 = new EnumC0398q("UINT32_LIST", 29, 29, 2, enumC0406z4);
        EnumC0398q enumC0398q31 = new EnumC0398q("ENUM_LIST", 30, 30, 2, enumC0406z9);
        EnumC0398q enumC0398q32 = new EnumC0398q("SFIXED32_LIST", 31, 31, 2, enumC0406z4);
        EnumC0398q enumC0398q33 = new EnumC0398q("SFIXED64_LIST", 32, 32, 2, enumC0406z3);
        EnumC0398q enumC0398q34 = new EnumC0398q("SINT32_LIST", 33, 33, 2, enumC0406z4);
        EnumC0398q enumC0398q35 = new EnumC0398q("SINT64_LIST", 34, 34, 2, enumC0406z3);
        EnumC0398q enumC0398q36 = new EnumC0398q("DOUBLE_LIST_PACKED", 35, 35, 3, enumC0406z);
        f6120e = enumC0398q36;
        EnumC0398q enumC0398q37 = new EnumC0398q("FLOAT_LIST_PACKED", 36, 36, 3, enumC0406z2);
        EnumC0398q enumC0398q38 = new EnumC0398q("INT64_LIST_PACKED", 37, 37, 3, enumC0406z3);
        EnumC0398q enumC0398q39 = new EnumC0398q("UINT64_LIST_PACKED", 38, 38, 3, enumC0406z3);
        EnumC0398q enumC0398q40 = new EnumC0398q("INT32_LIST_PACKED", 39, 39, 3, enumC0406z4);
        EnumC0398q enumC0398q41 = new EnumC0398q("FIXED64_LIST_PACKED", 40, 40, 3, enumC0406z3);
        EnumC0398q enumC0398q42 = new EnumC0398q("FIXED32_LIST_PACKED", 41, 41, 3, enumC0406z4);
        EnumC0398q enumC0398q43 = new EnumC0398q("BOOL_LIST_PACKED", 42, 42, 3, enumC0406z5);
        EnumC0398q enumC0398q44 = new EnumC0398q("UINT32_LIST_PACKED", 43, 43, 3, enumC0406z4);
        EnumC0398q enumC0398q45 = new EnumC0398q("ENUM_LIST_PACKED", 44, 44, 3, enumC0406z9);
        EnumC0398q enumC0398q46 = new EnumC0398q("SFIXED32_LIST_PACKED", 45, 45, 3, enumC0406z4);
        EnumC0398q enumC0398q47 = new EnumC0398q("SFIXED64_LIST_PACKED", 46, 46, 3, enumC0406z3);
        EnumC0398q enumC0398q48 = new EnumC0398q("SINT32_LIST_PACKED", 47, 47, 3, enumC0406z4);
        EnumC0398q enumC0398q49 = new EnumC0398q("SINT64_LIST_PACKED", 48, 48, 3, enumC0406z3);
        f6121f = enumC0398q49;
        f6123h = new EnumC0398q[]{enumC0398q, enumC0398q2, enumC0398q3, enumC0398q4, enumC0398q5, enumC0398q6, enumC0398q7, enumC0398q8, enumC0398q9, enumC0398q10, enumC0398q11, enumC0398q12, enumC0398q13, enumC0398q14, enumC0398q15, enumC0398q16, enumC0398q17, enumC0398q18, enumC0398q19, enumC0398q20, enumC0398q21, enumC0398q22, enumC0398q23, enumC0398q24, enumC0398q25, enumC0398q26, enumC0398q27, enumC0398q28, enumC0398q29, enumC0398q30, enumC0398q31, enumC0398q32, enumC0398q33, enumC0398q34, enumC0398q35, enumC0398q36, enumC0398q37, enumC0398q38, enumC0398q39, enumC0398q40, enumC0398q41, enumC0398q42, enumC0398q43, enumC0398q44, enumC0398q45, enumC0398q46, enumC0398q47, enumC0398q48, enumC0398q49, new EnumC0398q("GROUP_LIST", 49, 49, 2, enumC0406z7), new EnumC0398q("MAP", 50, 50, 4, EnumC0406z.VOID)};
        EnumC0398q[] enumC0398qArrValues = values();
        f6122g = new EnumC0398q[enumC0398qArrValues.length];
        for (EnumC0398q enumC0398q50 : enumC0398qArrValues) {
            f6122g[enumC0398q50.f6124d] = enumC0398q50;
        }
    }

    public EnumC0398q(String str, int i4, int i5, int i6, EnumC0406z enumC0406z) {
        super(str, i4);
        this.f6124d = i5;
        int iB = AbstractC0649j.b(i6);
        if (iB == 1 || iB == 3) {
            enumC0406z.getClass();
        }
        if (i6 == 1) {
            enumC0406z.ordinal();
        }
    }

    public static EnumC0398q valueOf(String str) {
        return (EnumC0398q) Enum.valueOf(EnumC0398q.class, str);
    }

    public static EnumC0398q[] values() {
        return (EnumC0398q[]) f6123h.clone();
    }

    public final int a() {
        return this.f6124d;
    }
}
