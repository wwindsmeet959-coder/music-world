.class public final Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;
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
.field private final dbProvider:Lp2/a;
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

    iput-object p1, p0, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;->dbProvider:Lp2/a;

    return-void
.end method

.method public static create(Lp2/a;)Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp2/a;",
            ")",
            "Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;"
        }
    .end annotation

    new-instance v0, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;

    invoke-direct {v0, p0}, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;-><init>(Lp2/a;)V

    return-object v0
.end method

.method public static providePlaylistDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/PlaylistDao;
    .locals 1

    sget-object v0, Lcom/ar/music/app/data/db/AppModule;->INSTANCE:Lcom/ar/music/app/data/db/AppModule;

    invoke-virtual {v0, p0}, Lcom/ar/music/app/data/db/AppModule;->providePlaylistDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/PlaylistDao;

    move-result-object p0

    invoke-static {p0}, Ld1/L;->f(Ljava/lang/Object;)V

    return-object p0
.end method


# virtual methods
.method public get()Lcom/ar/music/app/data/db/PlaylistDao;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;->dbProvider:Lp2/a;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ar/music/app/data/db/ArDatabase;

    invoke-static {v0}, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;->providePlaylistDao(Lcom/ar/music/app/data/db/ArDatabase;)Lcom/ar/music/app/data/db/PlaylistDao;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/ar/music/app/data/db/AppModule_ProvidePlaylistDaoFactory;->get()Lcom/ar/music/app/data/db/PlaylistDao;

    move-result-object v0

    return-object v0
.end method
