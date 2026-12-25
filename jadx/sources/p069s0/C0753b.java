package p069s0;

import D2.e;
import E2.j;
import G2.a;

/* JADX INFO: renamed from: s0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0753b extends j implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0753b f10646l = new C0753b(2, a.class, "max", "max(II)I", 1);

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.max(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
