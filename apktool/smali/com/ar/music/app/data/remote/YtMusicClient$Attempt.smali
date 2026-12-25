.class abstract Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/YtMusicClient;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "Attempt"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Json;,
        Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LE2/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;-><init>()V

    return-void
.end method
