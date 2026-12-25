package V1;

import J.InterfaceC0102c0;
import com.ar.music.app.data.ProfileKt;
import java.util.List;

/* JADX INFO: renamed from: V1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0262l implements D2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0102c0 f4746e;

    public /* synthetic */ C0262l(InterfaceC0102c0 interfaceC0102c0, int i4) {
        this.f4745d = i4;
        this.f4746e = interfaceC0102c0;
    }

    @Override // D2.c
    public final Object invoke(Object obj) {
        p064q2.y yVar = p064q2.y.f10150a;
        InterfaceC0102c0 interfaceC0102c0 = this.f4746e;
        switch (this.f4745d) {
            case 0:
                String str = (String) obj;
                E2.l.e("it", str);
                String strA1 = N2.o.a1(60, str);
                List list = AbstractC0287q.f4856a;
                interfaceC0102c0.setValue(strA1);
                break;
            case 1:
                interfaceC0102c0.setValue(Integer.valueOf((int) (((P0.j) obj).f2770a >> 32)));
                break;
            case 2:
                String str2 = (String) obj;
                E2.l.e("it", str2);
                interfaceC0102c0.setValue(N2.o.a1(50, str2));
                break;
            case 3:
                String str3 = (String) obj;
                E2.l.e("it", str3);
                interfaceC0102c0.setValue(N2.o.a1(42, str3));
                break;
            case 4:
                String str4 = (String) obj;
                E2.l.e("it", str4);
                interfaceC0102c0.setValue(N2.o.a1(40, str4));
                break;
            case 5:
                String str5 = (String) obj;
                E2.l.e("it", str5);
                interfaceC0102c0.setValue(N2.o.a1(24, str5));
                break;
            case 6:
                String str6 = (String) obj;
                E2.l.e("it", str6);
                interfaceC0102c0.setValue(N2.o.a1(ProfileKt.PROFILE_BIO_MAX, str6));
                break;
            case 7:
                String str7 = (String) obj;
                E2.l.e("it", str7);
                interfaceC0102c0.setValue(N2.o.a1(40, str7));
                break;
            case 8:
                String str8 = (String) obj;
                E2.l.e("it", str8);
                interfaceC0102c0.setValue(N2.o.a1(30, str8));
                break;
            case 9:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                interfaceC0102c0.setValue(bool);
                break;
            case 10:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                interfaceC0102c0.setValue(bool2);
                break;
            case 11:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                interfaceC0102c0.setValue(bool3);
                break;
            default:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                interfaceC0102c0.setValue(bool4);
                break;
        }
        return yVar;
    }
}
