.class public final Lcom/ar/music/app/data/remote/StreamResolver_Factory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo2/c;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lo2/c;"
    }
.end annotation


# instance fields
.field private final clientProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/StreamResolver_Factory;->clientProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;)Lcom/ar/music/app/data/remote/StreamResolver_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            ")",
            "Lcom/ar/music/app/data/remote/StreamResolver_Factory;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/remote/StreamResolver_Factory;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/remote/StreamResolver_Factory;-><init>(Lp2/a;)V

    return-object v0
.end method

.method public static newInstance(Lh3/s;)Lcom/ar/music/app/data/remote/StreamResolver;
    .locals 1

    new-instance v0, Lcom/ar/music/app/data/remote/StreamResolver;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/remote/StreamResolver;-><init>(Lh3/s;)V

    return-object v0
.end method


# virtual methods
.method public get()Lcom/ar/music/app/data/remote/StreamResolver;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamResolver_Factory;->clientProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    invoke-static {v0}, Lcom/ar/music/app/data/remote/StreamResolver_Factory;->newInstance(Lh3/s;)Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/StreamResolver_Factory;->get()Lcom/ar/music/app/data/remote/StreamResolver;

    move-result-object v0

    return-object v0
.end method
