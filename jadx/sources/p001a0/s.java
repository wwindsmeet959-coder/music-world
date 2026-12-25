package p001a0;

import B1.c;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final s f5590d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final s f5591e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final s f5592f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ s[] f5593g;

    static {
        s sVar = new s("Active", 0);
        f5590d = sVar;
        s sVar2 = new s("ActiveParent", 1);
        f5591e = sVar2;
        s sVar3 = new s("Captured", 2);
        s sVar4 = new s("Inactive", 3);
        f5592f = sVar4;
        f5593g = new s[]{sVar, sVar2, sVar3, sVar4};
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f5593g.clone();
    }

    public final boolean a() {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return true;
            }
            if (iOrdinal != 3) {
                throw new c();
            }
        }
        return false;
    }
}
