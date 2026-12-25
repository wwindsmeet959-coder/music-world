package p065r;

import D2.c;
import E2.m;
import J.C0103d;
import J.InterfaceC0124n0;
import J.Y0;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p054o0.q;
import p054o0.s;
import p064q2.y;

/* JADX INFO: renamed from: r.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0708e extends m implements c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C0708e f10378f = new C0708e(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C0708e f10379g = new C0708e(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C0708e f10380h = new C0708e(1, 2);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10381e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0708e(int i4, int i5) {
        super(i4);
        this.f10381e = i5;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        switch (this.f10381e) {
            case 0:
                InterfaceC0124n0 interfaceC0124n0 = (InterfaceC0124n0) obj;
                Y0 y3 = AndroidCompositionLocals_androidKt.f5871b;
                interfaceC0124n0.getClass();
                if (((Context) C0103d.P(interfaceC0124n0, y3)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return AbstractC0712g.f10392b;
                }
                InterfaceC0706d.f10372a.getClass();
                return C0704c.f10367c;
            case 1:
                long j4 = ((p005b0.c) obj).f7060a;
                return y.f10150a;
            default:
                return Boolean.valueOf(!q.e(((s) obj).f9496i, 2));
        }
    }
}
