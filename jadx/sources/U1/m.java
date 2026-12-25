package U1;

import J.Y0;
import androidx.media3.extractor.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Y0 f3587a = new Y0(new F1.e(2));

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    public static final n a(String str, a aVar) {
        String str2;
        o oVar;
        String strJ;
        E2.l.e("mode", str);
        E2.l.e("signals", aVar);
        switch (str) {
            case "balanced":
                str2 = "balanced";
                break;
            case "battery":
            case "low":
                str2 = "battery";
                break;
            case "high":
                str2 = "high";
                break;
            default:
                str2 = TtmlNode.TEXT_EMPHASIS_AUTO;
                break;
        }
        int i4 = aVar.f3543d;
        boolean z3 = i4 >= 3;
        boolean z4 = i4 >= 2;
        boolean zEquals = str2.equals("battery");
        o oVar2 = o.BATTERY;
        o oVar3 = o.HIGH;
        float f4 = aVar.f3541b;
        boolean z5 = aVar.f3544e;
        if (zEquals || z5 || z3) {
            oVar = oVar2;
        } else {
            oVar = (!z4 && (str2.equals("high") || !(str2.equals("balanced") || f4 < 90.0f || aVar.f3545f))) ? oVar3 : o.BALANCED;
        }
        int iMin = Math.min(120, (int) f4);
        if (oVar == oVar2) {
            iMin = Math.min(60, iMin);
        } else if (iMin < 60) {
            iMin = 60;
        }
        int i5 = iMin;
        if (z5) {
            strJ = "Battery Saver is on — reduced glass effects, no high-refresh request";
        } else if (z3) {
            l.Companion.getClass();
            strJ = B.j.k("Device is thermally throttled (", i.a(i4), ") — visual effects reduced; playback unaffected");
        } else if (z4) {
            strJ = "Device is warm (Moderate thermal) — glass effects simplified; playback unaffected";
        } else if (str2.equals("battery")) {
            strJ = "Battery saver profile — flat glass panels, 60 Hz request";
        } else if (str2.equals("high")) {
            strJ = B.j.j("High performance profile — full glass and ", " Hz request", i5);
        } else if (str2.equals("balanced")) {
            strJ = B.j.j("Balanced profile — full glass styling at ", " Hz request", i5);
        } else {
            strJ = oVar == oVar3 ? B.j.j("Auto — ", " Hz display detected; full glass effects", i5) : B.j.j("Auto — ", " Hz display; balanced glass effects", i5);
        }
        return new n(str2, oVar, i5, aVar, strJ);
    }
}
