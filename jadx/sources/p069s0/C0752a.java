package p069s0;

import D2.e;
import E2.j;
import G2.a;

/* JADX INFO: renamed from: s0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0752a extends j implements e {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C0752a f10645l = new C0752a(2, a.class, "min", "min(II)I", 1);

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return Integer.valueOf(Math.min(((Number) obj).intValue(), ((Number) obj2).intValue()));
    }
}
