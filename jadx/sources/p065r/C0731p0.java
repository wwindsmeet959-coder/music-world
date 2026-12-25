package p065r;

import B.f;
import D2.c;
import E2.m;
import J.C0146z;
import J.InterfaceC0102c0;
import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.List;
import p064q2.y;

/* JADX INFO: renamed from: r.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0731p0 extends m implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f10470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f10471f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0731p0(InterfaceC0102c0 interfaceC0102c0, int i4) {
        super(1);
        this.f10470e = i4;
        this.f10471f = interfaceC0102c0;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        y yVar = y.f10150a;
        InterfaceC0102c0 interfaceC0102c0 = this.f10471f;
        switch (this.f10470e) {
            case 0:
                return (Float) ((c) interfaceC0102c0.getValue()).invoke(Float.valueOf(((Number) obj).floatValue()));
            case 1:
                Configuration configuration = new Configuration((Configuration) obj);
                C0146z c0146z = AndroidCompositionLocals_androidKt.f5870a;
                interfaceC0102c0.setValue(configuration);
                return yVar;
            case 2:
                f fVar = (f) obj;
                interfaceC0102c0.setValue(fVar.f206c ? fVar.f205b : fVar.f204a);
                return yVar;
            case 3:
                List list = (List) obj;
                if (interfaceC0102c0 != null) {
                    interfaceC0102c0.setValue(list);
                }
                return yVar;
            default:
                ((c) interfaceC0102c0.getValue()).invoke(new p005b0.c(((p005b0.c) obj).f7060a));
                return yVar;
        }
    }
}
