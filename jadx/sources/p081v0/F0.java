package p081v0;

import B0.g;
import java.util.ArrayList;
import p077u0.g0;

/* JADX INFO: loaded from: classes.dex */
public final class F0 implements g0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f11741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f11742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f11743f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Float f11744g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public g f11745h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g f11746i = null;

    public F0(int i4, ArrayList arrayList) {
        this.f11741d = i4;
        this.f11742e = arrayList;
    }

    @Override // p077u0.g0
    public final boolean F() {
        return this.f11742e.contains(this);
    }
}
