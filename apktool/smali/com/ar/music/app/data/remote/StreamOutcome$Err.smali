.class public final Lcom/ar/music/app/data/remote/StreamOutcome$Err;
.super Lcom/ar/music/app/data/remote/StreamOutcome;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ar/music/app/data/remote/StreamOutcome;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Err"
.end annotation


# static fields
.field public static final $stable:I


# instance fields
.field private final error:Lcom/ar/music/app/data/remote/StreamFailure;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/data/remote/StreamFailure;)V
    .locals 1

    const-string v0, "error"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/ar/music/app/data/remote/StreamOutcome;-><init>(LE2/g;)V

    iput-object p1, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    return-void
.end method

.method public static synthetic copy$default(Lcom/ar/music/app/data/remote/StreamOutcome$Err;Lcom/ar/music/app/data/remote/StreamFailure;ILjava/lang/Object;)Lcom/ar/music/app/data/remote/StreamOutcome$Err;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    iget-object p1, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->copy(Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/ar/music/app/data/remote/StreamFailure;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    return-object v0
.end method

.method public final copy(Lcom/ar/music/app/data/remote/StreamFailure;)Lcom/ar/music/app/data/remote/StreamOutcome$Err;
    .locals 1

    const-string v0, "error"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    invoke-direct {v0, p1}, Lcom/ar/music/app/data/remote/StreamOutcome$Err;-><init>(Lcom/ar/music/app/data/remote/StreamFailure;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;

    iget-object v1, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    iget-object p1, p1, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    invoke-static {v1, p1}, LE2/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public final getError()Lcom/ar/music/app/data/remote/StreamFailure;
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    return-object v0
.end method

.method public hashCode()I
    .locals 1

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    invoke-virtual {v0}, Lcom/ar/music/app/data/remote/StreamFailure;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lcom/ar/music/app/data/remote/StreamOutcome$Err;->error:Lcom/ar/music/app/data/remote/StreamFailure;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Err(error="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
