package kotlinx.serialization.json;

import e3.p;
import kotlinx.serialization.KSerializer;

/* JADX INFO: loaded from: classes.dex */
public final class JsonNull extends d {
    public static final JsonNull INSTANCE = new JsonNull();

    @Override // kotlinx.serialization.json.d
    public final String a() {
        return "null";
    }

    public final KSerializer serializer() {
        return p.f7760a;
    }
}
