.class public final Lv0/B0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv0/B0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/B0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lv0/B0;->a:Lv0/B0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/RenderNode;Lc0/K;)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lc0/K;->a()Landroid/graphics/RenderEffect;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-static {p1, p2}, Landroidx/media3/session/k;->i(Landroid/graphics/RenderNode;Landroid/graphics/RenderEffect;)V

    return-void
.end method
