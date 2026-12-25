.class public final Lc0/t;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lc0/t;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc0/t;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc0/t;->a:Lc0/t;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;Z)V
    .locals 0

    if-eqz p2, :cond_0

    invoke-static {p1}, Lc0/a;->k(Landroid/graphics/Canvas;)V

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lc0/a;->u(Landroid/graphics/Canvas;)V

    :goto_0
    return-void
.end method
