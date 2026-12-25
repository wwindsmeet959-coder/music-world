.class public final synthetic Lcom/ar/music/app/data/remote/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Lcom/ar/music/app/data/remote/YtMusicClient;

.field public final synthetic e:Ljava/util/HashSet;

.field public final synthetic f:Ljava/util/ArrayList;

.field public final synthetic g:Ljava/util/HashSet;

.field public final synthetic h:Ljava/util/ArrayList;


# direct methods
.method public synthetic constructor <init>(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/util/HashSet;Ljava/util/ArrayList;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/b;->d:Lcom/ar/music/app/data/remote/YtMusicClient;

    iput-object p2, p0, Lcom/ar/music/app/data/remote/b;->e:Ljava/util/HashSet;

    iput-object p3, p0, Lcom/ar/music/app/data/remote/b;->f:Ljava/util/ArrayList;

    iput-object p4, p0, Lcom/ar/music/app/data/remote/b;->g:Ljava/util/HashSet;

    iput-object p5, p0, Lcom/ar/music/app/data/remote/b;->h:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-object v4, p0, Lcom/ar/music/app/data/remote/b;->h:Ljava/util/ArrayList;

    move-object v5, p1

    check-cast v5, Lorg/json/JSONObject;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/b;->e:Ljava/util/HashSet;

    iget-object v2, p0, Lcom/ar/music/app/data/remote/b;->f:Ljava/util/ArrayList;

    iget-object v3, p0, Lcom/ar/music/app/data/remote/b;->g:Ljava/util/HashSet;

    iget-object v0, p0, Lcom/ar/music/app/data/remote/b;->d:Lcom/ar/music/app/data/remote/YtMusicClient;

    invoke-static/range {v0 .. v5}, Lcom/ar/music/app/data/remote/YtMusicClient;->i(Lcom/ar/music/app/data/remote/YtMusicClient;Ljava/util/HashSet;Ljava/util/ArrayList;Ljava/util/HashSet;Ljava/util/ArrayList;Lorg/json/JSONObject;)Lq2/y;

    move-result-object p1

    return-object p1
.end method
