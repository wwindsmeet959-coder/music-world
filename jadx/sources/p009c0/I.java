package p009c0;

import B1.c;
import E2.l;
import android.graphics.Path;
import android.graphics.RectF;
import p005b0.a;
import p005b0.d;
import p005b0.e;
import p053o.AbstractC0649j;

/* JADX INFO: loaded from: classes.dex */
public interface I {
    static void a(I i4, d dVar) {
        Path.Direction direction;
        C0507i c0507i = (C0507i) i4;
        float f4 = dVar.f7062a;
        if (!Float.isNaN(f4)) {
            float f5 = dVar.f7063b;
            if (!Float.isNaN(f5)) {
                float f6 = dVar.f7064c;
                if (!Float.isNaN(f6)) {
                    float f7 = dVar.f7065d;
                    if (!Float.isNaN(f7)) {
                        if (c0507i.f7274b == null) {
                            c0507i.f7274b = new RectF();
                        }
                        RectF rectF = c0507i.f7274b;
                        l.b(rectF);
                        rectF.set(f4, f5, f6, f7);
                        RectF rectF2 = c0507i.f7274b;
                        l.b(rectF2);
                        int iB = AbstractC0649j.b(1);
                        if (iB == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (iB != 1) {
                                throw new c();
                            }
                            direction = Path.Direction.CW;
                        }
                        c0507i.f7273a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void b(I i4, e eVar) {
        Path.Direction direction;
        C0507i c0507i = (C0507i) i4;
        if (c0507i.f7274b == null) {
            c0507i.f7274b = new RectF();
        }
        RectF rectF = c0507i.f7274b;
        l.b(rectF);
        float f4 = eVar.f7069d;
        rectF.set(eVar.f7066a, eVar.f7067b, eVar.f7068c, f4);
        if (c0507i.f7275c == null) {
            c0507i.f7275c = new float[8];
        }
        float[] fArr = c0507i.f7275c;
        l.b(fArr);
        long j4 = eVar.f7070e;
        fArr[0] = a.b(j4);
        fArr[1] = a.c(j4);
        long j5 = eVar.f7071f;
        fArr[2] = a.b(j5);
        fArr[3] = a.c(j5);
        long j6 = eVar.f7072g;
        fArr[4] = a.b(j6);
        fArr[5] = a.c(j6);
        long j7 = eVar.f7073h;
        fArr[6] = a.b(j7);
        fArr[7] = a.c(j7);
        RectF rectF2 = c0507i.f7274b;
        l.b(rectF2);
        float[] fArr2 = c0507i.f7275c;
        l.b(fArr2);
        int iB = AbstractC0649j.b(1);
        if (iB == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (iB != 1) {
                throw new c();
            }
            direction = Path.Direction.CW;
        }
        c0507i.f7273a.addRoundRect(rectF2, fArr2, direction);
    }
}
