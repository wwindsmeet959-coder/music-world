package p019f0;

import D2.c;
import E2.m;
import p009c0.C0518u;
import p015e0.d;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class a extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f7782f = new a(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final a f7783g = new a(1, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f7784e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i4, int i5) {
        super(i4);
        this.f7784e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f7784e) {
            case 0:
                break;
            default:
                d.N((d) obj, C0518u.f7298g, 0L, 0L, 126);
                break;
        }
        return y.f10150a;
    }
}
