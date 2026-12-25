package J1;

import H1.p;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import java.nio.ByteBuffer;
import u3.C0834h;

/* JADX INFO: loaded from: classes.dex */
public final class c implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.m f2300b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f2301c;

    public /* synthetic */ c(Object obj, P1.m mVar, int i4) {
        this.f2299a = i4;
        this.f2301c = obj;
        this.f2300b = mVar;
    }

    @Override // J1.g
    public final Object a(p079u2.d dVar) {
        H1.f fVar = H1.f.f1465e;
        P1.m mVar = this.f2300b;
        Object obj = this.f2301c;
        switch (this.f2299a) {
            case 0:
                return new d(new BitmapDrawable(mVar.f2859a.getResources(), (Bitmap) obj), false, fVar);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    C0834h c0834h = new C0834h();
                    c0834h.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = mVar.f2859a;
                    return new m(new p(c0834h, null), null, fVar);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config config = S1.e.f3160a;
                boolean z3 = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof D1.a);
                if (z3) {
                    bitmapDrawable = new BitmapDrawable(mVar.f2859a.getResources(), p3.d.t(bitmapDrawable, mVar.f2860b, mVar.f2862d, mVar.f2863e, mVar.f2864f));
                }
                return new d(bitmapDrawable, z3, fVar);
        }
    }
}
