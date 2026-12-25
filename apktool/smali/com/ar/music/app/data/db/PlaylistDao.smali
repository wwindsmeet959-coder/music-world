.class public interface abstract Lcom/ar/music/app/data/db/PlaylistDao;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract delete(Ljava/lang/String;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract observeAll()LT2/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LT2/f;"
        }
    .end annotation
.end method

.method public abstract upsert(Lcom/ar/music/app/data/db/PlaylistEntity;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/db/PlaylistEntity;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
