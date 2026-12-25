package p031i0;

import D2.a;
import E2.m;
import android.graphics.PathMeasure;
import p009c0.C0508j;
import p064q2.y;

/* JADX INFO: renamed from: i0.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0622g extends m implements a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0622g f8491f = new C0622g(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0622g f8492g = new C0622g(0, 1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8493e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0622g(int i4, int i5) {
        super(i4);
        this.f8493e = i5;
    }

    @Override // D2.a
    public final Object a() {
        switch (this.f8493e) {
            case 0:
                return new C0508j(new PathMeasure());
            default:
                return y.f10150a;
        }
    }
}
