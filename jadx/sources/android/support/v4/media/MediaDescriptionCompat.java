package android.support.v4.media;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"BanParcelableUsage"})
public final class MediaDescriptionCompat implements Parcelable {
    public static final Parcelable.Creator<MediaDescriptionCompat> CREATOR = new E1.a(3);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f5616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CharSequence f5617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final CharSequence f5618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f5619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bitmap f5620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Uri f5621i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Bundle f5622j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uri f5623k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public MediaDescription f5624l;

    public MediaDescriptionCompat(String str, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Bitmap bitmap, Uri uri, Bundle bundle, Uri uri2) {
        this.f5616d = str;
        this.f5617e = charSequence;
        this.f5618f = charSequence2;
        this.f5619g = charSequence3;
        this.f5620h = bitmap;
        this.f5621i = uri;
        this.f5622j = bundle;
        this.f5623k = uri2;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return ((Object) this.f5617e) + ", " + ((Object) this.f5618f) + ", " + ((Object) this.f5619g);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i4) {
        MediaDescription mediaDescriptionA = this.f5624l;
        if (mediaDescriptionA == null) {
            MediaDescription.Builder builderB = a.b();
            a.n(builderB, this.f5616d);
            a.p(builderB, this.f5617e);
            a.o(builderB, this.f5618f);
            a.j(builderB, this.f5619g);
            a.l(builderB, this.f5620h);
            a.m(builderB, this.f5621i);
            a.k(builderB, this.f5622j);
            b.b(builderB, this.f5623k);
            mediaDescriptionA = a.a(builderB);
            this.f5624l = mediaDescriptionA;
        }
        mediaDescriptionA.writeToParcel(parcel, i4);
    }
}
