package V1;

import J.InterfaceC0102c0;
import com.ar.music.app.data.ProfileTheme;
import com.ar.music.app.playback.LaunchSound;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Y0 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4388d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4389e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4390f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ Y0(D2.a aVar, S2 s3) {
        this.f4388d = 4;
        this.f4390f = aVar;
        this.f4389e = s3;
    }

    @Override // D2.a
    public final Object a() {
        String[] strArrNames;
        switch (this.f4388d) {
            case 0:
                ((S2) this.f4389e).I((String) p067r2.l.H(((R0) this.f4390f).f4154b), null);
                return p064q2.y.f10150a;
            case 1:
                boolean[] zArr = (boolean[]) this.f4389e;
                if (!zArr[0]) {
                    zArr[0] = true;
                    LaunchSound.INSTANCE.stop();
                    ((D2.a) this.f4390f).a();
                }
                return p064q2.y.f10150a;
            case 2:
                ((S2) this.f4389e).V((C1) this.f4390f);
                return p064q2.y.f10150a;
            case 3:
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) this.f4390f;
                if (E2.l.a((String) interfaceC0102c0.getValue(), "playlists")) {
                    interfaceC0102c0.setValue("root");
                } else {
                    ((D2.a) this.f4389e).a();
                }
                return p064q2.y.f10150a;
            case 4:
                ((D2.a) this.f4390f).a();
                ((S2) this.f4389e).W(true);
                return p064q2.y.f10150a;
            case 5:
                ((S2) this.f4389e).X(!((j4) this.f4390f).f4711p);
                return p064q2.y.f10150a;
            case 6:
                ((InterfaceC0102c0) this.f4389e).setValue(Float.valueOf(0.0f));
                ((InterfaceC0102c0) this.f4390f).setValue(Float.valueOf(0.0f));
                return p064q2.y.f10150a;
            case 7:
                ((InterfaceC0102c0) this.f4390f).setValue(((ProfileTheme) this.f4389e).getKey());
                return p064q2.y.f10150a;
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                e3.c cVar = (e3.c) this.f4390f;
                boolean z3 = cVar.f7710a.f7747m;
                SerialDescriptor serialDescriptor = (SerialDescriptor) this.f4389e;
                boolean z4 = z3 && E2.l.a(serialDescriptor.c(), b3.g.f7110k);
                f3.l.k(cVar, serialDescriptor);
                int iE = serialDescriptor.e();
                for (int i4 = 0; i4 < iE; i4++) {
                    List listJ = serialDescriptor.j(i4);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listJ) {
                        if (obj instanceof e3.o) {
                            arrayList.add(obj);
                        }
                    }
                    String lowerCase = null;
                    e3.o oVar = (e3.o) (arrayList.size() == 1 ? arrayList.get(0) : null);
                    if (oVar != null && (strArrNames = oVar.names()) != null) {
                        for (String lowerCase2 : strArrNames) {
                            if (z4) {
                                lowerCase2 = lowerCase2.toLowerCase(Locale.ROOT);
                                E2.l.d("toLowerCase(...)", lowerCase2);
                            }
                            f3.l.c(linkedHashMap, serialDescriptor, lowerCase2, i4);
                        }
                    }
                    if (z4) {
                        lowerCase = serialDescriptor.f(i4).toLowerCase(Locale.ROOT);
                        E2.l.d("toLowerCase(...)", lowerCase);
                    }
                    if (lowerCase != null) {
                        f3.l.c(linkedHashMap, serialDescriptor, lowerCase, i4);
                    }
                }
                return linkedHashMap.isEmpty() ? p067r2.u.f10571d : linkedHashMap;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ Y0(Object obj, Object obj2, int i4) {
        this.f4388d = i4;
        this.f4389e = obj;
        this.f4390f = obj2;
    }
}
