.class public final Lcom/ar/music/app/data/remote/MusicException;
.super Ljava/lang/Exception;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final kind:Ljava/lang/String;

.field private final retryAfterMs:Ljava/lang/Long;

.field private final status:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V
    .locals 1

    const-string v0, "kind"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "message"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/ar/music/app/data/remote/MusicException;->kind:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/ar/music/app/data/remote/MusicException;->status:Ljava/lang/Integer;

    .line 5
    iput-object p4, p0, Lcom/ar/music/app/data/remote/MusicException;->retryAfterMs:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;ILE2/g;)V
    .locals 1

    and-int/lit8 p6, p5, 0x4

    const/4 v0, 0x0

    if-eqz p6, :cond_0

    move-object p3, v0

    :cond_0
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_1

    move-object p4, v0

    .line 1
    :cond_1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ar/music/app/data/remote/MusicException;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public final getKind()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/MusicException;->kind:Ljava/lang/String;

    return-object v0
.end method

.method public final getRetryAfterMs()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/MusicException;->retryAfterMs:Ljava/lang/Long;

    return-object v0
.end method

.method public final getStatus()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/MusicException;->status:Ljava/lang/Integer;

    return-object v0
.end method
