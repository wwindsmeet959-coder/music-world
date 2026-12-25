package p081v0;

import D2.c;
import E2.m;
import p001a0.b;
import p001a0.d;
import p001a0.t;

/* JADX INFO: renamed from: v0.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0888o extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f11966f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0888o(b bVar, int i4) {
        super(1);
        this.f11965e = i4;
        this.f11966f = bVar;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f11965e) {
            case 0:
                Boolean boolC = d.C((t) obj, this.f11966f.f5554a);
                return Boolean.valueOf(boolC != null ? boolC.booleanValue() : true);
            default:
                Boolean boolC2 = d.C((t) obj, this.f11966f.f5554a);
                return Boolean.valueOf(boolC2 != null ? boolC2.booleanValue() : true);
        }
    }
}
