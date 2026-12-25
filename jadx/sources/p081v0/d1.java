package p081v0;

import D2.e;
import S2.c;
import T2.InterfaceC0193g;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import p064q2.y;
import p079u2.d;
import w2.i;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends i implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f11889d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11890e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public /* synthetic */ Object f11891f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f11892g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Uri f11893h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e1 f11894i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ S2.e f11895j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Context f11896k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(ContentResolver contentResolver, Uri uri, e1 e1Var, S2.e eVar, Context context, d dVar) {
        super(2, dVar);
        this.f11892g = contentResolver;
        this.f11893h = uri;
        this.f11894i = e1Var;
        this.f11895j = eVar;
        this.f11896k = context;
    }

    @Override // w2.a
    public final d create(Object obj, d dVar) {
        S2.e eVar = this.f11895j;
        d1 d1Var = new d1(this.f11892g, this.f11893h, this.f11894i, eVar, this.f11896k, dVar);
        d1Var.f11891f = obj;
        return d1Var;
    }

    @Override // D2.e
    public final Object invoke(Object obj, Object obj2) {
        return ((d1) create((InterfaceC0193g) obj, (d) obj2)).invokeSuspend(y.f10150a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0050 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x007f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:27:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // w2.a
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            v2.a r0 = p083v2.a.f12117d
            int r1 = r10.f11890e
            v0.e1 r2 = r10.f11894i
            r3 = 2
            r4 = 1
            android.content.ContentResolver r5 = r10.f11892g
            if (r1 == 0) goto L30
            if (r1 == r4) goto L26
            if (r1 != r3) goto L1e
            S2.c r1 = r10.f11889d
            java.lang.Object r6 = r10.f11891f
            T2.g r6 = (T2.InterfaceC0193g) r6
            p064q2.a.e(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            S2.c r1 = r10.f11889d
            java.lang.Object r6 = r10.f11891f
            T2.g r6 = (T2.InterfaceC0193g) r6
            p064q2.a.e(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p064q2.a.e(r11)
            java.lang.Object r11 = r10.f11891f
            T2.g r11 = (T2.InterfaceC0193g) r11
            android.net.Uri r1 = r10.f11893h
            r6 = 0
            r5.registerContentObserver(r1, r6, r2)
            S2.e r1 = r10.f11895j     // Catch: java.lang.Throwable -> L1c
            S2.c r6 = new S2.c     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f11891f = r11     // Catch: java.lang.Throwable -> L1c
            r10.f11889d = r6     // Catch: java.lang.Throwable -> L1c
            r10.f11890e = r4     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.b(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            return r0
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f11896k     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f11891f = r6     // Catch: java.lang.Throwable -> L1c
            r10.f11889d = r1     // Catch: java.lang.Throwable -> L1c
            r10.f11890e = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.emit(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
            return r0
        L80:
            r5.unregisterContentObserver(r2)
            q2.y r11 = p064q2.y.f10150a
            return r11
        L86:
            r5.unregisterContentObserver(r2)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: p081v0.d1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
