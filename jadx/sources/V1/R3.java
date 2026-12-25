package V1;

import J.C0103d;
import J.C0127p;
import com.ar.music.app.data.MoodDef;
import java.util.List;
import p031i0.C0621f;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class R3 implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4171d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p064q2.e f4172e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f4173f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4174g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f4175h;

    public /* synthetic */ R3(Object obj, Object obj2, p064q2.e eVar, int i4, int i5) {
        this.f4171d = i5;
        this.f4174g = obj;
        this.f4175h = obj2;
        this.f4172e = eVar;
        this.f4173f = i4;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        C0127p c0127p = (C0127p) obj;
        Integer num = (Integer) obj2;
        switch (this.f4171d) {
            case 0:
                num.getClass();
                int iZ = C0103d.Z(this.f4173f | 1);
                V3.a((MoodDef) this.f4174g, (V.q) this.f4175h, (D2.a) this.f4172e, c0127p, iZ);
                break;
            case 1:
                num.intValue();
                V3.e((C0621f) this.f4174g, (String) this.f4175h, (D2.a) this.f4172e, c0127p, C0103d.Z(this.f4173f | 1));
                break;
            case 2:
                num.getClass();
                g4.e((String) this.f4174g, (String) this.f4175h, (R.a) this.f4172e, c0127p, C0103d.Z(this.f4173f | 1));
                break;
            default:
                num.intValue();
                g4.d((List) this.f4174g, (String) this.f4175h, (D2.c) this.f4172e, c0127p, C0103d.Z(this.f4173f | 1));
                break;
        }
        return p064q2.y.f10150a;
    }
}
