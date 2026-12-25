package Y1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements f {
    public abstract boolean a(char c4);

    @Override // Y1.f
    public final boolean apply(Object obj) {
        return a(((Character) obj).charValue());
    }
}
