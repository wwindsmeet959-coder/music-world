package G1;

import J.C0108f0;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Log;
import d3.L;
import d3.M;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;
import u3.C0833g;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements D2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1347d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f1348e;

    public /* synthetic */ j(int i4, Object obj) {
        this.f1347d = i4;
        this.f1348e = obj;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e4  */
    @Override // D2.a
    public final Object a() throws Exception {
        H1.h hVar;
        boolean z3;
        int i4;
        int i5;
        int iMin;
        double dMax;
        Bitmap bitmapCreateBitmap;
        int iE;
        int iE2;
        int i6;
        int i7 = 1;
        Object obj = this.f1348e;
        switch (this.f1347d) {
            case 0:
                return (P1.i) ((r) obj).f1377u.getValue();
            case 1:
                BitmapFactory.Options options = new BitmapFactory.Options();
                H1.e eVar = (H1.e) obj;
                H1.n nVar = eVar.f1460a;
                H1.b bVar = new H1.b(nVar.i());
                u3.D d4 = p013d1.r.d(bVar);
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeStream(new C0833g(p013d1.r.d(new u3.A(d4)), i7), null, options);
                Exception exc = bVar.f1452e;
                if (exc != null) {
                    throw exc;
                }
                options.inJustDecodeBounds = false;
                Paint paint = H1.k.f1478a;
                String str = options.outMimeType;
                Set set = H1.l.f1479a;
                int iOrdinal = eVar.f1463d.ordinal();
                if (iOrdinal == 0) {
                    hVar = H1.h.f1471c;
                } else {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                            throw new B1.c();
                        }
                    } else if (str == null || !H1.l.f1479a.contains(str)) {
                        hVar = H1.h.f1471c;
                    }
                    p055o1.g gVar = new p055o1.g(new H1.i(new C0833g(p013d1.r.d(new u3.A(d4)), i7)));
                    p055o1.c cVarC = gVar.c("Orientation");
                    if (cVarC == null) {
                        iE = 1;
                    } else {
                        try {
                            iE = cVarC.e(gVar.f9576f);
                        } catch (NumberFormatException unused) {
                            iE = 1;
                        }
                    }
                    boolean z4 = iE == 2 || iE == 7 || iE == 4 || iE == 5;
                    p055o1.c cVarC2 = gVar.c("Orientation");
                    if (cVarC2 == null) {
                        iE2 = 1;
                    } else {
                        try {
                            iE2 = cVarC2.e(gVar.f9576f);
                        } catch (NumberFormatException unused2) {
                            iE2 = 1;
                        }
                    }
                    switch (iE2) {
                        case 3:
                        case 4:
                            i6 = 180;
                            break;
                        case 5:
                        case 8:
                            i6 = 270;
                            break;
                        case 6:
                        case 7:
                            i6 = 90;
                            break;
                        default:
                            i6 = 0;
                            break;
                    }
                    hVar = new H1.h(z4, i6);
                }
                Exception exc2 = bVar.f1452e;
                if (exc2 != null) {
                    throw exc2;
                }
                options.inMutable = false;
                P1.m mVar = eVar.f1461b;
                ColorSpace colorSpace = mVar.f2861c;
                if (colorSpace != null) {
                    options.inPreferredColorSpace = colorSpace;
                }
                options.inPremultiplied = mVar.f2866h;
                int i8 = hVar.f1473b;
                Bitmap.Config config = mVar.f2860b;
                boolean z5 = hVar.f1472a;
                if ((z5 || i8 > 0) && (config == null || config == Bitmap.Config.HARDWARE)) {
                    config = Bitmap.Config.ARGB_8888;
                }
                if (mVar.f2865g && config == Bitmap.Config.ARGB_8888 && E2.l.a(options.outMimeType, MimeTypes.IMAGE_JPEG)) {
                    config = Bitmap.Config.RGB_565;
                }
                Bitmap.Config config2 = options.outConfig;
                Bitmap.Config config3 = Bitmap.Config.RGBA_F16;
                if (config2 == config3 && config != Bitmap.Config.HARDWARE) {
                    config = config3;
                }
                options.inPreferredConfig = config;
                p3.l lVarF = nVar.f();
                boolean z6 = lVarF instanceof H1.o;
                Context context = mVar.f2859a;
                Q1.g gVar2 = mVar.f2862d;
                if (z6 && E2.l.a(gVar2, Q1.g.f2907c)) {
                    options.inSampleSize = 1;
                    options.inScaled = true;
                    options.inDensity = ((H1.o) lVarF).f1486p;
                    options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
                    i7 = 1;
                    i8 = i8;
                    z3 = false;
                    bVar = bVar;
                } else {
                    int i9 = options.outWidth;
                    if (i9 <= 0 || (i4 = options.outHeight) <= 0) {
                        options.inSampleSize = i7;
                        z3 = false;
                        options.inScaled = false;
                    } else {
                        int i10 = (i8 == 90 || i8 == 270) ? i4 : i9;
                        if (i8 != 90 && i8 != 270) {
                            i9 = i4;
                        }
                        Q1.g gVar3 = Q1.g.f2907c;
                        boolean zA = E2.l.a(gVar2, gVar3);
                        Q1.f fVar = mVar.f2863e;
                        int iD = zA ? i10 : S1.e.d(gVar2.f2908a, fVar);
                        int iD2 = E2.l.a(gVar2, gVar3) ? i9 : S1.e.d(gVar2.f2909b, fVar);
                        int iHighestOneBit = Integer.highestOneBit(i10 / iD);
                        int iHighestOneBit2 = Integer.highestOneBit(i9 / iD2);
                        int iOrdinal2 = fVar.ordinal();
                        if (iOrdinal2 != 0) {
                            i5 = 1;
                            if (iOrdinal2 != 1) {
                                throw new B1.c();
                            }
                            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
                        } else {
                            i5 = 1;
                            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
                        }
                        if (iMin < i5) {
                            iMin = 1;
                        }
                        options.inSampleSize = iMin;
                        double d5 = iMin;
                        double d6 = ((double) i10) / d5;
                        bVar = bVar;
                        double d7 = ((double) i9) / d5;
                        double d8 = iD;
                        i8 = i8;
                        double d9 = d8 / d6;
                        double d10 = ((double) iD2) / d7;
                        int iOrdinal3 = fVar.ordinal();
                        if (iOrdinal3 == 0) {
                            dMax = Math.max(d9, d10);
                        } else {
                            if (iOrdinal3 != 1) {
                                throw new B1.c();
                            }
                            dMax = Math.min(d9, d10);
                        }
                        if (mVar.f2864f && dMax > 1.0d) {
                            dMax = 1.0d;
                        }
                        boolean z7 = dMax == 1.0d;
                        options.inScaled = !z7;
                        if (!z7) {
                            if (dMax > 1.0d) {
                                options.inDensity = G2.a.G(((double) Log.LOG_LEVEL_OFF) / dMax);
                                options.inTargetDensity = Log.LOG_LEVEL_OFF;
                            } else {
                                options.inDensity = Log.LOG_LEVEL_OFF;
                                options.inTargetDensity = G2.a.G(((double) Log.LOG_LEVEL_OFF) * dMax);
                            }
                        }
                        i7 = 1;
                        z3 = false;
                    }
                }
                try {
                    Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(new C0833g(d4, i7), null, options);
                    android.support.v4.media.session.b.C(d4, null);
                    Exception exc3 = bVar.f1452e;
                    if (exc3 != null) {
                        throw exc3;
                    }
                    if (bitmapDecodeStream == null) {
                        throw new IllegalStateException("BitmapFactory returned a null bitmap. Often this means BitmapFactory could not decode the image data read from the input source (e.g. network, disk, or memory) as it's not encoded as a valid image format.");
                    }
                    bitmapDecodeStream.setDensity(context.getResources().getDisplayMetrics().densityDpi);
                    if (z5 || i8 > 0) {
                        Matrix matrix = new Matrix();
                        float width = bitmapDecodeStream.getWidth() / 2.0f;
                        float height = bitmapDecodeStream.getHeight() / 2.0f;
                        if (z5) {
                            matrix.postScale(-1.0f, 1.0f, width, height);
                        }
                        if (i8 > 0) {
                            matrix.postRotate(i8, width, height);
                        }
                        RectF rectF = new RectF(0.0f, 0.0f, bitmapDecodeStream.getWidth(), bitmapDecodeStream.getHeight());
                        matrix.mapRect(rectF);
                        float f4 = rectF.left;
                        if (f4 != 0.0f || rectF.top != 0.0f) {
                            matrix.postTranslate(-f4, -rectF.top);
                        }
                        if (i8 == 90 || i8 == 270) {
                            int height2 = bitmapDecodeStream.getHeight();
                            int width2 = bitmapDecodeStream.getWidth();
                            Bitmap.Config config4 = bitmapDecodeStream.getConfig();
                            if (config4 == null) {
                                config4 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(height2, width2, config4);
                        } else {
                            int width3 = bitmapDecodeStream.getWidth();
                            int height3 = bitmapDecodeStream.getHeight();
                            Bitmap.Config config5 = bitmapDecodeStream.getConfig();
                            if (config5 == null) {
                                config5 = Bitmap.Config.ARGB_8888;
                            }
                            bitmapCreateBitmap = Bitmap.createBitmap(width3, height3, config5);
                        }
                        new Canvas(bitmapCreateBitmap).drawBitmap(bitmapDecodeStream, matrix, H1.k.f1478a);
                        bitmapDecodeStream.recycle();
                        bitmapDecodeStream = bitmapCreateBitmap;
                    }
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmapDecodeStream);
                    if (options.inSampleSize > 1 || options.inScaled) {
                        z3 = true;
                    }
                    return new H1.g(bitmapDrawable, z3);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        android.support.v4.media.session.b.C(d4, th);
                        throw th2;
                    }
                }
                break;
            case 2:
                return Float.valueOf(((C0108f0) obj).f());
            case 3:
                b3.f fVar2 = (b3.f) obj;
                return Integer.valueOf(M.d(fVar2, fVar2.f7107j));
            default:
                return p046m0.d.v("kotlin.Unit", b3.h.f7114m, new SerialDescriptor[0], new I1.b(10, (L) obj));
        }
    }
}
