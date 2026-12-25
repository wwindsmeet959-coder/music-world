.class public final Lcom/ar/music/app/data/remote/LyricsProblem;
.super Ljava/lang/Exception;
.source "SourceFile"


# static fields
.field public static final $stable:I


# instance fields
.field private final kind:Ljava/lang/String;

.field private final retryAfterMs:Ljava/lang/Long;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V
    .locals 1

    const-string v0, "kind"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "message"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    invoke-direct {p0, p2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/ar/music/app/data/remote/LyricsProblem;->kind:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lcom/ar/music/app/data/remote/LyricsProblem;->retryAfterMs:Ljava/lang/Long;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;ILE2/g;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/ar/music/app/data/remote/LyricsProblem;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V

    return-void
.end method


# virtual methods
.method public final getKind()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LyricsProblem;->kind:Ljava/lang/String;

    return-object v0
.end method

.method public final getRetryAfterMs()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/LyricsProblem;->retryAfterMs:Ljava/lang/Long;

    return-object v0
.end method
