package com.ar.music.app.data.prefs;

import E2.l;
import I0.E;
import android.content.Context;
import e3.a;
import e3.b;
import e3.c;
import e3.f;
import e3.h;
import p028h1.InterfaceC0598h;
import p064q2.y;

/* JADX INFO: loaded from: classes.dex */
public final class PrefsModule {
    public static final int $stable = 0;
    public static final PrefsModule INSTANCE = new PrefsModule();

    private PrefsModule() {
    }

    private static final y provideJson$lambda$0(f fVar) {
        l.e("$this$Json", fVar);
        fVar.f7720c = true;
        fVar.f7718a = true;
        fVar.f7721d = true;
        fVar.f7724g = true;
        return y.f10150a;
    }

    public final InterfaceC0598h provideDataStore(Context context) {
        l.e("context", context);
        return UserPrefsStoreKt.getArDataStore(context);
    }

    public final c provideJson() {
        b bVar = c.f7709d;
        l.e("from", bVar);
        f fVar = new f();
        h hVar = bVar.f7710a;
        fVar.f7718a = hVar.f7735a;
        fVar.f7719b = hVar.f7740f;
        fVar.f7720c = hVar.f7736b;
        fVar.f7721d = hVar.f7737c;
        boolean z3 = hVar.f7739e;
        fVar.f7722e = z3;
        String str = hVar.f7741g;
        fVar.f7723f = str;
        fVar.f7724g = hVar.f7742h;
        String str2 = hVar.f7744j;
        fVar.f7725h = str2;
        a aVar = hVar.f7750p;
        fVar.f7726i = aVar;
        fVar.f7727j = hVar.f7746l;
        fVar.f7728k = hVar.f7747m;
        fVar.f7729l = hVar.f7748n;
        fVar.f7730m = hVar.f7749o;
        fVar.f7731n = hVar.f7745k;
        fVar.f7732o = hVar.f7738d;
        boolean z4 = hVar.f7743i;
        fVar.f7733p = z4;
        fVar.f7734q = bVar.f7711b;
        provideJson$lambda$0(fVar);
        if (z4) {
            if (!l.a(str2, "type")) {
                throw new IllegalArgumentException("Class discriminator should not be specified when array polymorphism is specified");
            }
            if (aVar != a.f7707e) {
                throw new IllegalArgumentException("useArrayPolymorphism option can only be used if classDiscriminatorMode in a default POLYMORPHIC state.");
            }
        }
        if (z3) {
            if (!l.a(str, "    ")) {
                for (int i4 = 0; i4 < str.length(); i4++) {
                    char cCharAt = str.charAt(i4);
                    if (cCharAt != ' ' && cCharAt != '\t' && cCharAt != '\r' && cCharAt != '\n') {
                        throw new IllegalArgumentException("Only whitespace, tab, newline and carriage return are allowed as pretty print symbols. Had ".concat(str).toString());
                    }
                }
            }
        } else if (!l.a(str, "    ")) {
            throw new IllegalArgumentException("Indent should not be specified when default printing mode is used");
        }
        h hVar2 = new h(fVar.f7718a, fVar.f7720c, fVar.f7721d, fVar.f7732o, fVar.f7722e, fVar.f7719b, fVar.f7723f, fVar.f7724g, fVar.f7733p, fVar.f7725h, fVar.f7731n, fVar.f7727j, fVar.f7728k, fVar.f7729l, fVar.f7730m, fVar.f7726i);
        E e4 = fVar.f7734q;
        l.e("module", e4);
        return new e3.l(hVar2, e4);
    }
}
