package K1;

import A.G;
import F1.l;
import P1.m;
import P1.p;
import Q2.InterfaceC0178w;
import S1.k;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import java.util.LinkedHashMap;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class g extends w2.i implements D2.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2436d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h f2437e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ P1.i f2438f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f2440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ F1.c f2441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ N1.b f2442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f2443k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, P1.i iVar, Object obj, m mVar, F1.c cVar, N1.b bVar, j jVar, p079u2.d dVar) {
        super(2, dVar);
        this.f2437e = hVar;
        this.f2438f = iVar;
        this.f2439g = obj;
        this.f2440h = mVar;
        this.f2441i = cVar;
        this.f2442j = bVar;
        this.f2443k = jVar;
    }

    @Override // w2.a
    public final p079u2.d create(Object obj, p079u2.d dVar) {
        return new g(this.f2437e, this.f2438f, this.f2439g, this.f2440h, this.f2441i, this.f2442j, this.f2443k, dVar);
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC0178w) obj, (p079u2.d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    @Override // w2.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        N1.d dVar;
        Bitmap bitmap;
        boolean z3;
        p083v2.a aVar = p083v2.a.f12117d;
        int i4 = this.f2436d;
        if (i4 == 0) {
            p064q2.a.e(obj);
            h hVar = this.f2437e;
            P1.i iVar = this.f2438f;
            Object obj2 = this.f2439g;
            m mVar = this.f2440h;
            F1.c cVar = this.f2441i;
            this.f2436d = 1;
            obj = h.b(hVar, iVar, obj2, mVar, cVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p064q2.a.e(obj);
        }
        a aVar2 = (a) obj;
        k kVar = this.f2437e.f2445b;
        synchronized (kVar) {
            try {
                l lVar = (l) kVar.f3176d.get();
                if (lVar == null) {
                    kVar.b();
                } else if (kVar.f3177e == null) {
                    Context context = lVar.f1038a;
                    kVar.f3177e = context;
                    context.registerComponentCallbacks(kVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        G g4 = this.f2437e.f2447d;
        N1.b bVar = this.f2442j;
        if (!this.f2438f.f2847p.f2786e || (dVar = (N1.d) ((l) g4.f30e).f1040c.getValue()) == null || bVar == null) {
            z3 = false;
        } else {
            Drawable drawable = aVar2.f2387a;
            BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
            if (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) {
                z3 = false;
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("coil#is_sampled", Boolean.valueOf(aVar2.f2388b));
                String str = aVar2.f2390d;
                if (str != null) {
                    linkedHashMap.put("coil#disk_cache_key", str);
                }
                dVar.f2600a.h(new N1.b(bVar.f2596d, G2.a.N(bVar.f2597e)), bitmap, G2.a.N(linkedHashMap));
                z3 = true;
            }
        }
        Drawable drawable2 = aVar2.f2387a;
        P1.i iVar2 = this.f2438f;
        H1.f fVar = aVar2.f2389c;
        N1.b bVar2 = z3 ? this.f2442j : null;
        String str2 = aVar2.f2390d;
        boolean z4 = aVar2.f2388b;
        j jVar = this.f2443k;
        Bitmap.Config config = S1.e.f3160a;
        return new p(drawable2, iVar2, fVar, bVar2, str2, z4, jVar != null && jVar.f2459g);
    }
}
