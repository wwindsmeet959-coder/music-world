package E0;

import android.app.Person;
import android.media.session.MediaSessionManager;
import android.os.Parcelable;
import android.text.PrecomputedText;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class s {
    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: CHECK_CAST (android.app.Person) (r0v0 android.os.Parcelable) */
    public static /* bridge */ /* synthetic */ Person e(Parcelable parcelable) {
        return (Person) parcelable;
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0002: CONSTRUCTOR (r3v0 java.lang.String), (r1v0 int), (r2v0 int) A[MD:(java.lang.String, int, int):void (c)] call: android.media.session.MediaSessionManager.RemoteUserInfo.<init>(java.lang.String, int, int):void type: CONSTRUCTOR */
    public static /* synthetic */ MediaSessionManager.RemoteUserInfo g(int i4, int i5, String str) {
        return new MediaSessionManager.RemoteUserInfo(str, i4, i5);
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0000: INSTANCE_OF (r0v0 java.lang.CharSequence) android.text.PrecomputedText */
    public static /* bridge */ /* synthetic */ boolean x(CharSequence charSequence) {
        return charSequence instanceof PrecomputedText;
    }
}
