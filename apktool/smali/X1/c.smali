.class public final LX1/c;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# static fields
.field public static final e:LX1/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LX1/c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LX1/c;->e:LX1/c;

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 2

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-object v0
.end method
