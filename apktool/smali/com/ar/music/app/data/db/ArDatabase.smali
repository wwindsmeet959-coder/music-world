.class public abstract Lcom/ar/music/app/data/db/ArDatabase;
.super Landroidx/room/v;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ar/music/app/data/db/ArDatabase$Companion;
    }
.end annotation


# static fields
.field public static final $stable:I = 0x0

.field public static final Companion:Lcom/ar/music/app/data/db/ArDatabase$Companion;

.field public static final NAME:Ljava/lang/String; = "ar-music-native.db"


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ar/music/app/data/db/ArDatabase$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ar/music/app/data/db/ArDatabase$Companion;-><init>(LE2/g;)V

    sput-object v0, Lcom/ar/music/app/data/db/ArDatabase;->Companion:Lcom/ar/music/app/data/db/ArDatabase$Companion;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroidx/room/v;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract downloadDao()Lcom/ar/music/app/data/db/DownloadDao;
.end method

.method public abstract playlistDao()Lcom/ar/music/app/data/db/PlaylistDao;
.end method

.method public abstract profileDao()Lcom/ar/music/app/data/db/ProfileDao;
.end method

.method public abstract trackDao()Lcom/ar/music/app/data/db/TrackDao;
.end method
