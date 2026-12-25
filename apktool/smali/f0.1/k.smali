.class public final Lf0/k;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lf0/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf0/k;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lf0/k;->a:Lf0/k;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Outline;Lc0/I;)V
    .locals 1

    instance-of v0, p2, Lc0/i;

    if-eqz v0, :cond_0

    check-cast p2, Lc0/i;

    iget-object p2, p2, Lc0/i;->a:Landroid/graphics/Path;

    invoke-static {p1, p2}, Ld1/w;->j(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Unable to obtain android.graphics.Path"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
