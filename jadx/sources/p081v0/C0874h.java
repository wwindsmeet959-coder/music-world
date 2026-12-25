package p081v0;

import D0.B;
import D0.C0046e;
import D0.C0048g;
import E2.l;
import I0.s;
import I0.t;
import I0.y;
import O0.a;
import O0.h;
import P0.m;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;
import k3.d;
import p005b0.c;
import p009c0.C0518u;
import p009c0.O;

/* JADX INFO: renamed from: v0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0874h implements InterfaceC0865c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f11925a;

    public C0874h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        l.c("null cannot be cast to non-null type android.content.ClipboardManager", systemService);
        this.f11925a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    public final void a(C0048g c0048g) {
        boolean zIsEmpty = c0048g.b().isEmpty();
        CharSequence charSequence = c0048g.f655a;
        if (!zIsEmpty) {
            SpannableString spannableString = new SpannableString(charSequence);
            d dVar = new d(8);
            dVar.f8683e = Parcel.obtain();
            List listB = c0048g.b();
            int size = listB.size();
            for (int i4 = 0; i4 < size; i4++) {
                C0046e c0046e = (C0046e) listB.get(i4);
                B b4 = (B) c0046e.f651a;
                ((Parcel) dVar.f8683e).recycle();
                dVar.f8683e = Parcel.obtain();
                long jB = b4.f583a.b();
                long j4 = C0518u.f7299h;
                if (!C0518u.d(jB, j4)) {
                    dVar.j((byte) 1);
                    ((Parcel) dVar.f8683e).writeLong(b4.f583a.b());
                }
                long j5 = m.f2776c;
                long j6 = b4.f584b;
                byte b5 = 2;
                if (!m.a(j6, j5)) {
                    dVar.j((byte) 2);
                    dVar.l(j6);
                }
                y yVar = b4.f585c;
                if (yVar != null) {
                    dVar.j((byte) 3);
                    ((Parcel) dVar.f8683e).writeInt(yVar.f1776d);
                }
                s sVar = b4.f586d;
                if (sVar != null) {
                    dVar.j((byte) 4);
                    int i5 = sVar.f1763a;
                    dVar.j((!s.a(i5, 0) && s.a(i5, 1)) ? (byte) 1 : (byte) 0);
                }
                t tVar = b4.f587e;
                if (tVar != null) {
                    dVar.j((byte) 5);
                    int i6 = tVar.f1764a;
                    if (t.a(i6, 0)) {
                        b5 = 0;
                    } else if (t.a(i6, 1)) {
                        b5 = 1;
                    } else if (!t.a(i6, 2)) {
                        if (t.a(i6, 3)) {
                            b5 = 3;
                        } else {
                            b5 = 0;
                        }
                    }
                    dVar.j(b5);
                }
                String str = b4.f589g;
                if (str != null) {
                    dVar.j((byte) 6);
                    ((Parcel) dVar.f8683e).writeString(str);
                }
                long j7 = b4.f590h;
                if (!m.a(j7, j5)) {
                    dVar.j((byte) 7);
                    dVar.l(j7);
                }
                a aVar = b4.f591i;
                if (aVar != null) {
                    dVar.j((byte) 8);
                    dVar.k(aVar.f2682a);
                }
                O0.m mVar = b4.f592j;
                if (mVar != null) {
                    dVar.j((byte) 9);
                    dVar.k(mVar.f2705a);
                    dVar.k(mVar.f2706b);
                }
                long j8 = b4.f594l;
                if (!C0518u.d(j8, j4)) {
                    dVar.j((byte) 10);
                    ((Parcel) dVar.f8683e).writeLong(j8);
                }
                h hVar = b4.f595m;
                if (hVar != null) {
                    dVar.j((byte) 11);
                    ((Parcel) dVar.f8683e).writeInt(hVar.f2699a);
                }
                O o4 = b4.f596n;
                if (o4 != null) {
                    dVar.j((byte) 12);
                    ((Parcel) dVar.f8683e).writeLong(o4.f7236a);
                    long j9 = o4.f7237b;
                    dVar.k(c.d(j9));
                    dVar.k(c.e(j9));
                    dVar.k(o4.f7238c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) dVar.f8683e).marshall(), 0)), c0046e.f652b, c0046e.f653c, 33);
            }
            charSequence = spannableString;
        }
        this.f11925a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
