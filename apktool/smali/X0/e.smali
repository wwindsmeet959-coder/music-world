.class public abstract LX0/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Landroid/support/v4/media/session/b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "TypefaceCompat static init"

    invoke-static {v0}, Lp3/l;->q(Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    new-instance v0, LX0/h;

    invoke-direct {v0}, Landroid/support/v4/media/session/b;-><init>()V

    sput-object v0, LX0/e;->a:Landroid/support/v4/media/session/b;

    goto :goto_0

    :cond_0
    const/16 v1, 0x1c

    if-lt v0, v1, :cond_1

    new-instance v0, LX0/g;

    invoke-direct {v0}, LX0/f;-><init>()V

    sput-object v0, LX0/e;->a:Landroid/support/v4/media/session/b;

    goto :goto_0

    :cond_1
    new-instance v0, LX0/f;

    invoke-direct {v0}, LX0/f;-><init>()V

    sput-object v0, LX0/e;->a:Landroid/support/v4/media/session/b;

    :goto_0
    new-instance v0, LP1/n;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LP1/n;-><init>(I)V

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void
.end method
