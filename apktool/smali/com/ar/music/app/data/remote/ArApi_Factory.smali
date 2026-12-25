.class public final Lcom/ar/music/app/data/remote/ArApi_Factory;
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

.field private final lrcProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field

.field private final musicProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field

.field private final resolverProvider:Lp2/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp2/a;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lp2/a;Lp2/a;Lp2/a;Lp2/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            "Lp2/a;",
            "Lp2/a;",
            "Lp2/a;",
            ")V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->clientProvider:Lp2/a;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->musicProvider:Lp2/a;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->resolverProvider:Lp2/a;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->lrcProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;Lp2/a;Lp2/a;Lp2/a;)Lcom/ar/music/app/data/remote/ArApi_Factory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            "Lp2/a;",
            "Lp2/a;",
            "Lp2/a;",
            ")",
            "Lcom/ar/music/app/data/remote/ArApi_Factory;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/remote/ArApi_Factory;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/ArApi_Factory;-><init>(Lp2/a;Lp2/a;Lp2/a;Lp2/a;)V

    return-object v0
.end method

.method public static newInstance(Lh3/s;Lcom/ar/music/app/data/remote/YtMusicClient;Lcom/ar/music/app/data/remote/StreamResolver;Lcom/ar/music/app/data/remote/LrcLibClient;)Lcom/ar/music/app/data/remote/ArApi;
    .locals 1

    new-instance v0, Lcom/ar/music/app/data/remote/ArApi;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/ArApi;-><init>(Lh3/s;Lcom/ar/music/app/data/remote/YtMusicClient;Lcom/ar/music/app/data/remote/StreamResolver;Lcom/ar/music/app/data/remote/LrcLibClient;)V

    return-object v0
.end method


# virtual methods
.method public get()Lcom/ar/music/app/data/remote/ArApi;
    .locals 4

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->clientProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh3/s;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->musicProvider:Lp2/a;

    invoke-interface {v1}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/ar/music/app/data/remote/YtMusicClient;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->resolverProvider:Lp2/a;

    invoke-interface {v2}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/ArApi_Factory;->lrcProvider:Lp2/a;

    invoke-interface {v3}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-static {v0, v1, v2, v3}, Lcom/ar/music/app/data/remote/ArApi_Factory;->newInstance(Lh3/s;Lcom/ar/music/app/data/remote/YtMusicClient;Lcom/ar/music/app/data/remote/StreamResolver;Lcom/ar/music/app/data/remote/LrcLibClient;)Lcom/ar/music/app/data/remote/ArApi;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/remote/ArApi_Factory;->get()Lcom/ar/music/app/data/remote/ArApi;

    move-result-object v0

    return-object v0
.end method
