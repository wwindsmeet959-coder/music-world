.class public final Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;
.super Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Stale"
.end annotation


# static fields
.field public static final $stable:I

.field public static final INSTANCE:Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;

    invoke-direct {v0}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;-><init>()V

    sput-object v0, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;->INSTANCE:Lcom/ar/music/app/data/remote/YtMusicClient$Attempt$Stale;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/YtMusicClient$Attempt;-><init>(LE2/g;)V

    return-void
.end method
