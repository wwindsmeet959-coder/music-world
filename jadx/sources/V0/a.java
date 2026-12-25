package V0;

import android.app.Notification;
import android.app.Person;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.view.DisplayCutout;
import androidx.core.app.D;
import androidx.core.graphics.drawable.IconCompat;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static D c(Person person) {
        CharSequence name = person.getName();
        IconCompat iconCompatB = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean zIsBot = person.isBot();
        boolean zIsImportant = person.isImportant();
        D d4 = new D();
        d4.f5897a = name;
        d4.f5898b = iconCompatB;
        d4.f5899c = uri;
        d4.f5900d = key;
        d4.f5901e = zIsBot;
        d4.f5902f = zIsImportant;
        return d4;
    }

    public static Executor d(Context context) {
        return context.getMainExecutor();
    }

    public static int e(Object obj) {
        return ((Icon) obj).getResId();
    }

    public static String f(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    public static int g(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    public static int h(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    public static int i(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    public static int j(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }

    public static int k(Object obj) {
        return ((Icon) obj).getType();
    }

    public static Uri l(Object obj) {
        return ((Icon) obj).getUri();
    }

    public static void m(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static Person n(D d4) {
        Person.Builder name = new Person.Builder().setName(d4.f5897a);
        IconCompat iconCompat = d4.f5898b;
        return name.setIcon(iconCompat != null ? iconCompat.h(null) : null).setUri(d4.f5899c).setKey(d4.f5900d).setBot(d4.f5901e).setImportant(d4.f5902f).build();
    }
}
