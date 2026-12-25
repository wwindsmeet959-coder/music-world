package V1;

import J.InterfaceC0102c0;
import androidx.media3.session.MediaController;
import com.ar.music.app.data.DownloadRecord;
import com.ar.music.app.data.Track;
import com.ar.music.app.data.UserPlaylist;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P0 implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f4111d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f4112e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f4113f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f4114g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ P0(InterfaceC0102c0 interfaceC0102c0, S2 s3, p001a0.h hVar) {
        this.f4111d = 5;
        this.f4114g = interfaceC0102c0;
        this.f4113f = s3;
        this.f4112e = hVar;
    }

    @Override // D2.a
    public final Object a() {
        p064q2.y yVar = p064q2.y.f10150a;
        Object obj = this.f4112e;
        Object obj2 = this.f4113f;
        Object obj3 = this.f4114g;
        switch (this.f4111d) {
            case 0:
                ((S2) obj2).N(((UserPlaylist) obj3).getId(), ((Track) obj).getId());
                break;
            case 1:
                if (((Track) obj) != null) {
                    DownloadRecord downloadRecord = (DownloadRecord) obj3;
                    ((S2) obj2).K(downloadRecord.getTrackId(), p016e1.f.l(downloadRecord.getTrackId()));
                }
                break;
            case 2:
                List list = B1.f3741a;
                ((InterfaceC0102c0) obj3).setValue((String) obj2);
                ((InterfaceC0102c0) obj).setValue(Boolean.FALSE);
                break;
            case 3:
                int iIntValue = ((i4) obj3).f4656b.intValue();
                S2 s3 = (S2) obj2;
                MediaController mediaController = s3.f4235u;
                if (mediaController != null) {
                    j4 j4Var = (j4) s3.f4227m.getValue();
                    if (iIntValue != j4Var.f4682I && iIntValue >= 0 && iIntValue < j4Var.f4681H.size()) {
                        mediaController.removeMediaItem(iIntValue);
                        s3.c0();
                        s3.G();
                    }
                }
                s3.Z("Removed from queue", "default");
                ((D2.a) obj).a();
                break;
            case 4:
                InterfaceC0102c0 interfaceC0102c0 = (InterfaceC0102c0) obj2;
                String strA1 = N2.o.a1(30, N2.o.b1((String) interfaceC0102c0.getValue()).toString());
                if (strA1.length() != 0) {
                    InterfaceC0102c0 interfaceC0102c1 = (InterfaceC0102c0) obj3;
                    if (((List) interfaceC0102c1.getValue()).size() < 8) {
                        List list2 = (List) interfaceC0102c1.getValue();
                        if (list2 == null || !list2.isEmpty()) {
                            Iterator it = list2.iterator();
                            while (it.hasNext()) {
                                if (N2.v.m0((String) it.next(), strA1)) {
                                }
                            }
                            interfaceC0102c1.setValue(p067r2.l.R((List) interfaceC0102c1.getValue(), strA1));
                        } else {
                            interfaceC0102c1.setValue(p067r2.l.R((List) interfaceC0102c1.getValue(), strA1));
                        }
                        interfaceC0102c0.setValue("");
                    } else {
                        ((InterfaceC0102c0) obj).setValue("You can list up to 8 favourite artists.");
                    }
                }
                break;
            default:
                InterfaceC0102c0 interfaceC0102c2 = (InterfaceC0102c0) obj3;
                V3.c((S2) obj2, (p001a0.h) obj, interfaceC0102c2, (String) interfaceC0102c2.getValue());
                break;
        }
        return yVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ P0(Track track, S2 s3, DownloadRecord downloadRecord) {
        this.f4111d = 1;
        this.f4112e = track;
        this.f4113f = s3;
        this.f4114g = downloadRecord;
    }

    public /* synthetic */ P0(Object obj, Object obj2, Object obj3, int i4) {
        this.f4111d = i4;
        this.f4113f = obj;
        this.f4114g = obj2;
        this.f4112e = obj3;
    }
}
