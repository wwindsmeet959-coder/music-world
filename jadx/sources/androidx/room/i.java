package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f7006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.n f7007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f7008c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f7009d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f7010e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f7011f;

    public i(Context context, p078u1.c cVar, P1.n nVar, ArrayList arrayList, int i4, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        E2.l.e("context", context);
        E2.l.e("migrationContainer", nVar);
        B.j.s(i4, "journalMode");
        this.f7006a = context;
        this.f7007b = nVar;
        this.f7008c = arrayList;
        this.f7009d = i4;
        this.f7010e = arrayList2;
        this.f7011f = arrayList3;
    }
}
