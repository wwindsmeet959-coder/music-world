.class public interface abstract Lcom/ar/music/app/data/db/TrackDao;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract byIds(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract count(Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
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

.method public abstract prune(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract upsert(Lcom/ar/music/app/data/db/TrackEntity;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/db/TrackEntity;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract upsertAll(Ljava/util/List;Lu2/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ar/music/app/data/db/TrackEntity;",
            ">;",
            "Lu2/d;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method
