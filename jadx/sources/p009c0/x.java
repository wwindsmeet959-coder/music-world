package p009c0;

import E2.l;
import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;
import p012d0.c;
import p012d0.d;
import p012d0.i;
import p012d0.p;
import p012d0.q;
import p012d0.r;
import p012d0.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class x {
    public static final ColorSpace a(c cVar) {
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (l.a(cVar, d.f7420c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (l.a(cVar, d.f7432o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (l.a(cVar, d.f7433p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (l.a(cVar, d.f7430m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (l.a(cVar, d.f7425h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (l.a(cVar, d.f7424g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (l.a(cVar, d.f7435r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (l.a(cVar, d.f7434q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (l.a(cVar, d.f7426i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (l.a(cVar, d.f7427j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (l.a(cVar, d.f7422e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (l.a(cVar, d.f7423f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (l.a(cVar, d.f7421d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (l.a(cVar, d.f7428k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (l.a(cVar, d.f7431n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (l.a(cVar, d.f7429l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cVar instanceof q)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        q qVar = (q) cVar;
        float[] fArrA = qVar.f7466d.a();
        r rVar = qVar.f7469g;
        if (rVar != null) {
            transferParameters = new ColorSpace.Rgb.TransferParameters(rVar.f7481b, rVar.f7482c, rVar.f7483d, rVar.f7484e, rVar.f7485f, rVar.f7486g, rVar.f7480a);
        } else {
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(cVar.f7415a, qVar.f7470h, fArrA, transferParameters);
        } else {
            String str = cVar.f7415a;
            final p pVar = qVar.f7474l;
            final int i4 = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator() { // from class: c0.v
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d4) {
                    switch (i4) {
                        case 0:
                            return ((Number) ((p) pVar).invoke(Double.valueOf(d4))).doubleValue();
                        default:
                            return ((Number) ((p) pVar).invoke(Double.valueOf(d4))).doubleValue();
                    }
                }
            };
            final p pVar2 = qVar.f7477o;
            final int i5 = 1;
            q qVar2 = (q) cVar;
            rgb = new ColorSpace.Rgb(str, qVar.f7470h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator() { // from class: c0.v
                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d4) {
                    switch (i5) {
                        case 0:
                            return ((Number) ((p) pVar2).invoke(Double.valueOf(d4))).doubleValue();
                        default:
                            return ((Number) ((p) pVar2).invoke(Double.valueOf(d4))).doubleValue();
                    }
                }
            }, qVar2.f7467e, qVar2.f7468f);
        }
        return rgb;
    }

    public static final c b(final ColorSpace colorSpace) {
        s sVar;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return d.f7420c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return d.f7432o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return d.f7433p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return d.f7430m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return d.f7425h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return d.f7424g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return d.f7435r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return d.f7434q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return d.f7426i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return d.f7427j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return d.f7422e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return d.f7423f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return d.f7421d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return d.f7428k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return d.f7431n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return d.f7429l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return d.f7420c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f4 = rgb.getWhitePoint()[0];
            float f5 = rgb.getWhitePoint()[1];
            float f6 = f4 + f5 + rgb.getWhitePoint()[2];
            sVar = new s(f4 / f6, f5 / f6);
        } else {
            sVar = new s(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        s sVar2 = sVar;
        r rVar = transferParameters != null ? new r(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i4 = 0;
        i iVar = new i() { // from class: c0.w
            @Override // p012d0.i
            public final double b(double d4) {
                switch (i4) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d4);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d4);
                }
            }
        };
        final int i5 = 1;
        return new q(name, primaries, sVar2, transform, iVar, new i() { // from class: c0.w
            @Override // p012d0.i
            public final double b(double d4) {
                switch (i5) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d4);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d4);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), rVar, rgb.getId());
    }
}
