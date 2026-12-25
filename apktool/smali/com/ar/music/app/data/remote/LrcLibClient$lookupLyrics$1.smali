.class final Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;
.super Lw2/c;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/ar/music/app/data/remote/LrcLibClient;->lookupLyrics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILu2/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lw2/e;
    c = "com.ar.music.app.data.remote.LrcLibClient"
    f = "LrcLibClient.kt"
    l = {
        0x7d,
        0x91
    }
    m = "lookupLyrics"
.end annotation


# instance fields
.field L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field L$2:Ljava/lang/Object;

.field L$3:Ljava/lang/Object;

.field L$4:Ljava/lang/Object;

.field label:I

.field synthetic result:Ljava/lang/Object;

.field final synthetic this$0:Lcom/ar/music/app/data/remote/LrcLibClient;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/LrcLibClient;Lu2/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ar/music/app/data/remote/LrcLibClient;",
            "Lu2/d;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->this$0:Lcom/ar/music/app/data/remote/LrcLibClient;

    invoke-direct {p0, p2}, Lw2/c;-><init>(Lu2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iput-object p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->result:Ljava/lang/Object;

    iget p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->label:I

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LrcLibClient$lookupLyrics$1;->this$0:Lcom/ar/music/app/data/remote/LrcLibClient;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v5, p0

    invoke-virtual/range {v0 .. v5}, Lcom/ar/music/app/data/remote/LrcLibClient;->lookupLyrics(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILu2/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
