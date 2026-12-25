.class public final Lcom/ar/music/app/playback/ArStreamDataSourceFactory;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/media3/datasource/DataSource$Factory;


# static fields
.field public static final $stable:I = 0x8


# instance fields
.field private final client:Lh3/s;

.field private final resolver:Lcom/ar/music/app/data/remote/StreamResolver;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/StreamResolver;Lh3/s;)V
    .locals 1

    const-string v0, "resolver"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "client"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    iput-object p2, p0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;->client:Lh3/s;

    return-void
.end method


# virtual methods
.method public createDataSource()Landroidx/media3/datasource/DataSource;
    .locals 3

    new-instance v0, Lcom/ar/music/app/playback/ArStreamDataSource;

    iget-object v1, p0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;->resolver:Lcom/ar/music/app/data/remote/StreamResolver;

    iget-object v2, p0, Lcom/ar/music/app/playback/ArStreamDataSourceFactory;->client:Lh3/s;

    invoke-direct {v0, v1, v2}, Lcom/ar/music/app/playback/ArStreamDataSource;-><init>(Lcom/ar/music/app/data/remote/StreamResolver;Lh3/s;)V

    return-object v0
.end method
